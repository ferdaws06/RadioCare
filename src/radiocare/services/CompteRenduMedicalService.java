package radiocare.services;

import java.util.ArrayList;

import radiocare.entities.CompteRenduMedical;
import radiocare.entities.RendezVous;
import radiocare.repositories.CompteRenduMedicalDAO;
import radiocare.repositories.RendezVousDAO;
import radiocare.utils.Parametres;

public class CompteRenduMedicalService  {
	
	CompteRenduMedicalDAO dao=new CompteRenduMedicalDAO();
	
	public void valider(CompteRenduMedical c) {
		if(c.getID_CompteRendu()==0) {
			throw new IllegalArgumentException("ID non valide");
		}
		
		RendezVous rdv=new RendezVousDAO().findById(c.getID_Rdv());
		if(rdv==null) {
			throw new IllegalArgumentException("rendez vous non trouvable");
			
		}
		
		if(c.getDate()==null) {
			 throw new IllegalArgumentException("date introuvable");
			
		}
		
		if(c.getRefOrdonnanceTextuelle()==null) {
			 throw new IllegalArgumentException("reference de l'ordonance  introuvable");
		}
		
		if(c.getTranscriptionDiagnosticTextuel()==null||c.getTranscriptionDiagnosticTextuel().equals("")) {
			throw new IllegalArgumentException("reference de l'ordonance  introuvable");
			
		}
		if(c.getCodeResultat()==null || !Parametres.codesResultat.contains(c.getCodeResultat())) {
			throw new IllegalArgumentException("code resultat non valide");
		}}
	
	public void ajouter(CompteRenduMedical c) {
		valider(c);
		if (dao.findbyID(c.getID_CompteRendu()) != null) {
			 throw new IllegalArgumentException("cet identifiant existe deja");
		}
		dao.save(c);
			}

	public void modifier(CompteRenduMedical c) {
		if (dao.findbyID(c.getID_CompteRendu()) == null) {
			  throw new IllegalArgumentException("identifiant introuvable");
		}
		valider(c);
		dao.update(c);
			}

	public void supprimer(int id) {
		CompteRenduMedical c = dao.findbyID(id);
		if (c == null) {
			throw new IllegalArgumentException("identifiant introuvable");
		}
		
		dao.delete(id);
	}

	public CompteRenduMedical rechercherID(int id) {
		return dao.findbyID(id);
	}

	public ArrayList listerTous() {
		 return dao.findAll();
		 
	}
	public CompteRenduMedical rechercherIdRdv(int id) {
		return dao.findbyIdRdv(id);
	}

	
		
	
	
	
}
		
			
	
	
		


	

	