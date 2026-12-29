package radiocare.controllers;

import java.util.ArrayList;

import radiocare.entities.ExamenMedicale;
import radiocare.exceptions.MetierException;
import radiocare.services.ExamenMedicalService;

public class ExamenMedicalController {
	private ExamenMedicalService service = new ExamenMedicalService();
	
	public String ajouter(ExamenMedicale exam) {
		try {
			service.ajouter(exam);
			return "examen ajoute";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public String modifier(ExamenMedicale exam) {
		try {
			service.update(exam);
			return "modification : examen";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public String supprimer(int id) {
		try {
			service.delete(id);
			return "suppression : examen";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public ExamenMedicale rechercherID(int id) {
		return service.chercher(id);
	}

	public ArrayList listerTous() {
		return service.listertous();
	}
}

	



