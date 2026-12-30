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

import radiocare.entities.CompteRenduMedical;
import radiocare.entities.Paiement;
import radiocare.utils.LocalDateAdapter;

public class CompteRenduMedicalDAO  {
	private static final String  fichier ="CompteRendu.json";
	private Gson gson =new GsonBuilder()
			.registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
			.setPrettyPrinting().create();
	                                     // fichier bien lisible 
	private static ArrayList liste=new ArrayList();
	private static boolean dejaCharge = false;

	public CompteRenduMedicalDAO(){
		if (!dejaCharge) {
			charger();
			dejaCharge = true;
		}
	}
	
	private void charger() {
		File f =new File(fichier);
		if(!f.exists()) {
			return;
		}
		try(Reader r= new FileReader(f)){ // reader lire la fichier Json
				CompteRenduMedical[] tab=gson.fromJson(r, 	CompteRenduMedical[].class);/** traduire texte (depuis le reader r ) grace a fromJson 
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
		CompteRenduMedical[] tab=new 	CompteRenduMedical[liste.size()];
		for(int i=0;i<tab.length;i++) {
			tab[i]=(	CompteRenduMedical) liste.get(i);
		}
		try( Writer w=new FileWriter(fichier)){
			gson.toJson(tab,w);
		}catch(IOException e) {
			System.out.println("Erreur d'ecriture:"+e.getMessage());
		}
		                          	
	}
	
	//crud 
	
	public  void save(CompteRenduMedical compteRendu) {
		liste.add(compteRendu);
		sauvgarder();
	}
	
	public 	CompteRenduMedical findbyID(int ID) {
		for(int i=0;i<liste.size();i++) {
				CompteRenduMedical compteRendu=(CompteRenduMedical) liste.get(i);
			if(compteRendu.getID_CompteRendu()==ID) {
				return compteRendu;
			}
		}
		return null;
	}
	
	public ArrayList findAll() {
		return liste;
	}
	
	public void update(	CompteRenduMedical nov) {
		for(int i=0;i<liste.size();i++) {
				CompteRenduMedical anc=(CompteRenduMedical) liste.get(i);
			if(nov.getID_CompteRendu()==anc.getID_CompteRendu()) {
				liste.set(i, nov);
				sauvgarder();
				
			}
			
		}	
	}
	
	public void delete(int ID) {
			CompteRenduMedical compteRendu = findbyID(ID);
		if(compteRendu!=null) {
				liste.remove(compteRendu);
				sauvgarder();
	        }
	}
	public 	CompteRenduMedical findbyIdRdv(int IdRdv) {
		for(int i=0;i<liste.size();i++) {
				CompteRenduMedical compteRendu=(CompteRenduMedical) liste.get(i);
			if(compteRendu.getID_Rdv()==IdRdv) {
				return compteRendu;
			}
		}
		return null;
	}
	
	
}
