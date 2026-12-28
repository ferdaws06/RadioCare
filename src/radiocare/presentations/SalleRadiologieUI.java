package radiocare.presentations;

import java.util.ArrayList;
import java.util.Scanner;

import radiocare.controllers.SalleRadiologieController;



public class SalleRadiologieUI {
	private SalleRadiologieController controller=new SalleRadiologieController ();
	private Scanner sc=new Scanner(System.in);
	// menu principal 
	 public void menu() {
	        int choix = -1;
	        do {
	            System.out.println("\n=== GESTION DES SALLES===");
	            System.out.println("1. Ajouter");
	            System.out.println("2. Modifier");
	            System.out.println("3. Supprimer");
	            System.out.println("4. Rechercher par id ");
	            System.out.println("5. Lister tous");
	            System.out.println("0. Retour");
	            System.out.print("Choix : ");
	            try {
	            choix = Integer.parseInt(sc.nextLine());

	            if (choix == 1) ajouter();
	            else if (choix == 2) modifier();
	            else if (choix == 3) supprimer();
	            else if (choix == 4) rechercherId();
	            else if (choix==5) lister();
	            
	            }catch (NumberFormatException e) {
					System.out.println("Erreur : il faut saisir un nombre.");
				    choix=-1;
				} 
	        } while (choix != 0);
	    }
	
	 private void ajouter() {
		 System.out.println("-----Ajout d'une salle-----");
		 
		 System.out.println("id salle : ");
		 int idSalle=sc.nextInt();
		 sc.nextLine();
		 
		 System.out.println("Numero etage : ");
		 int numEtage=sc.nextInt();
		 sc.nextLine();
		 
		
		System.out.println("Id equipement attribut  : ");
		 int idEquipementAttribut=sc.nextInt();
		 sc.nextLine();
		 
		 System.out.println("Norme de blindage : ");
		 String normeBlindagePlomb=sc.nextLine();
		 
		 System.out.println("Reference textuelle preuve : ");
		 String referenceTextuellePreuve=sc.nextLine();
		 System.out.println(controller.ajouter(idPaiement, numFacture, DatePaiement, montantRecu,modePaiement,referenceTextuellePreuve));
	 }
	 
	 private void modifier() {
		 
	  System.out.println("-----Modification d'un paiement-----");
	  System.out.print("ID du paiement a modifier : ");
	  int id = sc.nextInt();
	  sc.nextLine();
	  Paiement p = controller.rechercherID(id);
	  if (p == null) {
				System.out.println("ce paiement n'existe pas !");
				return;
				}
	 // on garde une copie des anciennes valeurs au cas ou la modification echoue
	LocalDate ancienneDate = p.getDatePaiement();
	double ancienMontant = p.getMontantRecu();
	String ancienMode = p.getModePaiement();
	String ancienneRef = p.getReferenceTextuellePreuve();

	System.out.print("Nouvelle date (jj/mm/aaaa, vide = inchange) : ");
	String texteDate = sc.nextLine();
	if (!texteDate.equals("")) {
					p.setDatePaiement(LocalDate.parse(texteDate, format));
				}
	System.out.print("Nouveau montant (0 = inchange) : ");
	double montant = sc.nextDouble();
	if (montant != 0) {
					p.setMontantRecu(montant);
				}
	System.out.print("Nouveau mode (vide = inchange) : ");
	String mode = sc.nextLine();
				if (!mode.equals("")) {
					p.setModePaiement(mode);
				}
	System.out.print("Nouvelle reference (vide = inchange) : ");
	String reference = sc.nextLine();
				if (!reference.equals("")) {
					p.setReferenceTextuellePreuve(reference);
				}

	String resultat = controller.modifier(p);
				System.out.println(resultat);
				if (resultat.startsWith("erreur")) {
					p.setDatePaiement(ancienneDate);
					p.setMontantRecu(ancienMontant);
					p.setModePaiement(ancienMode);
					p.setReferenceTextuellePreuve(ancienneRef);
					System.out.println("Les anciennes valeurs ont été conservées.");
				}
			}
	  private void supprimer() {
		  System.out.println("saisir l'id  du paiement à supprimer");
		  int idPaiement=sc.nextInt();
		  sc.nextLine();
		  Paiement pa=controller.rechercherID(idPaiement);
		  if (pa==null) {
			  System.out.println("le paiement avec ce id n'existe pas");
		  }
		  else {controller.supprimer(pa);}
	  }
	  private void afficherListe(ArrayList liste) {
		    if (liste.isEmpty()) {
		        System.out.println("Aucun patient trouvé.");
		    } else {
		        for (int i = 0; i < liste.size(); i++) {
		            Paiement pa = (Paiement) liste.get(i);   // cast : la liste n'est pas typée
		            System.out.println(pa);                // appelle toString() de Patient
		        }
		    }
		}
	  private void rechercherId() {
			System.out.print("ID du paiement : ");
			int id = Integer.parseInt(sc.nextLine());
			Paiement pa = controller.rechercherID(id);
			if (pa == null) {
				System.out.println("ce paiement n'existe pas");
			} else {
				afficherPaiement(pa);
			}
		}
	 private void rechercherFacture() {
		 System.out.println("numero du facture à rechercher : ");
		 int numFacture=sc.nextInt();
		 sc.nextLine();
		 afficherListe(controller.findByFacture(numFacture));
		}
	

	 private void lister() {
		 afficherListe(controller.listerTous());
	 }
	 
	 
	 // affichge de paiement 
	 public void afficherPaiement(Paiement pa) {
		 System.out.println("=============Affichage Paiement==========");
		 System.out.println("id : " + pa.getIdPaiement());
		 System.out.println("Numero de facture : "+pa.getNumFacture());
		 System.out.println("Date paiement : "+pa.getDatePaiement());
	     System.out.println("Mode de paiement : "+pa.getModePaiement());
	     System.out.println("Montant recu : "+pa.getMontantRecu());
	     System.out.println("Reference textuelle preuve : "+pa.getReferenceTextuellePreuve());
	    
	     System.out.println("==================================");
	
}

}
