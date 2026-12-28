package radiocare.repositories;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.time.LocalDate;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import radiocare.entities.Paiement;
import radiocare.entities.SalleRadiologie;
import radiocare.utils.LocalDateAdapter;

public class SalleRadiologieDAO {
	private static final String  fichier ="sallesRadiologies  .json";
	private Gson gson =new GsonBuilder()
			.registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
			.setPrettyPrinting().create();
	          // fichier bien lisible 
	
	private  static ArrayList liste=new ArrayList();
	              //tous les salleRadiologieDAO partagent la meme liste
	
	private static boolean dejaCharge = false;

	public SalleRadiologieDAO() {
		if (!dejaCharge) {
		charger();	//lors du la construction d'une salle on charge tout les donnes dans la liste  							
		dejaCharge = true;
		}
	}

	
	private void charger() {
		File f =new File(fichier);
		if(!f.exists()) {
			return;
		}
		try(Reader r= new FileReader(f)){ // reader lire la fichier Json
			SalleRadiologie[] tab=gson.fromJson(r, SalleRadiologie[].class);/** traduire texte (depuis le reader r ) grace a fromJson 
																*et le mettre dans un format 
																*table de salle radiologie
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
		SalleRadiologie[] tab=new SalleRadiologie[liste.size()];
		for(int i=0;i<tab.length;i++) {
			tab[i]=(SalleRadiologie) liste.get(i);
		}
		try( Writer w=new FileWriter(fichier)){
			gson.toJson(tab,w);
		}catch(IOException e) {
			System.out.println("Erreur d'ecriture:"+e.getMessage());
		}
		                          	
	}
	
	
	//*****crud*****//
	
	public void save(SalleRadiologie s) {
		liste.add(s);
		sauvgarder();	
	}
	
	public SalleRadiologie findByID(int id) {
		for(int i=0;i<liste.size();i++) {
			SalleRadiologie s=(SalleRadiologie) liste.get(i);
			if(s.getId()==id) {
				return s;
			}
		}
		return null;
	}
	
	public ArrayList findAll() {
		return liste;
	}


	public void update(SalleRadiologie nov) {
		for(int i=0;i<liste.size();i++) {
			SalleRadiologie anc=(SalleRadiologie) liste.get(i);
			if(anc.getId()==nov.getId()) {
				liste.set(i, nov);	
			}
		}
		sauvgarder();
	}
	
	
	public void delete(int id) {
			SalleRadiologie s=findByID(id);
			if(s!=null) {
				liste.remove(s);
				sauvgarder();	
	        }
		}


}
