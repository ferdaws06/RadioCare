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

import radiocare.entities.ExamenMedicale;
import radiocare.entities.FactureMedicale;
import radiocare.entities.Patient;
import radiocare.utils.LocalDateAdapter;

public class ExamenMedicalDAO {
	private static final String  fichier ="exames.json";
	private Gson gson =new GsonBuilder()
			.registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
			.setPrettyPrinting().create();
	                                     // fichier bien lisible 
	private static ArrayList liste=new ArrayList();
	private static boolean dejaCharge = false;

	public ExamenMedicalDAO(){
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
			ExamenMedicale[] tab=gson.fromJson(r, ExamenMedicale[].class);/** traduire texte (depuis le reader r ) grace a fromJson 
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
		ExamenMedicale[] tab=new ExamenMedicale[liste.size()];
		for(int i=0;i<tab.length;i++) {
			tab[i]=(ExamenMedicale) liste.get(i);
		}
		try( Writer w=new FileWriter(fichier)){
			gson.toJson(tab,w);
		}catch(IOException e) {
			System.out.println("Erreur d'ecriture:"+e.getMessage());
		}
		                          	
	}
	
	//crud 
	
	public  void save(ExamenMedicale exam) {
		liste.add(exam);
		sauvgarder();
	}
	
	public ExamenMedicale findbyID(int ID) {
		for(int i=0;i<liste.size();i++) {
			ExamenMedicale exam=(ExamenMedicale) liste.get(i);
			if(exam.getID_Examen()==ID) {
				return exam;
			}
		}
		return null;
	}
	
	public ArrayList findAll() {
		return liste;
	}
	
	public void update(ExamenMedicale nov) {
		for(int i=0;i<liste.size();i++) {
			ExamenMedicale anc=(ExamenMedicale) liste.get(i);
			if(nov.getID_Examen()==anc.getID_Examen()) {
				liste.set(i, nov);
				sauvgarder();
				
			}
			
		}	
	}
	
	public void delete(int ID) {
		ExamenMedicale exam = findbyID(ID);
		if(exam!=null) {
				liste.remove(exam);
				sauvgarder();
	        }
	}
 }
	

	

	

