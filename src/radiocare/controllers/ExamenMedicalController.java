package radiocare.controllers;

import java.util.ArrayList;

import radiocare.entities.ExamenMedicale;
import radiocare.exceptions.MetierException;
import radiocare.services.ExamenMedicalService;

public class ExamenMedicalController {
	private ExamenMedicalService service = new ExamenMedicalService(); 
	
	public void ajouter(ExamenMedicale examen) throws MetierException{ service.ajouter(examen);}
	public void update(ExamenMedicale examen) throws MetierException { service.update(examen); }
	public void delete(int id) throws MetierException { service.delete(id); }
	public ExamenMedicale chercher(int id) throws MetierException { return service.chercher(id); }
	public ArrayList lister() { return service.listertous(); }
	
	

}
