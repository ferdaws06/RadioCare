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
import radiocare.repositories.PatientDAO;

public class PatientService  {
	 private PatientDAO dao = new PatientDAO();
	 
	
	 public void valider(Patient p) {
		 if(p==null) {
			 throw new MetierException("patient non valide");
		 }
		 if(p.getCIN_Matricule()<=0|| p.getCIN_Matricule() >99999999) {
			 throw new MetierException("CIN non valide");
			 
		 }
		 if(p.getDateNaissance()==null || p.getDateNaissance().isAfter(LocalDate.now())) {
			 throw new MetierException("date de naissance non valide");
		 }
		 
		 if(p.getTéléphone() < 10000000 || p.getTéléphone()>99999999 ) {
			 throw new MetierException("numero non valide"); 
		 }
		 if(p.getEmail()==null||!p.getEmail().contains("@")){
			 throw new MetierException("e-mail non valide");  
		 }
		 if(p.getNom()==null||p.getNom().trim().isEmpty()) {
			 throw new MetierException("nom est obligatoire");   
		 }
		 if(p.getPrenom()==null||p.getPrenom().equals("")) {
			 throw new MetierException("prenom est obligatoire");
			 
		 }
		 if (p.getTauxAssurance() < 0 || p.getTauxAssurance() > 100) {
				throw new MetierException("taux d'assurance entre 0 et 100");
			}
			if (p.getNumAssurance() == 0 && p.getTauxAssurance() > 0) {
				throw new MetierException("sans assurance, le taux doit etre 0");
			}
		 
	 }
	 
	 public void ajouter(Patient p) {
		 valider(p);
		 if(dao.findByCin(p.getCIN_Matricule())!=null) {
			 throw new MetierException("CIN deja existe");
		 }
		 dao.save(p);
	 }
	 
	 public void modifier(Patient p) {
		 valider(p);
		 if(dao.findByCin(p.getCIN_Matricule())==null) {
			 throw new MetierException("patient introuvable");
			 
		 }
		 dao.update(p);
	 }
	 
	 public void supprimer(int cin) {
		 Patient p = dao.findByCin(cin);
			if (p == null) {
				throw new MetierException("identifiant introuvable");
			}
			ArrayList liste = new RendezVousDAO().findAll();
			for (int i = 0; i < liste.size(); i++) {
				RendezVous r = (RendezVous) liste.get(i);
				if (r.getIdPatient() == cin) {
					throw new MetierException("impossible : utilise par le rendez-vous " + r.getIdRdv());
				}
			}
			dao.delete(cin);
		
	 }
	 
	 public Patient rechercherCIN(int cin ) {
		 return dao.findByCin(cin);
	 }
	 
	 public ArrayList rechercheNom(String nom) {
		 ArrayList resultat= new ArrayList();
		 ArrayList patients =dao.findAll();
		 for(int i=0;i<patients.size();i++) {
			 Patient p=(Patient)patients.get(i);
			 if(p.getNom().equalsIgnoreCase(nom)) {
				 resultat.add(p);
			 }
			 
		 }
		 return resultat;
	 }
	 
	 public ArrayList recherchePrenom(String prenom) {
		 ArrayList resultat= new ArrayList();
		 ArrayList patients =dao.findAll();
		 for(int i=0;i<patients.size();i++) {
			 Patient p=(Patient)patients.get(i);
			 if(p.getPrenom().equalsIgnoreCase(prenom)) {
				 resultat.add(p);
			 }
			 
		 }
		 return resultat;
	 }
	 
	 public ArrayList listerTous() {
		 return dao.findAll();
	 }
	 
	 
	 // ajout d'un examen au historique examen de patient 
	 public void ajouterExamenId(int cin,int idExam) {
		 Patient p =dao.findByCin(cin);
		 if (p!=null) {
			 p.ajouterExamen(idExam);
			 dao.update(p);	 }
		 }
	 
	 public ArrayList bilan(int cin) {
			ArrayList lignes = new ArrayList();
			lignes.add("-----Historique des examens -----");
			ArrayList rdvs = new RendezVousDAO().findAll();
			for (int i = 0; i < rdvs.size(); i++) {
				RendezVous r = (RendezVous) rdvs.get(i);
				if (r.getIdPatient() == cin && r.getStatus().equals("Realise")) {
					ExamenMedicale exam = new ExamenMedicalDAO().findbyID(r.getIdExamen());
					lignes.add(r.getDate() + " : " + exam.getLibelle());
				}
			}
			double total = 0;
			double assurance = 0;
			double paye = 0;
			ArrayList factures = new FactureMedicaleDAO().findAll();
			for (int i = 0; i < factures.size(); i++) {
				FactureMedicale f = (FactureMedicale) factures.get(i);
				if (f.getIdPatient() == cin) {
					total = total + f.getTauxTTC();
					assurance = assurance + f.getPartAssurance();
					ArrayList paiements = new PaiementDAO().findByFacture(f.getNumFacture());
					for (int j = 0; j < paiements.size(); j++) {
						Paiement pa = (Paiement) paiements.get(j);
						paye = paye + pa.getMontantRecu();
					}
				}
			}
			lignes.add("-----Bilan financier-----");
			lignes.add("Total des actes TTC : " + Calculs.arrondir(total));
			lignes.add("Part assurance      : " + Calculs.arrondir(assurance));
			lignes.add("Deja paye           : " + Calculs.arrondir(paye));
			lignes.add("Reste a payer       : " + Calculs.arrondir(total - assurance - paye));
			return lignes;
		}
	}


	 
	 



           