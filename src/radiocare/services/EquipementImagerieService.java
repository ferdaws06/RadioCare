package radiocare.services;

import java.util.ArrayList;


import radiocare.entities.EquipementImagerie;

import radiocare.entities.SalleRadiologie;
import radiocare.repositories.EquipementImagerieDAO;
import radiocare.repositories.SalleRadiologieDAO;
import radiocare.utils.Parametres;

public class EquipementImagerieService {
	
	private EquipementImagerieDAO dao=new EquipementImagerieDAO();
	
	//test validation 
	public void valider(EquipementImagerie e) {
		if (e.getId()==0) {
			throw new IllegalArgumentException("equipement introuvable ");
		}
		if (e.getType()==null || !Parametres.Types.contains(e.getType())){
			throw new IllegalArgumentException("ce type d'equipement n'est pas disponible ");
		}
		if (e.getStatut()==null || !Parametres.Status.contains(e.getStatut())) {
			throw new IllegalArgumentException("status non disponible");
		}
		if (e.getHeuresCumulees()  <0) {
			throw new IllegalArgumentException("les heures cumulees doivent etre superieur a 0");
		}
		if (e.getHeuresRestantesMaintenance()  <0) {
			throw new IllegalArgumentException("les heures de maintenance doivent etre superieur a 0");
		}
		if(e.getMarque()==null || e.getMarque().equals("")) {
			throw new IllegalArgumentException("l'equipement doit avoir une marque non vide ");
		}
	}
	//crud
	public void ajouter(EquipementImagerie e) {
		valider(e);
		if (dao.findByID(e.getId()) != null) {
			 throw new IllegalArgumentException("cet identifiant existe deja");
		}
		dao.save(e);
			}

	public void modifier(EquipementImagerie e) {
		if (dao.findByID(e.getId()) == null) {
			  throw new IllegalArgumentException("identifiant introuvable");
		}
		valider(e);
		dao.update(e);
			}

	public void supprimer(int id) {
		EquipementImagerie e = dao.findByID(id);
		if (e == null) {
			throw new IllegalArgumentException("identifiant introuvable");
		}
		ArrayList liste = new SalleRadiologieDAO().findAll();
		for (int i = 0; i < liste.size(); i++) {
	    SalleRadiologie s = (SalleRadiologie) liste.get(i);
		if (s.getEquipementAttributID()== id) {
			throw new IllegalArgumentException("cette equipement est utilise par la salle ");
		}
		}
		dao.delete(id);
	}

	public EquipementImagerie rechercherID(int id) {
		return dao.findByID(id);
	}

	public ArrayList listerTous() {
		 return dao.findAll();
	}
	
	// enregistrement des heures d'utilisation et leurs ajout au heures cumulees
		public void utilisation(int id, int heures) {
			EquipementImagerie e=dao.findByID(id);
			if (e==null) {
				throw new IllegalArgumentException("on a pas un equipement avec ce id  ");
			}
			if (heures <= 0 ) {
				throw new IllegalArgumentException("les heures doivent etre superieur a 0");
			}
			if (!"En Service".equals(e.getStatut())) {
				throw new IllegalArgumentException("l'equipement non disponible");
			}
			if (heures <e.getHeuresRestantesMaintenance()) {
				throw new  IllegalArgumentException("la duree de cette utilisation depasse les heures restantes avant faire la maintenance d'equipement");
			}
			e.setHeuresCumulees(e.getHeuresCumulees()+heures);
			e.setHeuresRestantesMaintenance(e.getHeuresRestantesMaintenance()-heures);
			dao.update(e);
		}
			
	// alerte en cas d'échéance proche
		public ArrayList equipementEnAlerte () {
			ArrayList equipementEnAlerte=new ArrayList();
			ArrayList liste=dao.findAll();
			for(int i=0;i<liste.size();i++) {
				EquipementImagerie e = (EquipementImagerie) liste.get(i);
				if (e.getHeuresRestantesMaintenance() <= Parametres.heureAlerteMaintenance) {
					equipementEnAlerte.add(e);
					}
				}
				return  equipementEnAlerte;
			}
	//rapport d'utilisation
		public String rapportUtilisation() {
			 ArrayList Equipements=dao.findAll();
			 String rapport ="===========Rapport Utilisation===========\n";
			 for (int i=0;i<Equipements.size();i++) {
				 EquipementImagerie e = (EquipementImagerie) Equipements.get(i);
				 rapport =rapport +"\n Equipement"+e.getType()+" d'id "+e.getId()+ "et de marque " + e.getMarque()+ " Heures de fonctionnement restantes : "+e.getHeuresRestantesMaintenance()+" Heures de fonctionnement : "+e.getHeuresCumulees()+" Status d'equipement : "+e.getStatut();
				if (e.getHeuresRestantesMaintenance()<=0) {
					rapport=rapport + "Alerte maintenance a faire maintenant !!!!!";
				}
				if (e.getHeuresRestantesMaintenance()<=Parametres.heureAlerteMaintenance) {
					rapport=rapport+ "Alerte maintenance proche a faire  !!!!!!";
				}
				
			 }
			 return rapport;
		}
	// effectuer une maintenance
		public void maintenance(int id ,String justificative,double coutPieces,int nouvellesHeures) {
			EquipementImagerie e =dao.findByID(id);
			if (e==null) {
				throw new IllegalArgumentException("equipement non disponible");
				
			}
			if (justificative==null|| justificative.equals("")) {
				throw new IllegalArgumentException("justificatif est obligatoire");
			}
			e.setHeuresRestantesMaintenance(nouvellesHeures);//nouvelle heure restente avant maintenance
			e.setStatut("En Service");
			e.setCoutMaintenance(coutPieces+e.getCoutMaintenance());//ajout de cout de pieces de rechange
			if (e.getJustificatif() == null) {
				e.setJustificatif(justificative);
			} else {
				e.setJustificatif(e.getJustificatif() + " ; " + justificative);
			}
			dao.update(e);
			
			
			
		}
			
	

	

}
