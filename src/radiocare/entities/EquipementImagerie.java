package radiocare.entities;

public class EquipementImagerie extends Ressource{
	private String type;
	private String marque;
	private int heuresCumulees;
	private int heuresRestantesMaintenance;
	private String statut;
	private double coutMaintenance;
	private String justificatif;
	

	public EquipementImagerie(String type, String marque, int heuresCumulees, int heuresRestantesMaintenance,
			String statut, double coutMaintenance, String justificatif) {
		super();
		this.type = type;
		this.marque = marque;
		this.heuresCumulees = heuresCumulees;
		this.heuresRestantesMaintenance = heuresRestantesMaintenance;
		this.statut = statut;
		this.coutMaintenance = coutMaintenance;
		this.justificatif = justificatif;
	}
	



	public String getJustificatif() {
		return justificatif;
	}



	public void setJustificatif(String justificatif) {
		this.justificatif = justificatif;
	}



	public double getCoutMaintenance() {
		return coutMaintenance;
	}


	public void setCoutMaintenance(double coutMaintenance) {
		this.coutMaintenance = coutMaintenance;
	}


	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getMarque() {
		return marque;
	}
	public void setMarque(String marque) {
		this.marque = marque;
	}
	public int getHeuresCumulees() {
		return heuresCumulees;
	}
	public void setHeuresCumulees(int heuresCumulees) {
		this.heuresCumulees = heuresCumulees;
	}
	public int getHeuresRestantesMaintenance() {
		return heuresRestantesMaintenance;
	}
	public void setHeuresRestantesMaintenance(int heuresRestantesMaintenance) {
		this.heuresRestantesMaintenance = heuresRestantesMaintenance;
	}
	public String getStatut() {
		return statut;
	}
	public void setStatut(String statut) {
		this.statut = statut;
	}

	@Override
	public String toString() {
		return "EquipementImagerie [type=" + type + ", marque=" + marque + ", heuresCumulees=" + heuresCumulees
				+ ", heuresRestantesMaintenance=" + heuresRestantesMaintenance + ", statut=" + statut + "]";
	}
	
	

}
