package radiocare.utils;
import java.util.List;

public class Parametres {
	
	public static final List<String> Types =
		       List.of("IRM", "Scanner-CT", "Table-RX", "Echographe");
	public static final List <String> Status=
			List.of("En Service","En panne","En maintenance");
	public static final List<String> Types_salle =
	       List.of("IRM", "Scanner-CT", "Table-RX", "Echographe");

	public static final List<String> Status_salle =
	       List.of("Disponible", "Occupee", "Maintenance");

	public static final double heure_alerte_maintenance=10;

	public static final List<String> statutDispo =
			List.of("disponible","non_disponible");
	public static final List<String> mode_paiement=
			List.of("espece","cheque", "carte", "virement");
	public static final List<String> status_facture=
			List.of("Reglee","En Attente","En Retard");
			

}
