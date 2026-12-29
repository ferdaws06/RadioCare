package radiocare.controllers;

import java.util.ArrayList;

import radiocare.entities.MedecinRadiologue;
import radiocare.exceptions.MetierException;
import radiocare.services.MedecinRadiologueService;

public class MedecinRadiologueController {
	private MedecinRadiologueService service = new MedecinRadiologueService();

	public String ajouter(MedecinRadiologue m) {
		try {
			service.ajouter(m);
			return " medecin ajoute";
		} catch (MetierException ex) {
			return "erreur:" + ex.getMessage();
		}
	}

	public String modifier(MedecinRadiologue m) {
		try {
			service.modifier(m);
			return "medecin modifier";
		} catch (MetierException ex) {
			return "erreur:" + ex.getMessage();
		}
	}

	public String supprimer(int id) {
		try {
			service.supprimer(id);
			return "medecin supprime";
		} catch (MetierException ex) {
			return "erreur:" + ex.getMessage();
		}
	}

	public MedecinRadiologue rechercherID(int id) {
		return service.rechercherID(id);
	}

	public ArrayList listerTous() {
		return service.listerTous();
	}

	public double calculerHonoraires(int id, String mois) {
		return service.calculerHonoraires(id, mois);
	}
}

	


