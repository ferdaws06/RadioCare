package radiocare.presentations;

import java.util.ArrayList;
import java.util.Scanner;

import radiocare.controllers.EquipementImagerieController;
import radiocare.entities.EquipementImagerie;

public class EquipementImagerieUI {
	private EquipementImagerieController controller = new EquipementImagerieController();
	private Scanner sc = new Scanner(System.in);

	// menu principal
	public void menu() {
		int choix = -1;
		do {
			System.out.println("\n=== GESTION DES EQUIPEMENTS ===");
			System.out.println("1. Ajouter");
			System.out.println("2. Modifier");
			System.out.println("3. Supprimer");
			System.out.println("4. Rechercher par id");
			System.out.println("5. Lister tous");
			System.out.println("6. Enregistrer une utilisation (heures)");
			System.out.println("7. Equipements en alerte de maintenance");
			System.out.println("8. Rapport d'utilisation");
			System.out.println("9. Faire une maintenance");
			System.out.println("0. Retour");
			System.out.print("Choix : ");
			try {
				choix = Integer.parseInt(sc.nextLine());
				if (choix == 1) ajouter();
				else if (choix == 2) modifier();
				else if (choix == 3) supprimer();
				else if (choix == 4) rechercher();
				else if (choix == 5) afficherListe(controller.listerTous());
				else if (choix == 6) utilisation();
				else if (choix == 7) afficherAlertes();
				else if (choix == 8) System.out.println(controller.rapportUtilisation());
				else if (choix == 9) faireMaintenance();
			} catch (NumberFormatException e) {
				System.out.println("Erreur : il faut saisir un nombre.");
				choix = -1;
			}
		} while (choix != 0);
	}

	private void ajouter() {
		System.out.println("-----Ajout d'un equipement-----");
		System.out.print("Type (IRM, Scanner-CT, Table-RX, Echographe) : ");
		String type = sc.nextLine();
		System.out.print("Marque : ");
		String marque = sc.nextLine();
		System.out.print("Statut (En Service, En Panne, En Maintenance) : ");
		String statut = sc.nextLine();
		System.out.print("Heures cumulees : ");
		int heuresCumulees = Integer.parseInt(sc.nextLine());
		System.out.print("Heures restantes avant maintenance : ");
		int heuresRestantes = Integer.parseInt(sc.nextLine());
		System.out.print("Cout de maintenance (DT) : ");
		double cout = Double.parseDouble(sc.nextLine());
		System.out.print("Justificatif (texte) : ");
		String justificatif = sc.nextLine();

		System.out.println(controller.ajouter(type, statut, heuresCumulees, heuresRestantes, marque, cout, justificatif));
	}

	private void modifier() {
		System.out.println("-----Modification d'un equipement-----");
		System.out.print("ID de l'equipement a modifier : ");
		int id = sc.nextInt();
		sc.nextLine();
		EquipementImagerie e = controller.rechercherID(id);
		if (e == null) {
			System.out.println("cet equipement n'existe pas !");
			return;
		}
		// copie des anciennes valeurs au cas ou la modification echoue
		String ancienType = e.getType();
		String ancienneMarque = e.getMarque();
		String ancienStatut = e.getStatut();
		int ancienCumulees = e.getHeuresCumulees();
		int ancienRestantes = e.getHeuresRestantesMaintenance();

		System.out.print("Nouveau type (vide = inchange) : ");
		String type = sc.nextLine();
		if (!type.equals("")) {
			e.setType(type);
		}
		System.out.print("Nouvelle marque (vide = inchange) : ");
		String marque = sc.nextLine();
		if (!marque.equals("")) {
			e.setMarque(marque);
		}
		System.out.print("Nouveau statut (vide = inchange) : ");
		String statut = sc.nextLine();
		if (!statut.equals("")) {
			e.setStatut(statut);
		}
		System.out.print("Nouvelles heures cumulees (-1 = inchange) : ");
		int cumulees = sc.nextInt();
		sc.nextLine();
		if (cumulees != -1) {
			e.setHeuresCumulees(cumulees);
		}
		System.out.print("Nouvelles heures restantes (-1 = inchange) : ");
		int restantes = sc.nextInt();
		sc.nextLine();
		if (restantes != -1) {
			e.setHeuresRestantesMaintenance(restantes);
		}

		String resultat = controller.modifier(e);
		System.out.println(resultat);
		if (resultat.startsWith("erreur")) {
			e.setType(ancienType);
			e.setMarque(ancienneMarque);
			e.setStatut(ancienStatut);
			e.setHeuresCumulees(ancienCumulees);
			e.setHeuresRestantesMaintenance(ancienRestantes);
			System.out.println("Les anciennes valeurs ont été conservées.");
		}
	}

	private void supprimer() {
		System.out.print("ID de l'equipement a supprimer : ");
		int id = sc.nextInt();
		sc.nextLine();
		EquipementImagerie e = controller.rechercherID(id);
		if (e == null) {
			System.out.println("cet equipement n'existe pas !");
		} else {
			System.out.println(controller.supprimer(e));
		}
	}

	private void rechercher() {
		System.out.print("ID de l'equipement : ");
		int id = sc.nextInt();
		sc.nextLine();
		EquipementImagerie e = controller.rechercherID(id);
		if (e == null) {
			System.out.println("cet equipement n'existe pas");
		} else {
			afficherFiche(e);
		}
	}

	private void utilisation() {
		System.out.print("ID de l'equipement : ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Heures d'utilisation : ");
		int heures = Integer.parseInt(sc.nextLine());
		System.out.println(controller.utilisation(id, heures));
	}

	private void afficherAlertes() {
		ArrayList liste = controller.equipementEnAlerte();
		if (liste.isEmpty()) {
			System.out.println("Aucun equipement en alerte de maintenance.");
		} else {
			System.out.println("*** Equipements dont la maintenance est proche ***");
			afficherListe(liste);
		}
	}

	private void faireMaintenance() {
		System.out.println("-----Maintenance d'un equipement-----");
		System.out.print("ID de l'equipement : ");
		int id = Integer.parseInt(sc.nextLine());
		System.out.print("Justificatif  ");
		String justificatif = sc.nextLine();
		System.out.print("Cout des pieces (DT) : ");
		double cout = sc.nextDouble();
		sc.nextLine();
		System.out.print("Nouvelles heures avant la prochaine maintenance : ");
		int nouvellesHeures = sc.nextInt();
		sc.nextLine();

		System.out.println(controller.faireMaintenance(id, justificatif, cout, nouvellesHeures));
	}

	private void afficherListe(ArrayList liste) {
		if (liste.isEmpty()) {
			System.out.println("Aucun equipement trouvé.");
		} else {
			for (int i = 0; i < liste.size(); i++) {
				EquipementImagerie e = (EquipementImagerie) liste.get(i);
				System.out.println(e.getId() + " | " + e.getType() + " | " + e.getMarque()
						+ " | cumulees : " + e.getHeuresCumulees() + " h"
						+ " | restantes : " + e.getHeuresRestantesMaintenance() + " h"
						+ " | " + e.getStatut());
			}
		}
	}

	private void afficherFiche(EquipementImagerie e) {
		System.out.println("=============Fiche Equipement==========");
		System.out.println("ID : " + e.getId());
		System.out.println("Type : " + e.getType());
		System.out.println("Marque : " + e.getMarque());
		System.out.println("Heures cumulees : " + e.getHeuresCumulees());
		System.out.println("Heures restantes avant maintenance : " + e.getHeuresRestantesMaintenance());
		System.out.println("Statut : " + e.getStatut());
		System.out.println("=================================");
	}

}
