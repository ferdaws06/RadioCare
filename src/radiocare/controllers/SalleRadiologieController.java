package radiocare.controllers;


import java.util.ArrayList;


import radiocare.entities.SalleRadiologie;
import radiocare.services.SalleRadiologieService;

public class SalleRadiologieController {
	
	SalleRadiologieService service=new SalleRadiologieService();
	
	public String ajouter(int id, String nom,int numeroEtage,String typeSalle,int equipementAttributID,
			String normeBlindagePlomb, boolean statutDispo) {
		try {
			service.ajouter(new SalleRadiologie(id,nom, numeroEtage,typeSalle,equipementAttributID,normeBlindagePlomb,statutDispo));
			return "salle ajoute";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}
		
	}
	
	
	public String modifier(SalleRadiologie s) {
		try {
			service.modifier(s);
			return "paiement modifie";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public String supprimer(SalleRadiologie s) {
		try {
			service.supprimer(s.getId());
			return "paiement supperime";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public SalleRadiologie rechercherID(int id) {
		return service.rechercherID(id);
	}
	
	
	public ArrayList listerTous() {
		return service.listerTous();
	}
	

}
