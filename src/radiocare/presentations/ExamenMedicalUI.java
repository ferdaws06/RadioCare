package radiocare.presentations;

import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import radiocare.controllers.ExamenMedicalController;
import radiocare.entities.ExamenMedicale;
import radiocare.entities.Paiement;

public class ExamenMedicalUI {
	private ExamenMedicalController controller =new ExamenMedicalController();
	private Scanner sc=new Scanner (System.in);
	
	public void menu() {
		int choix=-1;
		do {
			System.out.println("*****Gestion des examens*****");
			System.out.println("1.Ajouter");
			System.out.println("2.Modifier");
			System.out.println("3.Supprimer");
			System.out.println("4.Rechercher par ID");
			System.out.println("5.Liste tous");
			System.out.println("0.Retour");
			try {
				choix = sc.nextInt();
				sc.nextLine();
				 if (choix == 1) ajouter();
		            else if (choix == 2) modifier();
		            else if (choix == 3) supprimer();
		            else if (choix == 4) rechercherId();
		            else if (choix ==5) lister();
		            }catch (NumberFormatException e) {
						System.out.println("Erreur : il faut saisir un nombre.");
					    choix=-1;
					} catch (IllegalArgumentException e) {
						System.out.println("Erreur : "+ e.getMessage());
					}
			} while (choix != 0);
    }

	
	private void afficherListe(ArrayList liste) {
		if (liste.isEmpty()) {
	        System.out.println("Aucun Examen trouvé.");
	    } else {
	        for (int i = 0; i < liste.size(); i++) {
	            ExamenMedicale exam = (ExamenMedicale) liste.get(i);   // cast : la liste n'est pas typée
	            System.out.println(exam);                // appelle toString() de Patient
	        }
	    }
		
		
	}
	
	private void lister() {
		 afficherListe(controller.listerTous());
		
	}

	private void rechercherId() {
		System.out.print("ID de l'examen : ");
		int id = sc.nextInt();
		sc.nextLine();
		ExamenMedicale exam = controller.rechercherID(id);
		if (exam == null) {
			System.out.println("cet examen n'existe pas");
		} else {
			afficherExamen(exam);
		}
		
		
	}

	private void afficherExamen(ExamenMedicale e) {
		System.out.println("=============Affichage Examen==========");
		System.out.println("ID : " + e.getID_Examen());
		System.out.println("Code acte : " + e.getCodeActe());
		System.out.println("Libelle : " + e.getLibelle());
		System.out.println("Duree (minutes) : " + e.getDureeEstimeeMinutes());
		System.out.println("Tarif HT : " + e.getTarifHT());
		System.out.println("=======================================");
		
	}

	private void supprimer() {
		System.out.println("saisir l'id  de l'examen");
		  int idExamen=sc.nextInt();
		  sc.nextLine();
		  ExamenMedicale exam=controller.rechercherID(idExamen);
		  if (exam==null) {
			  System.out.println("l'examen avec ce id n'existe pas");
		  }
		  else {controller.supprimer(exam.getID_Examen());}
		
		
	}

	private void modifier() {
		
	System.out.println("-----Modification d'un examen-----");
	System.out.print("ID de l'examen a modifier : ");
	int id = sc.nextInt();
	sc.nextLine();
	ExamenMedicale ancien = controller.rechercherID(id);

	System.out.print("Nouveau code acte (0 = inchange) : ");
	int code = sc.nextInt();
	sc.nextLine();
	if (code == 0) code = ancien.getCodeActe();

	System.out.print("Nouveau libelle (vide = inchange) : ");
	String libelle = sc.nextLine();
	if (libelle.equals("")) libelle = ancien.getLibelle();

	System.out.print("Nouvelle duree (0 = inchange) : ");
	int duree = sc.nextInt();
	sc.nextLine();
	
	if (duree == 0) duree = ancien.getDureeEstimeeMinutes();
	System.out.print("Nouveau tarif HT (0 = inchange) : ");
	double tarif = sc.nextDouble();
	sc.nextLine();
	if (tarif == 0) tarif = ancien.getTarifHT();

	System.out.println(controller.modifier(new ExamenMedicale(id, code, libelle, duree, tarif)));
		
		
	}

	private void ajouter() {
		System.out.println("----ajout d'un examen----");
		
		System.out.println("id de l'examen : ");
		int idExamen=sc.nextInt();
		sc.nextLine();
		
		System.out.println("code de l'acte: ");
		int Codecte=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Libelle: ");
		String Libelle=sc.nextLine();
		
		System.out.println("duree estimee par minutes: ");
		int DureeEstimeeMinutes=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Tarif hors Taxe : ");
		double TarifHT=sc.nextDouble();
		sc.nextLine();
		}

	}

