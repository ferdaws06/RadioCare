package radiocare.controllers;

import java.util.ArrayList;

import radiocare.entities.Patient;
import radiocare.exceptions.MetierException;
import radiocare.services.PatientService;

public class PatientController {
	private PatientService service = new PatientService();

	public String ajouter(Patient p) {
		try {
			service.ajouter(p);
			return "ajout : patient";
		} catch (MetierException ex) {
			return "erreur:" + ex.getMessage();
		}
	}

	public String modifier(Patient p) {
		try {
			service.modifier(p);
			return "modification : patient";
		} catch (MetierException ex) {
			return "erreur:" + ex.getMessage();
		}
	}

	public String supprimer(int cin) {
		try {
			service.supprimer(cin);
			return "suppression : patient";
		} catch (MetierException ex) {
			return "erreur:" + ex.getMessage();
		}
	}

	public Patient rechercherCIN(int cin) {
		return service.rechercherCIN(cin);
	}

	public ArrayList listerTous() {
		return service.listerTous();
	}

	public ArrayList rechercheNom(String texte) {
		return service.rechercheNom(texte);
	}

	public ArrayList recherchePrenom(String texte) {
		return service.recherchePrenom(texte);
	}

	public ArrayList bilan(int cin) {
		return service.bilan(cin);
	}
}
