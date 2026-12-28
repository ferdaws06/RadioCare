package radiocare.utils;

import java.util.List;

// les  valeurs autorisees dans ce projet
public class Parametres {
	public static final List Types =
		    List.of("IRM", "Scanner-CT", "Table-RX", "Echographe");
	public static final List Status =
			List.of("En Service", "En Panne", "En Maintenance");
	public static final List Types_salle = Types;
	public static final List statutDispo =
			List.of("disponible", "non_disponible");
	public static final List normesPlomb =
			List.of("Aucune", "1 mm", "2 mm", "3 mm");
	public static final List specialites =
			List.of("Neuroradiologie", "Osteo", "Thoracique");
	public static final List habilitations =
			List.of("IRM", "Scanner", "Rayons X");
	public static final List jours =
			List.of("Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi", "Samedi", "Dimanche");
	public static final List modePaiement =
			List.of("espece", "cheque", "carte", "virement");
	public static final List statusFacture =
			List.of("Reglee", "En Attente", "Retard");
	public static final List statusRDV =
			List.of("Planifie", "En Cours", "Realise", "Annule");
	public static final List codesResultat =
			List.of("normal", "anomalie", "urgent");

	public static final double tva = 0.19;
	public static final double heureAlerteMaintenance = 30; 
	public static final double soldeMaximum = 500;           // conflit 5
	public static final int joursAvantRetard = 30;  // facture en retard apres 30 jours
    public static final int numeroEtage=5; 
}
