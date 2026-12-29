package radiocare.controllers;

import java.time.LocalDate;
import java.util.ArrayList;

import radiocare.entities.ManipulateurRadio;
import radiocare.exceptions.MetierException;
import radiocare.services.ManipulateurRadioService;

public class ManipulateurRadioController {
	private ManipulateurRadioService service = new ManipulateurRadioService();

	public String ajouter(ManipulateurRadio m) {
		try {
			service.ajouter(m);
			return "ajout : manipulateur";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public String modifier(ManipulateurRadio m) {
		try {
			service.modifier(m);
			return "modification : manipulateur";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public String supprimer(int id) {
		try {
			service.supprimer(id);
			return "suppression : manipulateur";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public ManipulateurRadio rechercherID(int id) {
		return service.rechercherID(id);
	}

	public ArrayList listerTous() {
		return service.listerTous();
	}

	public String ajouterGarde(int id, LocalDate date, double heures) {
		try {
			service.ajouterGarde(id, date, heures);
			return "garde ajoutee : manipulateur";
		} catch (MetierException ex) {
			return "erreur:" + ex.getMessage();
		}
	}

	public double calculerSalaire(int id, String mois) {
		return service.calculerSalaire(id, mois);
	}
}