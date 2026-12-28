package radiocare.presentations;

import java.util.ArrayList;
import java.util.Scanner;

import radiocare.controllers.SalleRadiologieController;
import radiocare.entities.EquipementImagerie;
import radiocare.entities.SalleRadiologie;
import radiocare.repositories.EquipementImagerieDAO;
import radiocare.utils.Parametres;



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
		 

		 System.out.println("Nom de salle : ");
		 String nom=sc.nextLine();
		 
		 System.out.println("Type de salle : ");
		 String typeSalle=sc.nextLine();
		 
		 System.out.println("Numero etage : ");
		 int numEtage=sc.nextInt();
		 sc.nextLine();
		 
		
		System.out.println("Id equipement attribut  : ");
		 int idEquipementAttribut=sc.nextInt();
		 sc.nextLine();
		 
		 System.out.println("Norme de blindage : ");
		 String normeBlindagePlomb=sc.nextLine();
		 
		 System.out.println("Disponabilite ? 1 si oui autre sinon ");
		 int res=sc.nextInt();
		 sc.nextLine();
		 boolean disponabilite;
		 if (res == 1) {
		     disponabilite = true;
		 } else {
		     disponabilite = false;
		 }
		 
		 System.out.println(controller.ajouter(idSalle, nom, numEtage, typeSalle,idEquipementAttribut,normeBlindagePlomb,disponabilite));
	 }
	 
	 private void modifier() {
		 
	  System.out.println("-----Modification d'une salle-----");
	  System.out.print("ID du salle a modifier : ");
	  int idSalle = sc.nextInt();
	  sc.nextLine();
	  SalleRadiologie s = controller.rechercherID(idSalle);
	  if (s == null) {
				System.out.println("il n'ya aucune salle avec ce identifiant !");
				return;
				}
	 // on garde une copie des anciennes valeurs au cas ou la modification echoue
	String ancienNom = s.getNom();
	int ancienEtage = s.getNumeroEtage();
	String ancienTypeSalle=s.getTypeSalle();
	int ancienEquipementAttributID=s.getEquipementAttributID();
	String ancienNormeBlindagePlomb=s.getNormeBlindagePlomb();
	boolean ancienStatusDispo=s.isStatutDispo();

	
	
	System.out.print("Nouveau nom  : ");
	String nom = sc.nextLine();
	if (!nom.equals("")) {
		s.setNom(nom);
	}
	System.out.print("Nouveau numero d'etage : ");
	int numeroEtage = sc.nextInt();
	sc.nextLine();
	if (Parametres.numeroEtage <numeroEtage) {
		s.setNumeroEtage(numeroEtage);
	}
   System.out.println("type de salle : ");
   String typeSalle =sc.nextLine();
   if (Parametres.Types_salle.contains(typeSalle)) {
	   s.setTypeSalle(typeSalle);
   }
   System.out.println("Equipement attribut ");
   int equipementAttributID = sc.nextInt();
	sc.nextLine();
	EquipementImagerie e=new EquipementImagerieDAO().findByID(s.getEquipementAttributID());
	if (e!=null && e.getType().equals(typeSalle)) {
		s.setEquipementAttributID(equipementAttributID);
		
	}

   String resultat = controller.modifier(s);
   System.out.println(resultat);
   if (resultat.startsWith("erreur")) {
	   s.setNom(ancienNom);
	   s.setNumeroEtage(ancienEtage);
	   s.setTypeSalle(typeSalle);
	   s.setEquipementAttributID(equipementAttributID);
	   System.out.println("Les anciennes valeurs ont été conservées.");
				}
			}
	  private void supprimer() {
		  System.out.println("saisir l'id  du salle à supprimer");
		  int idSalle=sc.nextInt();
		  sc.nextLine();
		  SalleRadiologie s=controller.rechercherID(idSalle);
		  if (s==null) {
			  System.out.println("la salle avec ce id n'existe pas");
		  }
		  else {controller.supprimer(s);}
	  }
	  private void afficherListe(ArrayList liste) {
		    if (liste.isEmpty()) {
		        System.out.println("Aucun salle trouvé.");
		    } else {
		        for (int i = 0; i < liste.size(); i++) {
		            SalleRadiologie s = (SalleRadiologie) liste.get(i);   // cast : la liste n'est pas typée
		            System.out.println(s);                // appelle toString() de Salle 
		        }
		    }
		}
	  private void rechercherId() {
			System.out.print("ID du salle : ");
			int id = sc.nextInt();
			sc.nextLine();
			SalleRadiologie s = controller.rechercherID(id);
			if (s == null) {
				System.out.println("cette salle n'existe pas");
			} else {
				afficherSalle(s);
			}
		}
	

	 private void lister() {
		 afficherListe(controller.listerTous());
	 }
	 
	 
	 // affichge de paiement 
	 public void afficherSalle(SalleRadiologie s) {
		 System.out.println("=============Affichage Salle==========");
		 System.out.println("id : " + s.getId());
		 System.out.println("Nom de salle : "+s.getNom());
		 System.out.println("Numero d'etage : "+s.getNumeroEtage());
	     System.out.println("Type de salle : "+s.getTypeSalle());
	     System.out.println("Identifiant d'equipement attribut : "+s.getEquipementAttributID());
	     System.out.println("Norme de blindage de plomb : "+s.getNormeBlindagePlomb());
	    
	     System.out.println("==================================");
	
}

}
