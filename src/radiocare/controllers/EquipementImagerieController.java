package radiocare.controllers;

import java.util.ArrayList;

import radiocare.entities.EquipementImagerie;

import radiocare.services.EquipementImagerieService;


public class EquipementImagerieController {

	EquipementImagerieService service=new EquipementImagerieService();
	
	public String ajouter( String type,String status,int heuresCumulees,
			int heureRestantesMaintenance,String marque,double coutMaintenance,String justificatif) {
		try {
			service.ajouter(new EquipementImagerie (type,marque,heureRestantesMaintenance,heuresCumulees,status,coutMaintenance,justificatif));
			return "equipement ajoute";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}
		
	}
	
	
	public String modifier(EquipementImagerie eq) {
		try {
			service.modifier(eq);
			return "equipement modifie";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public String supprimer(EquipementImagerie eq) {
		try {
			service.supprimer(eq.getId());
			return "equipement supperime";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public EquipementImagerie  rechercherID(int id) {
		return service.rechercherID(id);
	}
	
	
	public ArrayList listerTous() {
		return service.listerTous();
	}
	
	public String utilisation(int id, int heures) {
		try {
			service.utilisation(id, heures);
			return "utilisation enregistree";
		} catch (IllegalArgumentException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public ArrayList equipementEnAlerte() {
		return service.equipementEnAlerte();
	}
	
	public String rapportUtilisation() {
		return service.rapportUtilisation();
	}

	public String faireMaintenance(int id, String justificative, double coutPieces, int nouvellesHeures) {
		try {
			service.maintenance(id, justificative,coutPieces, nouvellesHeures);
			return "maintenance faite ";
		} catch (IllegalArgumentException e) {
			return "erreur:" + e.getMessage();
		}
	}

}
