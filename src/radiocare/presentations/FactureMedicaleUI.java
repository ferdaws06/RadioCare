package radiocare.presentations;

import java.util.ArrayList;
import java.util.Scanner;

import radiocare.controllers.FactureMedicaleController;
import radiocare.entities.ExamenMedicale;
import radiocare.entities.FactureMedicale;

public class FactureMedicaleUI {
	
	private FactureMedicaleController controller=new FactureMedicaleController();
	private Scanner sc =new Scanner(System.in);
	
	public void menu() {
		int choix=-1;
		do {
			System.out.println("*****Gestion des facturess*****");
			System.out.println("1.creer a partir d'un RDV");
			System.out.println("2.Modifier");
			System.out.println("3.Supprimer");
			System.out.println("4.Rechercher par ID");
			System.out.println("5.Liste tous");
			System.out.println("0.Retour");
			try {
				choix = sc.nextInt();
				sc.nextLine();
				 if (choix == 1) creer();
		            else if (choix == 2) modifier();
		            else if (choix == 3) supprimer();
		            else if (choix == 4) rechercherNum();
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
	        System.out.println("Aucun Facture trouvé.");
	    } else {
	        for (int i = 0; i < liste.size(); i++) {
	            FactureMedicale facture = (FactureMedicale) liste.get(i);   // cast : la liste n'est pas typée
	            System.out.println(facture);                // appelle toString() de Patient
	        }
	    }
		
		
	}
	
	private void lister() {
		 afficherListe(controller.listerTous());
		
	}

	private void rechercherNum() {
		System.out.print("ID de la facture : ");
		int num = sc.nextInt();
		sc.nextLine();
		FactureMedicale facture = controller.rechercherNum(num);
		if (facture == null) {
			System.out.println("cet facture n'existe pas");
		} else {
			afficherFacture(facture);
		}
		
		
	}
	public void afficherFacture(FactureMedicale f) {
		System.out.println("=============Affichage Facture==========");
		System.out.println("Numero : " + f.getNumFacture());
		System.out.println("Date : " + f.getDateFacture());
		System.out.println("Patient : " + f.getIdPatient());
		System.out.println("Rendez-vous : " + f.getIdRdv());
		System.out.println("Montant HT : " + f.getMontantHT());
		System.out.println("Montant TTC : " + f.getTauxTTC());
		System.out.println("Part assurance : " + f.getPartAssurance());
		System.out.println("Part patient : " + f.getTauxPatient());
		System.out.println("Statut : " + f.getStatutPaiement());
		System.out.println("========================================");
	}
	

	private void supprimer() {
		System.out.println("saisir l'id  de l'examen");
		  int numFacture=sc.nextInt();
		  sc.nextLine();
		  FactureMedicale f=controller.rechercherNum(numFacture);
		  if (f==null) {
			  System.out.println("l'examen avec ce id n'existe pas");
		  }
		  else {controller.supprimer(f.getNumFacture());}
		
		
	}

	private void modifier() {
		System.out.print("Numero de la facture a modifier : ");
		int num = sc.nextInt();
		sc.nextLine();
		FactureMedicale f = controller.rechercherNum(num);
		if (f == null) {
			System.out.println("Cette facture n'existe pas !");
			return;
		}
		double ancienMontant = f.getMontantHT();

		System.out.print("Nouveau montant HT (0 = inchange) : ");
		double montant = sc.nextDouble();
		sc.nextLine();
		if (montant != 0) f.setMontantHT(montant);

		String resultat = controller.modifier(f);
		System.out.println(resultat);
		if (resultat.startsWith("erreur")) {
			f.setMontantHT(ancienMontant);
		}
		
	
	}
	
	private void creer() {
		System.out.println("ID du rendez-vous : ");
		int idRdv = sc.nextInt();
		sc.nextLine();
		System.out.println(controller.creer(idRdv));
	}

	



}