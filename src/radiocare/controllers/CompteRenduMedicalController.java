package radiocare.controllers;

import java.time.LocalDate;
import java.util.ArrayList;

import radiocare.entities.CompteRenduMedical;
import radiocare.services.CompteRenduMedicalService;

public class CompteRenduMedicalController {
CompteRenduMedicalService service=new CompteRenduMedicalService();
	
	public String ajouter(int iD_CompteRendu, int iD_Rdv, LocalDate date, String refOrdonnanceTextuelle,
			String transcriptionDiagnosticTextuel, String codeResultat) {
		try {
			service.ajouter(new CompteRenduMedical(iD_CompteRendu,iD_Rdv,date, refOrdonnanceTextuelle,
					transcriptionDiagnosticTextuel,codeResultat));
			return "compte rendu ajoute";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}
		
	}
	
	
	public String modifier(CompteRenduMedical c) {
		try {
			service.modifier(c);
			return "compte rendu modifie";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public String supprimer(CompteRenduMedical c) {
		try {
			service.supprimer(c.getID_CompteRendu());
			return "compte rendu supperime";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public CompteRenduMedical rechercherID(int id) {
		return service.rechercherID(id);
	}
	
	
	public ArrayList listerTous() {
		return service.listerTous();
	}
	public CompteRenduMedical rechercherIdRdv(int idRdv) {
		return service.rechercherIdRdv(idRdv);
	}
	
	
	

}
