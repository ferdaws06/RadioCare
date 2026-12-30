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

import radiocare.entities.RendezVous;
import radiocare.utils.LocalDateAdapter;

public class RendezVousDAO {
	

	private static final String fichier = "rendezvous.json";
	
	private Gson gson = new GsonBuilder()
			.registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
			.setPrettyPrinting().create();

	
	private static ArrayList liste = new ArrayList();
	private static boolean dejaCharge = false;

	public RendezVousDAO() {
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
			// fromJson traduit le texte JSON en tableau d'objets
			RendezVous[] tab = gson.fromJson(r, RendezVous[].class);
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
		RendezVous[] tab = new RendezVous[liste.size()];
		for (int i = 0; i < tab.length; i++) {
			tab[i] = (RendezVous) liste.get(i);
		}
		try (Writer w = new FileWriter(fichier)) {
			gson.toJson(tab, w);
		} catch (IOException e) {
			System.out.println("Erreur d'ecriture:" + e.getMessage());
		}
	}

	//*****crud*****//
	public void save(RendezVous r) {
		liste.add(r);
		sauvegarder();
	}

	public RendezVous findById(int id) {
		for (int i = 0; i < liste.size(); i++) {
			RendezVous r = (RendezVous) liste.get(i);
			if (r.getIdRdv() == id) {
				return r;
			}
		}
		return null;
	}

	public ArrayList findAll() {
		return liste;
	}

	public void update(RendezVous nouveau) {
		for (int i = 0; i < liste.size(); i++) {
			RendezVous ancien = (RendezVous) liste.get(i);
			if (ancien.getIdRdv() == nouveau.getIdRdv()) {
				liste.set(i, nouveau);
			}
		}
		sauvegarder();
	}

	public void delete(int id) {
		RendezVous r = findById(id);
		if (r != null) {
			liste.remove(r);
			sauvegarder();
		}
	}
}

