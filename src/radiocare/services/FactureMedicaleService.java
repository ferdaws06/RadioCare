package radiocare.services;

import java.time.LocalDate;
import java.util.ArrayList;

import radiocare.entities.ExamenMedicale;
import radiocare.entities.FactureMedicale;
import radiocare.entities.Paiement;
import radiocare.entities.Patient;
import radiocare.entities.RendezVous;
import radiocare.exceptions.MetierException;
import radiocare.repositories.ExamenMedicalDAO;
import radiocare.repositories.FactureMedicaleDAO;
import radiocare.repositories.PaiementDAO;
import radiocare.repositories.PatientDAO;
import radiocare.repositories.RendezVousDAO;
import radiocare.utils.Calculs;
import radiocare.utils.Parametres;


public class FactureMedicaleService {
	private FactureMedicaleDAO dao = new FactureMedicaleDAO();
	
	public void valider(FactureMedicale f) {
		if (f == null) {
			throw new MetierException("objet non valide");
		}
		if (f.getNumFacture() <= 0) {
			throw new MetierException("numero de facture invalide");
		}
		if (new PatientDAO().findByCin(f.getIdPatient()) == null) {
			throw new MetierException("patient introuvable");
		}
		RendezVous r = new RendezVousDAO().findById(f.getIdRdv());
		if (r == null || !r.getStatus().equals("Realise")) {
			throw new MetierException("le rendez-vous doit exister et etre realise");
		}
		if (f.getMontantHT() <= 0) {
			throw new MetierException("montant hors taxe invalide");
		}
		if (f.getTauxTva() != Parametres.tva) {
			throw new MetierException("le taux de tva doit etre 19%");
		}
		if (!Parametres.statusFacture.contains(f.getStatutPaiement())) {
			throw new MetierException("statut de paiement invalide");
		}
		ArrayList liste = dao.findAll();
		for (int i = 0; i < liste.size(); i++) {
			FactureMedicale autre = (FactureMedicale) liste.get(i);
			if (autre.getIdRdv() == f.getIdRdv() && autre.getNumFacture() != f.getNumFacture()) {
				throw new MetierException("ce rendez-vous a deja une facture");
			}
		}
	}
	
	private void calculer(FactureMedicale f) {
		Patient p = new PatientDAO().findByCin(f.getIdPatient());
		double ttc = Calculs.arrondir(f.getMontantHT() * (1 + f.getTauxTva()));
		double assurance = Calculs.arrondir(ttc * p.getTauxAssurance() / 100);
		f.setTauxTTC(ttc);
		f.setPartAssurance(assurance);
		f.setTauxPatient(Calculs.arrondir(ttc - assurance));
	}
	
	public double montantPaye(int numFacture) {
		double paye = 0;
		ArrayList paiements = new PaiementDAO().findByFacture(numFacture);
		for (int i = 0; i < paiements.size(); i++) {
			Paiement pa = (Paiement) paiements.get(i);
			paye = paye + pa.getMontantRecu();
		}
		return Calculs.arrondir(paye);
	}
	
	private void verifierSansPaiement(int numFacture) {
		if (montantPaye(numFacture) > 0) {
			throw new MetierException("impossible : cette facture a deja des paiements");
		}
	}
	
	public void mettreAJourPatient(int id) {
		double reste = 0;
		LocalDate limite = LocalDate.now().minusDays(Parametres.joursAvantRetard);
		ArrayList liste = dao.findAll();
		for (int i = 0; i < liste.size(); i++) {
			FactureMedicale f = (FactureMedicale) liste.get(i);
			if (f.getIdPatient() == id) {
				double resteFacture = Calculs.arrondir(f.getTauxPatient() - montantPaye(f.getNumFacture()));
				if (resteFacture <= 0) {
					f.setStatutPaiement("Reglee");
				} else if (f.getDateFacture().isBefore(limite)) {
					f.setStatutPaiement("Retard");
				} else {
					f.setStatutPaiement("En Attente");
				}
				dao.update(f);
				reste = reste + resteFacture;
			}
		}
		PatientDAO patientDAO = new PatientDAO();
		Patient p = patientDAO.findByCin(id);
		p.setSoldeCompte(Calculs.arrondir(reste));
		patientDAO.update(p);
	}
	
	public void ajouter(FactureMedicale f) {
		valider(f);
		if (dao.findByNum(f.getNumFacture()) != null) {
			throw new IllegalArgumentException("numero de facture deja existe");
		}
		dao.save(f);
		calculer(f);
		dao.save(f);
		mettreAJourPatient(f.getIdPatient());
		
	}
	
	public void modifier(FactureMedicale f) {
		if (dao.findByNum(f.getNumFacture()) == null) {
			throw new MetierException("identifiant introuvable");
		}
		valider(f);
		verifierSansPaiement(f.getNumFacture());
		calculer(f);
		dao.update(f);
		mettreAJourPatient(f.getIdPatient());
	}
	public void supprimer(int num) {
		FactureMedicale f = dao.findByNum(num);
		if (f == null) {
			throw new MetierException("identifiant introuvable");
		}
		verifierSansPaiement(num);
		dao.delete(num);
		mettreAJourPatient(f.getIdPatient());
	}
	
	public ArrayList listerTous() {
		return dao.findAll();
	}
	
	public FactureMedicale rechercherNum(int num) {
		return dao.findByNum(num);
	}
	 
	public FactureMedicale creer(int idRdv) {
		RendezVous r = new RendezVousDAO().findById(idRdv);
		if (r == null) {
			throw new MetierException("rendez-vous introuvable");
		}
		ExamenMedicale exam = new ExamenMedicalDAO().findbyID(r.getIdExamen());
		FactureMedicale f = new FactureMedicale();
		f.setNumFacture(dao.prochainNum());
		f.setIdPatient(r.getIdPatient());
		f.setIdRdv(idRdv);
		f.setDateFacture(LocalDate.now());
		f.setMontantHT(exam.getTarifHT());
		f.setTauxTva(Parametres.tva);
		f.setStatutPaiement("En Attente");
		ajouter(f);
		return f;
	}
	
	public void mettreAJourTous() {
		ArrayList patients = new PatientDAO().findAll();
		for (int i = 0; i < patients.size(); i++) {
			Patient p = (Patient) patients.get(i);
			mettreAJourPatient(p.getCIN_Matricule());
		}
	}
	

	
	
	


	

}
