package radiocare.repositories;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import radiocare.entities.Paiement;

public class PaiementDAO {
	private static final String  fichier ="patients.json";
	private Gson gson =new GsonBuilder().setPrettyPrinting().create();
	                                     // fichier bien lisible 
	private ArrayList liste=new ArrayList();
	
	
	public PaiementDAO() {
		charger();	//lors du la construction d'un patient on charge tout les donnes dans la liste  							
	 }
	
	private void charger() {
		File f =new File(fichier);
		if(!f.exists()) {
			return;
		}
		try(Reader r= new FileReader(f)){ // reader lire la fichier Json
			Paiement[] tab=gson.fromJson(r, Paiement[].class);/** traduire texte (depuis le reader r ) grace a fromJson 
																*et le mettre dans un format 
																*table de patiient
																*/
			if (tab!=null) {
				for(int i=0;i<tab.length;i++) {
					liste.add(tab[i]);
				}
			}
																
		}catch(IOException e) {//input/output exceptoon 
			System.out.println("Erreur de lecture:"+e.getMessage());
			}
			
		}
		
	private void sauvgarder() {
		Paiement[] tab=new Paiement[liste.size()];
		for(int i=0;i<tab.length;i++) {
			tab[i]=(Paiement) liste.get(i);
		}
		try( Writer w=new FileWriter(fichier)){
			gson.toJson(tab,w);
		}catch(IOException e) {
			System.out.println("Erreur d'ecriture:"+e.getMessage());
		}
		                          	
	}
	
	
	//*****crud*****//
	
	public void save(Paiement pa) {
		liste.add(pa);
		sauvgarder();	
	}
	
	public Paiement findById(int id) {
		for(int i=0;i<liste.size();i++) {
			Paiement pa=(Paiement) liste.get(i);
			if(pa.getIdPaiement()==id) {
				return pa;
			}
		}
		return null;
	}
	
	public ArrayList findAll() {
		return liste;
	}
		
	public void update(Paiement Pa) {
		for(int i=0;i<liste.size();i++) {
			Paiement pa=(Paiement) liste.get(i);
			if(pa.getIdPaiement()==Pa.getIdPaiement()) {
				liste.set(i, pa);
				sauvgarder();
				
			}
			
		}	
	}
	
	
	public void delete(int id) {
		for(int i=0;i<liste.size();i++) {
			Paiement pa=(Paiement) liste.get(i);
			if(pa.getIdPaiement()==id) {
				liste.remove(i);
				sauvgarder();
				
	        }
		
		}
	}

	public Paiement findByFacture(int numFacture) {
		for(int i=0;i<liste.size();i++) {
			Paiement pa=(Paiement) liste.get(i);
			if(pa.getNumFacture()==numFacture) {
				return pa;
			}
		}
		return null;
	}
	


}
