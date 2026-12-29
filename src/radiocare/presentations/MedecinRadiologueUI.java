package radiocare.presentations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

import radiocare.controllers.MedecinRadiologueController;
import radiocare.entities.MedecinRadiologue;

public class MedecinRadiologueUI {
	private MedecinRadiologueController controller = new MedecinRadiologueController();
	private Scanner sc = new Scanner(System.in);

	
	public void menu() {
		int choix = -1;
		do {
			System.out.println("\n=== GESTION DES MEDECINS ===");
			System.out.println("1. Ajouter");
			System.out.println("2. Modifier");
			System.out.println("3. Supprimer");
			System.out.println("4. Rechercher par ID");
			System.out.println("5. Lister tous");
			System.out.println("6. Honoraires du mois");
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
				else if (choix == 6) honoraires();
			} catch (InputMismatchException e) {
				System.out.println("Erreur : il faut saisir un nombre.");
				sc.nextLine();
				choix = -1;
			}
		} while (choix != 0);
	}

	private void ajouter() {
		System.out.println("-----Ajout d'un medecin-----");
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
		System.out.println("Specialite (Neuroradiologie, Osteo, Thoracique) : ");
		String specialite = sc.nextLine();
		System.out.println("Pourcentage par acte : ");
		double pourcentage = sc.nextDouble();
		sc.nextLine();
		System.out.println("Jours de travail (ex: Lundi,Mardi sans espaces) : ");
		ArrayList<String> jours = new ArrayList<>(Arrays.asList(sc.nextLine().split(",")));

		System.out.println(controller.ajouter(new MedecinRadiologue(nom, prenom, id, cin, specialite, pourcentage, jours)));
	}

	private void modifier() {
		System.out.println("-----Modification d'un medecin-----");
		System.out.println("ID du medecin a modifier : ");
		int id = sc.nextInt();
		sc.nextLine();
		MedecinRadiologue m = controller.rechercherID(id);
		if (m == null) {
			System.out.println("Ce medecin n'existe pas !");
			return;
		}
		System.out.print("Nouvelle specialite: ");
		String specialite = sc.nextLine();
		if (specialite.equals("")) specialite = m.getSpécialité();

		System.out.print("Nouveau pourcentage : ");
		double pourcentage = sc.nextDouble();
		sc.nextLine();
		if (pourcentage == 0) pourcentage = m.getTarifPourcentageActe();

		System.out.println(controller.modifier(new MedecinRadiologue(m.getNom(), m.getPrenom(), id, m.getCIN(),
				specialite, pourcentage, m.getDispoPlanning())));
	}

	private void supprimer() {
		System.out.println("ID du medecin a supprimer : ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println(controller.supprimer(id));
	}

	private void rechercherId() {
		System.out.println("ID du medecin : ");
		int id = sc.nextInt();
		sc.nextLine();
		MedecinRadiologue m = controller.rechercherID(id);
		if (m == null) System.out.println("Ce medecin n'existe pas");
		else afficherMedecin(m);
	}

	private void lister() {
		ArrayList<MedecinRadiologue> liste = controller.listerTous();
		if (liste.isEmpty()) System.out.println("Aucun medecin trouve.");
		for (int i = 0; i < liste.size(); i++) {
			afficherMedecin(liste.get(i));
		}
	}

	private void honoraires() {
		System.out.println("Mois expl 12/2026 : ");
		String mois = sc.nextLine();
		ArrayList<MedecinRadiologue> liste = controller.listerTous();
		for (int i = 0; i < liste.size(); i++) {
			MedecinRadiologue m = liste.get(i);
			System.out.println("Dr " + m.getNom() + " : " + controller.calculerHonoraires(m.getID(), mois) + " DT");
		}
	}

	public void afficherMedecin(MedecinRadiologue m) {
		System.out.println("=============Affichage Medecin==========");
		System.out.println("ID : " + m.getID());
		System.out.println("CIN : " + m.getCIN());
		System.out.println("Nom : " + m.getNom() + " " + m.getPrenom());
		System.out.println("Specialite : " + m.getSpécialité());
		System.out.println("Pourcentage : " + m.getTarifPourcentageActe());
		System.out.println("Jours : " + m.getDispoPlanning());
		System.out.println("========================================");
	}
}
