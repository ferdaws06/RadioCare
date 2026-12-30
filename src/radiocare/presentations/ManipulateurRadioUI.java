package radiocare.presentations;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import radiocare.controllers.ManipulateurRadioController;
import radiocare.entities.ManipulateurRadio;

public class ManipulateurRadioUI {
	private ManipulateurRadioController controller = new ManipulateurRadioController();
	private Scanner sc = new Scanner(System.in);

	// menu principal
	public void menu() {
		int choix = -1;
		do {
			System.out.println("\n=== GESTION DES MANIPULATEURS ===");
			System.out.println("1. Ajouter");
			System.out.println("2. Modifier");
			System.out.println("3. Supprimer");
			System.out.println("4. Rechercher par ID");
			System.out.println("5. Lister tous");
			System.out.println("6. Ajouter une garde");
            System.out.println("7. Calculer le salaire");
			System.out.println("0. Retour");
			System.out.print("Choix : ");
			try {
				choix = sc.nextInt();
				sc.nextLine();

				if (choix == 1) ajouter();
				else if (choix == 2) modifier();
				else if (choix == 3) supprimer();
				else if (choix == 4) rechercherId();
				else if (choix == 5) lister();
				else if (choix == 6) ajouterGarde();
	            else if (choix == 7) calculerSalaire();
			} catch (InputMismatchException e) {
				System.out.println("Erreur : il faut saisir un nombre.");
				sc.nextLine(); // vider la mauvaise saisie
				choix = -1;
			} catch (IllegalArgumentException e) {
				System.out.println("Erreur : " + e.getMessage());
			}
		} while (choix != 0);
	}

	private void ajouter() {
		System.out.println("-----Ajout d'un manipulateur-----");

		System.out.println("ID : ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("CIN : ");
		int cin = sc.nextInt();
		sc.nextLine();

		System.out.println("Nom : ");
		String nom = sc.nextLine();

		System.out.println("Prenom : ");
		String prenom = sc.nextLine();

		System.out.println("Habilitations (IRM, Scanner, Rayons X) : ");
		String habilitations = sc.nextLine();

		System.out.println("Tarif horaire : ");
		double tarif = sc.nextDouble();
		sc.nextLine();

		System.out.println("Disponibilite (disponible, non_disponible) : ");
		String statut = sc.nextLine();

		System.out.println(controller.ajouter(new ManipulateurRadio(nom, prenom, id, cin, habilitations, tarif, statut)));
	}

	private void modifier() {
		System.out.println("-----Modification d'un manipulateur-----");
		System.out.print("ID du manipulateur a modifier : ");
		int id = sc.nextInt();
		sc.nextLine();
		ManipulateurRadio ancien = controller.rechercherID(id);
		if (ancien == null) {
			System.out.println("Ce manipulateur n'existe pas !");
			return;
		}

		System.out.print("Nouveau nom (vide = inchange) : ");
		String nom = sc.nextLine();
		if (nom.equals("")) nom = ancien.getNom();

		System.out.print("Nouveau prenom (vide = inchange) : ");
		String prenom = sc.nextLine();
		if (prenom.equals("")) prenom = ancien.getPrenom();

		System.out.print("Nouveau CIN (0 = inchange) : ");
		int cin = sc.nextInt();
		sc.nextLine();
		if (cin == 0) cin = ancien.getCIN();

		System.out.print("Nouvelles habilitations (vide = inchange) : ");
		String habilitations = sc.nextLine();
		if (habilitations.equals("")) habilitations = ancien.getHabilitations();

		System.out.print("Nouveau tarif horaire (0 = inchange) : ");
		double tarif = sc.nextDouble();
		sc.nextLine();
		if (tarif == 0) tarif = ancien.getTarifHoraire();

		System.out.print("Nouvelle disponibilite (vide = inchange) : ");
		String statut = sc.nextLine();
		if (statut.equals("")) statut = ancien.getStatutDispo();

		System.out.println(controller.modifier(new ManipulateurRadio(nom, prenom, id, cin, habilitations, tarif, statut)));
		
		
	}

	private void supprimer() {
		System.out.println("Saisir l'ID du manipulateur a supprimer : ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println(controller.supprimer(id));
	}

	private void rechercherId() {
		System.out.print("ID du manipulateur : ");
		int id = sc.nextInt();
		sc.nextLine();
		ManipulateurRadio m = controller.rechercherID(id);
		if (m == null) {
			System.out.println("Ce manipulateur n'existe pas");
		} else {
			afficherManipulateur(m);
		}
	}

	private void lister() {
		afficherListe(controller.listerTous());
	}

	private void afficherListe(ArrayList liste) {
		if (liste.isEmpty()) {
			System.out.println("Aucun manipulateur trouve.");
		} else {
			for (int i = 0; i < liste.size(); i++) {
				afficherManipulateur((ManipulateurRadio) liste.get(i));
			}
		}
	}
	
	
	 private void ajouterGarde() {
	        System.out.print("ID du manipulateur : ");
			int id = sc.nextInt();
			sc.nextLine();
	        System.out.print("Date  exple 2026-12-18 : ");
	        String texte = sc.nextLine();
	        try {
	            LocalDate date = LocalDate.parse(texte);
	            System.out.print("Nombre d'heures : ");
	            double heures = sc.nextDouble();
	            sc.nextLine();
	            System.out.println(controller.ajouterGarde(id, date, heures));
	        } catch (DateTimeParseException e) {
	            System.out.println("Erreur : date non valide.");
	        }
	    }

	    private void calculerSalaire() {
	    	System.out.print("ID du manipulateur : ");
			int id = sc.nextInt();
			sc.nextLine();
	        if (controller.rechercherID(id) == null) {
	            System.out.println("Ce manipulateur n'existe pas");
	            return;
	        }
	        System.out.print("Mois exple 2026-12 :");
	        String mois = sc.nextLine();
	        System.out.println("Salaire : " + controller.calculerSalaire(id, mois));
	    }

	public void afficherManipulateur(ManipulateurRadio m) {
		System.out.println("=============Affichage Manipulateur==========");
		System.out.println("ID : " + m.getID());
		System.out.println("CIN : " + m.getCIN());
		System.out.println("Nom : " + m.getNom());
		System.out.println("Prenom : " + m.getPrenom());
		System.out.println("Habilitations : " + m.getHabilitations());
		System.out.println("Tarif horaire : " + m.getTarifHoraire());
		System.out.println("Disponibilite : " + m.getStatutDispo());
		System.out.println("Gardes : " + m.getGardes());
		System.out.println("=============================================");
	}
}