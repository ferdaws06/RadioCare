package radiocare.services;

import java.util.ArrayList;

import radiocare.entities.EquipementImagerie;
import radiocare.entities.RendezVous;
import radiocare.entities.SalleRadiologie;
import radiocare.repositories.EquipementImagerieDAO;
import radiocare.repositories.RendezVousDAO;
import radiocare.repositories.SalleRadiologieDAO;
import radiocare.utils.Parametres;

public class SalleRadiologieService {
	
	private SalleRadiologieDAO dao=new SalleRadiologieDAO();
	
	public void valider(SalleRadiologie s) {
		 if(s==null) {
			 throw new IllegalArgumentException("salle non valide"); 
		 }
		 if(s.getId()<=0) {
			 throw new IllegalArgumentException("id non valide");
			 
		 }
		 if(s.getNom()==null || s.getNom().equals("")) {
			 throw new IllegalArgumentException("nom du salle non valide");
		 }
		 if (s.getNumeroEtage() >Parametres.numeroEtage) {
			 throw new IllegalArgumentException("numero d'etage non valide");
		 }
		 if (!Parametres.Types_salle.contains(s.getTypeSalle())) {
			 throw new IllegalArgumentException("type de salle est non valide");
		 }
		 EquipementImagerie e=new EquipementImagerieDAO().findByID(s.getEquipementAttributID());
		 if (e==null) {
			 throw new IllegalArgumentException("equipement indisponible ");
			 
		 }
		 if (!e.getType().equals(s.getTypeSalle())) {
			 throw new IllegalArgumentException("les equipements de salle doit d'etre de meme type quel la salle"); }}
	public void ajouter(SalleRadiologie s) {
		valider(s);
		if (dao.findByID(s.getId()) != null) {
			 throw new IllegalArgumentException("cet identifiant existe deja");
		}
		dao.save(s);
			}

	public void modifier(SalleRadiologie s) {
		if (dao.findByID(s.getId()) == null) {
			  throw new IllegalArgumentException("identifiant introuvable");
		}
		valider(s);
		dao.update(s);
			}

	public void supprimer(int id) {
		SalleRadiologie s = dao.findByID(id);
		if (s == null) {
			throw new IllegalArgumentException("identifiant introuvable");
		}
		ArrayList liste = new RendezVousDAO().findAll();
		for (int i = 0; i < liste.size(); i++) {
		RendezVous r = (RendezVous) liste.get(i);
		if (r.getIdSalle() == id) {
			throw new IllegalArgumentException("cette salle a deja un rendez vous ");
		}
		}
		dao.delete(id);
	}

	public SalleRadiologie rechercherID(int id) {
		return dao.findByID(id);
	}

	public ArrayList listerTous() {
		 return dao.findAll();
	}
		
		 
		 
	
	
	
}

