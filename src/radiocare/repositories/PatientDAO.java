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

import radiocare.entities.Patient;
import radiocare.utils.LocalDateAdapter;

public class PatientDAO {
	private static final String  fichier ="patients.json";
	private Gson gson =new GsonBuilder()
			.registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
			.setPrettyPrinting().create();
	          // fichier bien lisible 
	
	private  static ArrayList liste=new ArrayList();
	              //tous les PatientDAO partagent la meme liste
	
	private static boolean dejaCharge = false;

	public PatientDAO() {
		if (!dejaCharge) {
		charger();	//lors du la construction d'un patient on charge tout les donnes dans la liste  							
		dejaCharge = true;
		}
	}

	
	private void charger() {
		File f =new File(fichier);
		if(!f.exists()) {
			return;
		}
		try(Reader r= new FileReader(f)){ // reader lire la fichier Json
			Patient[] tab=gson.fromJson(r, Patient[].class);/** traduire texte (depuis le reader r ) grace a fromJson 
																*et le mettre dans un format 
																*table de patient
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
		Patient[] tab=new Patient[liste.size()];
		for(int i=0;i<tab.length;i++) {
			tab[i]=(Patient) liste.get(i);
		}
		try( Writer w=new FileWriter(fichier)){
			gson.toJson(tab,w);
		}catch(IOException e) {
			System.out.println("Erreur d'ecriture:"+e.getMessage());
		}
		                          	
	}
	
	
	//*****crud*****//
	
	public void save(Patient p) {
		liste.add(p);
		sauvgarder();	
	}
	
	public Patient findByCin(int cin) {
		for(int i=0;i<liste.size();i++) {
			Patient p=(Patient) liste.get(i);
			if(p.getCIN_Matricule()==cin) {
				return p;
			}
		}
		return null;
	}
	
	public ArrayList findAll() {
		return liste;
	}
		
	public void update(Patient nov) {
		for(int i=0;i<liste.size();i++) {
			Patient anc=(Patient) liste.get(i);
			if(anc.getCIN_Matricule()==nov.getCIN_Matricule()) {
				liste.set(i, nov);	
			}
		}
		sauvgarder();
	}
	
	
	public void delete(int cin) {
			Patient p=findByCin(cin);
			if(p!=null) {
				liste.remove(p);
				sauvgarder();	
	        }
		}
	}
	
	






        