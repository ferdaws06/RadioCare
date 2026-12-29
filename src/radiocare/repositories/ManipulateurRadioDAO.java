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

import radiocare.entities.ManipulateurRadio;
import radiocare.utils.LocalDateAdapter;

public class ManipulateurRadioDAO {
	private static final String fichier = "manipulateurs.json";
	
	private Gson gson = new GsonBuilder()
			.registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
			.setPrettyPrinting().create();

	
	private static ArrayList liste = new ArrayList();
	private static boolean dejaCharge = false;

	public ManipulateurRadioDAO() {
		if (!dejaCharge) {
			charger(); 
			dejaCharge = true;
		}
	}

	private void charger() {
		File f = new File(fichier);
		if (!f.exists()) {
			return;
		}
		try (Reader r = new FileReader(f)) {
			
			ManipulateurRadio[] tab = gson.fromJson(r, ManipulateurRadio[].class);
			if (tab != null) {
				for (int i = 0; i < tab.length; i++) {
					liste.add(tab[i]);
				}
			}
		} catch (IOException e) {
			System.out.println("Erreur de lecture:" + e.getMessage());
		}
	}

	private void sauvegarder() {
		ManipulateurRadio[] tab = new ManipulateurRadio[liste.size()];
		for (int i = 0; i < tab.length; i++) {
			tab[i] = (ManipulateurRadio) liste.get(i);
		}
		try (Writer w = new FileWriter(fichier)) {
			gson.toJson(tab, w);
		} catch (IOException e) {
			System.out.println("Erreur d'ecriture:" + e.getMessage());
		}
	}

	//*****crud*****//
	public void save(ManipulateurRadio m) {
		liste.add(m);
		sauvegarder();
	}

	public ManipulateurRadio findById(int id) {
		for (int i = 0; i < liste.size(); i++) {
			ManipulateurRadio m = (ManipulateurRadio) liste.get(i);
			if (m.getID() == id) {
				return m;
			}
		}
		return null;
	}

	public ArrayList findAll() {
		return liste;
	}

	public void update(ManipulateurRadio nouveau) {
		for (int i = 0; i < liste.size(); i++) {
			ManipulateurRadio ancien = (ManipulateurRadio) liste.get(i);
			if (ancien.getID() == nouveau.getID()) {
				liste.set(i, nouveau);
			}
		}
		sauvegarder();
	}

	public void delete(int id) {
		ManipulateurRadio m = findById(id);
		if (m != null) {
			liste.remove(m);
			sauvegarder();
		}
	}
}

