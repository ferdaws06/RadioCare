package radiocare.controllers;

import java.time.LocalDate;
import java.util.ArrayList;

import radiocare.entities.Paiement;
import radiocare.services.PaiementService;

public class PaiementController {
private PaiementService service=new PaiementService();
	
	public String ajouter(int idPaiement, int idFacture,LocalDate datePaiement,double montantRecu,
			String modePaiement, String referenceTextuellePreuve) {
		try {
			service.ajouter(new Paiement(idPaiement,idFacture,datePaiement,montantRecu,modePaiement,referenceTextuellePreuve));
			return "paiement ajoute";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}
		
	}
	
	
	public String modifier(Paiement pa) {
		try {
			service.modifier(pa);
			return "paiement modifie";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public String supprimer(Paiement pa) {
		try {
			service.supprimer(pa);
			return "paiement supperime";
		}catch(IllegalArgumentException e) {
			return "erreur:"+e.getMessage();
		}

	}
	
	public Paiement rechercherID(int id) {
		return service.rechercherID(id);
	}
	
	public ArrayList findByFacture(int numFacture) {
		return service.Facture(numFacture);
	}
	
	
	public ArrayList listerTous() {
		return service.listerTous();
	}
	
}
