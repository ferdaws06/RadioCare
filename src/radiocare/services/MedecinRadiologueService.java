package radiocare.services;

import java.util.ArrayList;

import radiocare.entities.ExamenMedicale;
import radiocare.entities.MedecinRadiologue;
import radiocare.entities.RendezVous;
import radiocare.exceptions.MetierException;
import radiocare.repositories.ExamenMedicalDAO;
import radiocare.repositories.MedecinRadiologueDAO;
import radiocare.repositories.RendezVousDAO;
import radiocare.utils.Calculs;
import radiocare.utils.Parametres;

public class MedecinRadiologueService {
	private MedecinRadiologueDAO dao = new MedecinRadiologueDAO();
	public void valider(MedecinRadiologue m) {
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
		if (!Parametres.specialites.contains(m.getSpécialité())) {
			throw new MetierException("specialite non valide");
		}
		if (m.getTarifPourcentageActe() < 0 || m.getTarifPourcentageActe() > 100) {
			throw new MetierException("pourcentage entre 0 et 100");
		}
		if (m.getDispoPlanning() == null || m.getDispoPlanning().isEmpty()) {
			throw new MetierException("choisir au moins un jour de travail");
		}
	}
	
	public void ajouter(MedecinRadiologue m) {
		valider(m);
		if (dao.findByCin(m.getCIN()) != null) {
			throw new MetierException("cet medecin    existe deja");
		}
		dao.save(m);
	}

	public void modifier(MedecinRadiologue m) {
		if (dao.findByCin(m.getID()) == null) {
			throw new MetierException("identifiant introuvable");
		}
		valider(m);
		dao.update(m);
	}

	public void supprimer(int cin) {
		MedecinRadiologue m = dao.findByCin(cin);
		if (m == null) {
			throw new MetierException("identifiant introuvable");
		}
		ArrayList liste = new RendezVousDAO().findAll();
		for (int i = 0; i < liste.size(); i++) {
			RendezVous r = (RendezVous) liste.get(i);
			if (r.getIdMedecin() ==cin) {
				throw new MetierException("impossible : utilise par le rendez-vous " + r.getIdRdv());
			}
		}
		dao.delete(cin);
	}

	public MedecinRadiologue rechercherID(int id) {
		return dao.findByCin(id);
	}

	public ArrayList listerTous() {
		return dao.findAll();
	}

	
	public double calculerHonoraires(int id, String mois) {
												//expl"2026-12"
		MedecinRadiologue m = dao.findByCin(id);
		double total = 0;
		ArrayList rdvs = new RendezVousDAO().findAll();
		for (int i = 0; i < rdvs.size(); i++) {
			RendezVous r = (RendezVous) rdvs.get(i);
			if (r.getIdMedecin() == id && r.getStatus().equals("Realise") && r.getDate().toString().startsWith(mois)) {
				ExamenMedicale exam = new ExamenMedicalDAO().findbyID(r.getIdExamen());
				total = total + exam.getTarifHT() * m.getTarifPourcentageActe() / 100;
			}
		}
		return Calculs.arrondir(total);
	}
}

	
	


