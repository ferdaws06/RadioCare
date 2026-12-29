package radiocare.services;

import java.time.LocalDate;
import java.util.ArrayList;

import radiocare.entities.ExamenMedicale;
import radiocare.entities.RendezVous;
import radiocare.exceptions.MetierException;
import radiocare.repositories.ExamenMedicalDAO;
import radiocare.repositories.RendezVousDAO;
import radiocare.utils.Parametres;

public class ExamenMedicalService {
	private ExamenMedicalDAO dao=new ExamenMedicalDAO();
	public void valider (ExamenMedicale exam) {
		if (exam==null) {
		 throw new IllegalArgumentException("examen medicale  non valide");
		}
		if(exam.getID_Examen()<=0) {
		 throw new IllegalArgumentException("ID non valide");
		}
		if(exam.getCodeActe()<=0) {
		 throw new IllegalArgumentException("code d'acte  non valide");
		}
		if(exam.getLibelle()==null||exam.getLibelle().trim().isEmpty()) {
	                                                   //supprimer les espace de la chaine 
		 throw new IllegalArgumentException("libelle non valide!");
		}
		
		if(exam.getDureeEstimeeMinutes()<=0) {
			throw new IllegalArgumentException("duree non valide");
		}
		if(exam.getTarifHT()<=0) {
			throw new IllegalArgumentException("tarif non valide !");
		}
   }
	
	public void ajouter(ExamenMedicale exam){
		valider(exam);
		if(dao.findbyID(exam.getID_Examen())!=null) {
			throw new IllegalArgumentException("id existe deja");
		}
		dao.save(exam);
	
	}
	
	public ExamenMedicale chercher(int id) {
		ExamenMedicale exam =dao.findbyID(id);
		if (exam==null) {
			throw new IllegalArgumentException("INTROUVABLE!");
			
		}
		return exam;
	}
	
	public void update(ExamenMedicale exam ) {
		chercher(exam.getID_Examen());
		valider(exam);
		dao.update(exam);
	}
	
	public ArrayList  listertous() {
		return dao.findAll();
	}
	
	
	public void delete(int id) {
		chercher(id);
		ArrayList <RendezVous> listeRendezVous=new RendezVousDAO().findAll();
		for(int i=0;i<listeRendezVous.size();i++) {
			if(listeRendezVous.get(i).getIdExamen()==id) {
				throw new MetierException("examen utilise par un rendez-vous!");
			}
		}
		dao.delete(id);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
	


