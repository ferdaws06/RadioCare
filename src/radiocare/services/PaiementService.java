package radiocare.services;

import java.time.LocalDate;
import java.util.ArrayList;

import radiocare.entities.FactureMedicale;
import radiocare.entities.Paiement;
import radiocare.entities.Patient;
import radiocare.repositories.FactureMedicaleDAO;
import radiocare.repositories.PaiementDAO;
import radiocare.repositories.PatientDAO;
import radiocare.utils.Parametres;

public class PaiementService {


	 private PaiementDAO dao = new PaiementDAO();
	 
	 
	 public void valider(Paiement pa) {
		 if(pa==null) {
			 throw new IllegalArgumentException("paiment non valide"); 
		 }
		 if(pa.getIdPaiement()<=0) {
			 throw new IllegalArgumentException("id non valide");
			 
		 }
		 if(pa.getDatePaiement()==null || pa.getDatePaiement().isAfter(LocalDate.now())) {
			 throw new IllegalArgumentException("date de paiement non valide");
		 }
		 FactureMedicale F=new FactureMedicaleDAO().findByNum(pa.getNumFacture());
		 if (F==null) {
			 throw new IllegalArgumentException("facture introuvable");
		 }
		 if(pa.getMontantRecu() <= 0) {
			 throw new IllegalArgumentException("montant doit etre superieur a 0"); 
		 }
		 if(pa.getModePaiement()==null||!Parametres.modePaiement.contains(pa.getModePaiement())) {
			 throw new IllegalArgumentException("mode de paiement invalide ");   
		 }
		 if(pa.getReferenceTextuellePreuve()==null||pa.getReferenceTextuellePreuve().equals("")) {
			 throw new IllegalArgumentException("reference invalide ");
			 
		 }
		
	 }
	 
	 public void ajouter(Paiement pa) {
		 valider(pa);
		 if(dao.findById(pa.getIdPaiement())!=null) {
			 throw new IllegalArgumentException("paiement deja existe");
		 }
		 dao.save(pa);
		 mettreAJour(pa.getNumFacture());
	 }
	 
	 public void modifier(Paiement pa) {
		 valider(pa);
		 if(dao.findById(pa.getIdPaiement())==null) {
			 throw new IllegalArgumentException(" paiement introuvable");
			 
		 }
		 dao.update(pa);
		 mettreAJour(pa.getNumFacture());
	 }
	 
	 public void supprimer(Paiement pa) {
		 if(dao.findById(pa.getIdPaiement())==null) {
			 throw new IllegalArgumentException("paiement introuvable"); 
		 }
		 dao.delete(pa.getIdPaiement());
		 mettreAJour(pa.getNumFacture());
	 }
	 
	 public Paiement rechercherID(int id ) {
		 return dao.findById(id);
	 }
	 

	 
	 public ArrayList Facture(int numFacture) {
			return dao.findByFacture(numFacture);
		}

	 
	 public ArrayList listerTous() {
		 return dao.findAll();
	 }
	 
	 
	public void mettreAJour(int numFacture) {
			
			FactureMedicaleDAO factureDAO = new FactureMedicaleDAO();
			FactureMedicale f = factureDAO.findByNum(numFacture);
			if (f == null) {
				return;
			}

			ArrayList paiements = dao.findByFacture(numFacture);
		    double paye = 0;
		    for (int i = 0; i < paiements.size(); i++) {
		        Paiement p = (Paiement) paiements.get(i);   // cast de type
		        paye = paye + p.getMontantRecu();      
		    }

		    if (paye >= f.getTauxPatient()) {
		        f.setStatutPaiement("Réglée");
		    } else {
		        f.setStatutPaiement("En Attente");
		    }
		    factureDAO.update(f);      

		    PatientDAO patientDAO = new PatientDAO();
		    Patient patient = patientDAO.findByCin(f.getIdPatient());
		    if (patient != null) {
		        patientDAO.update(patient);
		    }

		
	}
	public double calculerReste(int numFacture) {
		FactureMedicale f = new FactureMedicaleDAO().findByNum(numFacture);
		if (f == null) {
			throw new IllegalArgumentException("facture introuvable");
		}
		double paye = 0;
		ArrayList paiements = dao.findByFacture(numFacture);
		for (int i = 0; i < paiements.size(); i++) {
			Paiement p = (Paiement) paiements.get(i);
			paye = paye + p.getMontantRecu();
		}
		// arrondi a 2 chiffres apres la virgule
		return f.getTauxPatient() - paye;
	}

		public double calculerSolde(int cin) {
			double solde = 0;
			ArrayList factures = new FactureMedicaleDAO().findAll();
			for (int i = 0; i < factures.size(); i++) {
				FactureMedicale f = (FactureMedicale) factures.get(i);
				if (f.getIdPatient() == cin) {
					solde = solde + calculerReste(f.getNumFacture());
				}
			}
			return solde;
			
		}
	 
	 
	 
	 

}
