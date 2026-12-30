package radiocare.services;

import java.time.LocalDate;
import java.util.ArrayList;

import radiocare.entities.ManipulateurRadio;
import radiocare.entities.RendezVous;
import radiocare.exceptions.MetierException;
import radiocare.repositories.ManipulateurRadioDAO;
import radiocare.repositories.RendezVousDAO;
import radiocare.utils.Calculs;
import radiocare.utils.Parametres;

public class ManipulateurRadioService {
	private ManipulateurRadioDAO dao = new ManipulateurRadioDAO();

	public void valider(ManipulateurRadio m) {
		if (m == null) {
			throw new MetierException("objet non valide");
		}
		if (m.getID() <= 0) {
			throw new MetierException("ID non valide");
		}
		if (m.getCIN() <= 0 || m.getCIN() > 99999999) {
			throw new MetierException("CIN non valide");
		}
		if (m.getNom() == null || m.getNom().trim().isEmpty()) {
			throw new MetierException("nom est obligatoire");
		}
		if (m.getPrenom() == null || m.getPrenom().trim().isEmpty()) {
			throw new MetierException("prenom est obligatoire");
		}
		if (m.getHabilitations() == null) {
			throw new MetierException("habilitation non valide");
		}
		if (m.getTarifHoraire() < 0) {
			throw new MetierException("tarif horaire non valide (negatif)");
		}
		if (!Parametres.statutDispo.contains(m.getStatutDispo())) {
			throw new MetierException("statut non valide");
		}
	}

	public void ajouter(ManipulateurRadio m) {
		valider(m);
		if (dao.findById(m.getID()) != null) {
			throw new MetierException("cet identifiant existe deja");
		}
		dao.save(m);
	}

	public void modifier(ManipulateurRadio m) {
		valider(m);
		if (dao.findById(m.getID()) == null) {
			throw new MetierException("identifiant introuvable");
		}
		dao.update(m);
	}

	public void supprimer(int id) {
		ManipulateurRadio m = dao.findById(id);
		if (m == null) {
			throw new MetierException("identifiant introuvable");
		}
		ArrayList liste = new RendezVousDAO().findAll();
		for (int i = 0; i < liste.size(); i++) {
			RendezVous r = (RendezVous) liste.get(i);
			if (r.getIdManip() == id) {
				throw new MetierException("impossible : utilise par le rendez-vous " + r.getIdRdv());
			}
		}
		dao.delete(id);
	}

	public ManipulateurRadio rechercherID(int id) {
		return dao.findById(id);
	}

	public ArrayList listerTous() {
		return dao.findAll();
	}

	public void ajouterGarde(int id, LocalDate date, double heures) {
		ManipulateurRadio m = dao.findById(id);
		if (m == null) {
			throw new MetierException("manipulateur introuvable");
		}
		if (heures <= 0 || heures > 24) {
			throw new MetierException("nombre d'heures non valide");
		}
		m.getGardes().add(date + ";" + heures);
		dao.update(m);
	}

	//  salaire = (heures des actes realises + heures de garde) x tarif horaire
	public double calculerSalaire(int id, String mois) {
		ManipulateurRadio m = dao.findById(id);
		  if (m == null) {
	            throw new MetierException("manipulateur introuvable");
	        }
		double heures = 0;
		ArrayList rdvs = new RendezVousDAO().findAll();
		for (int i = 0; i < rdvs.size(); i++) {
			RendezVous r = (RendezVous) rdvs.get(i);
			if (r.getIdManip() == id && r.getStatus().equals("Realise") 
					&& r.getDate().toString().startsWith(mois)) {
				heures = heures + r.getDureeMinutes() / 60.0;
			}
		}
		for (int i = 0; i < m.getGardes().size(); i++) {
			String garde = (String) m.getGardes().get(i);
			if (garde.startsWith(mois)) {
				String[] morceaux = garde.split(";"); // morceaux[0] = date, morceaux[1] = heures
				heures = heures + Double.parseDouble(morceaux[1]);
			}
		}
		return Calculs.arrondir(heures * m.getTarifHoraire());
	}
}
