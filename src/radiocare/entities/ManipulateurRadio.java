package radiocare.entities;

import java.util.ArrayList;
import java.util.List;

public class ManipulateurRadio extends Personnel{
	private String Habilitations;    
	private double TarifHoraire;
	private String StatutDispo;
	private ArrayList gardes = new ArrayList();
	
					//exple ["2026-12-15;8","2026-10-15;10]
		
	

	

	public ManipulateurRadio() {};
	
	public ManipulateurRadio(String nom, String prenom, int id, int cin,
            String habilitations, double tarifHoraire, String statutDispo) {
		super(nom, prenom, id, cin); 
		this.Habilitations = habilitations;
		this.TarifHoraire = tarifHoraire;
		this.StatutDispo = statutDispo;
}

	public String getHabilitations() {
		return Habilitations;
	}

	public void setHabilitations(String habilitations) {
		Habilitations = habilitations;
	}

	public double getTarifHoraire() {
		return TarifHoraire;
	}

	public void setTarifHoraire(double tarifHoraire) {
		TarifHoraire = tarifHoraire;
	}

	public String getStatutDispo() { 
		return StatutDispo;
	}

	public void setStatutDispo(String statutDispo) {
		StatutDispo = statutDispo;
	}
	
	

	public ArrayList getGardes() {
		return gardes;
	}

	public void setGardes(ArrayList gardes) {
		this.gardes = gardes;
	}

	@Override
	public String toString() {
		return "ManipulateurRadio [Habilitations=" + Habilitations + ", TarifHoraire=" + TarifHoraire + ", StatutDispo="
				+ StatutDispo + ", gardes=" + gardes + "]";
	}

	

	
	
	
	
	
}
