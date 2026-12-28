package radiocare.controllers;

import java.util.ArrayList;

import radiocare.entities.FactureMedicale;
import radiocare.exceptions.MetierException;
import radiocare.services.FactureMedicaleService;

public class FactureMedicaleController {
	private FactureMedicaleService service = new FactureMedicaleService();

	public String modifier(FactureMedicale f) {
		try {
			service.modifier(f);
			return " facture modifie";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public String supprimer(int num) {
		try {
			service.supprimer(num);
			return "facture supprime";
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}

	public FactureMedicale rechercherNum(int num) {
		return service.rechercherNum(num);
	}

	public ArrayList listerTous() {
		return service.listerTous();
	}

	public String creer(int idRdv) {
		try {
			FactureMedicale f = service.creer(idRdv);
			return "facture creee : " + f;
		} catch (MetierException e) {
			return "erreur:" + e.getMessage();
		}
	}
}
