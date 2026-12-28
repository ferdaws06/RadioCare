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

import radiocare.entities.FactureMedicale;
import radiocare.entities.Patient;
import radiocare.utils.LocalDateAdapter;

public class FactureMedicaleDAO  {
	private static final String  fichier ="factures.json";
	private Gson gson =new GsonBuilder()
			.registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
			.setPrettyPrinting().create();
	                                     // fichier bien lisible 
	private static  ArrayList liste=new ArrayList();
	private static boolean dejaCharge = false;
	
	public FactureMedicaleDAO() {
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
			FactureMedicale[] tab=gson.fromJson(r, FactureMedicale[].class);/** traduire texte (depuis le reader r ) grace a fromJson 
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
		FactureMedicale[] tab=new FactureMedicale[liste.size()];
		for(int i=0;i<tab.length;i++) {
			tab[i]=(FactureMedicale) liste.get(i);
		}
		try( Writer w=new FileWriter(fichier)){
			gson.toJson(tab,w);
		}catch(IOException e) {
			System.out.println("Erreur d'ecriture:"+e.getMessage());
		}
		                          	
	}
	//crud 
	public void save(FactureMedicale facture) {
		liste.add(facture);
		sauvgarder();	
	}
	
	public FactureMedicale findByNum(int num) {
		for(int i=0;i<liste.size();i++) {
			FactureMedicale facture=(FactureMedicale) liste.get(i);
			if(facture.getNumFacture()==num) {
				return facture;
			}
		}
		return null;
	}
	
	public ArrayList findAll() {
		return liste;
	}
		
	public void update(FactureMedicale nov) {
		for(int i=0;i<liste.size();i++) {
			FactureMedicale anc=(FactureMedicale) liste.get(i);
			if(nov.getNumFacture()==anc.getNumFacture()) {
				liste.set(i, nov);
				
			}
			
		}
		sauvgarder();
	}
	
	
	public void delete(int num) {
		FactureMedicale f = findByNum(num);
		if(f!=null) {
				liste.remove(f);
				sauvgarder();	
	        }
	}
	
	public int prochainNum() {
		int max = 0;
		for (int i = 0; i < liste.size(); i++) {
			FactureMedicale f = (FactureMedicale) liste.get(i);
			if (f.getNumFacture() > max) {
				max = f.getNumFacture();
			}
		}
		return max + 1;
	}
	
	
}

