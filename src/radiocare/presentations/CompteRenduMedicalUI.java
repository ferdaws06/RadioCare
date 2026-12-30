package radiocare.presentations;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

import radiocare.controllers.CompteRenduMedicalController;
import radiocare.entities.CompteRenduMedical;
import radiocare.utils.Parametres;

public class CompteRenduMedicalUI {
	private CompteRenduMedicalController controller =new CompteRenduMedicalController();
	private Scanner sc=new Scanner (System.in);
	private DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	public void menu() {
		int choix=-1;
		do {
			System.out.println("*****Gestion des comptes rendu medicales*****");
			System.out.println("1.Ajouter");
			System.out.println("2.Modifier");
			System.out.println("3.Supprimer");
			System.out.println("4.Rechercher par ID");
			System.out.println("5.Liste tous");
			System.out.println("6.Rechercher par ID de rendez-vous");
			System.out.println("0.Retour");
			try {
				choix = sc.nextInt();
				sc.nextLine();
				 if (choix == 1) ajouter();
		            else if (choix == 2) modifier();
		            else if (choix == 3) supprimer();
		            else if (choix == 4) rechercherId();
		            else if (choix ==5) lister();
		            else if (choix ==6 ) rechercherIdRdv();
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
	        System.out.println("Aucun compte rendu trouvé.");
	    } else {
	        for (int i = 0; i < liste.size(); i++) {
	            CompteRenduMedical compte = (CompteRenduMedical) liste.get(i);   // cast : la liste n'est pas typée
	            System.out.println(compte);                // appelle toString() de compte rendu
	        }
	    }
		
		
	}
	
	private void lister() {
		 afficherListe(controller.listerTous());
		
	}

	private void rechercherId() {
		System.out.print("ID de Compte rendu : ");
		int id = sc.nextInt();
		sc.nextLine();
		CompteRenduMedical compte = controller.rechercherID(id);
		if (compte == null) {
			System.out.println("ce compte rendu n'existe pas");
		} else {
			afficherCompteRenduMedical(compte);
		}
		
		
	}

	private void afficherCompteRenduMedical(CompteRenduMedical c) {
		System.out.println("=============Affichage Compte Rendu==========");
		System.out.println("ID : " + c.getID_CompteRendu());
		System.out.println("ID de rendez vous  : " + c.getID_Rdv());
		System.out.println("Date  : " + c.getDate());
		System.out.println("Reference textuelle d'ordonnance : " + c.getRefOrdonnanceTextuelle());
		System.out.println("Transcription de diognostic textuel : " + c.getTranscriptionDiagnosticTextuel());
		System.out.println("Code de resultat : " + c.getCodeResultat());
		
		System.out.println("=======================================");
		
	}

	private void supprimer() {
		System.out.println("saisir l'id  de Compte rendu");
		  int idCompteRendu=sc.nextInt();
		  sc.nextLine();
		  CompteRenduMedical compte=controller.rechercherID(idCompteRendu);
		  if (compte==null) {
			  System.out.println("le compte rendu avec ce id n'existe pas");
		  }
		  else {controller.supprimer(compte);}
		
		
	}

	private void modifier() {
		
	System.out.println("-----Modification d'un compte rendu-----");
	System.out.print("ID de compte rendu a modifier : ");
	int id = sc.nextInt();
	sc.nextLine();
	CompteRenduMedical ancien = controller.rechercherID(id);

	System.out.print("Nouveau id rendez vous (0 = inchange) : ");
	int idRdv = sc.nextInt();
	sc.nextLine();
	if (idRdv == 0) idRdv = ancien.getID_Rdv();

	System.out.print("Date (vide = inchange) : ");
	String texteDate = sc.nextLine();
	if (!texteDate.equals("")) {
					ancien.setDate(LocalDate.parse(texteDate,format));
				}
	System.out.print("Nouvelle reference (vide = inchange) : ");
	String RefOrdonnanceTextuelle=sc.nextLine();
	if (RefOrdonnanceTextuelle.equals("")) RefOrdonnanceTextuelle = ancien.getRefOrdonnanceTextuelle();

	System.out.print("Nouveau transcription (vide = inchange) : ");
	String TranscriptionDiagnosticTextuel=sc.nextLine();
	if ( TranscriptionDiagnosticTextuel.equals("")) TranscriptionDiagnosticTextuel = ancien.getTranscriptionDiagnosticTextuel();
	
	System.out.print("Nouveau code resultat (vide = inchange) : ");
	String CodeResultat=sc.nextLine();
	if ( !Parametres.codesResultat.contains(CodeResultat)) CodeResultat = ancien.getCodeResultat();

	System.out.println(controller.modifier(new CompteRenduMedical(id, idRdv,LocalDate.parse(texteDate,format),RefOrdonnanceTextuelle,TranscriptionDiagnosticTextuel,CodeResultat)));
		
		
	}

	private void ajouter() {
		System.out.println("----ajout d'un Compte rendu----");
		
		System.out.println("id de compte rendu : ");
		int idCompte=sc.nextInt();
		sc.nextLine();
		
		System.out.println("id de renduz-vous : ");
		int idRdv=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Date : ");
		String texteDate = sc.nextLine();
		
		
		System.out.println("RefOrdonnance Textuelle : ");
		String RefOrdonnanceTextuelle=sc.nextLine();

		System.out.println("Transcription Diagnostic Textuel : ");
		String TranscriptionDiagnosticTextuel=sc.nextLine();
		
		System.out.println("Code Resultat : ");
		String CodeResultat=sc.nextLine();
		
		System.out.println(controller.ajouter(idCompte, idRdv,LocalDate.parse(texteDate,format),RefOrdonnanceTextuelle,TranscriptionDiagnosticTextuel,CodeResultat));
		
		
		
		
		}
	private void rechercherIdRdv() {
		System.out.print("ID de Rendez-vous : ");
		int idRdv = sc.nextInt();
		sc.nextLine();
		CompteRenduMedical compte = controller.rechercherIdRdv(idRdv);
		if (compte == null) {
			System.out.println("ce compte rendu n'existe pas");
		} else {
			afficherCompteRenduMedical(compte);
		}
		


}}
