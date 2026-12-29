package radiocare.entities;

public class SalleRadiologie extends Ressource {
	private String nom;
	private int numeroEtage;
	private String typeSalle;
	private int equipementAttributID;
	private String normeBlindagePlomb;
	private boolean statutDispo;
	
	public SalleRadiologie() {};
	
	public SalleRadiologie(int id, String nom, int numeroEtage, String typeSalle, int equipementAttributID,
			String normeBlindagePlomb, boolean statutDispo) {
		super(id);
		this.nom = nom;
		this.numeroEtage = numeroEtage;
		this.typeSalle = typeSalle;
		this.equipementAttributID = equipementAttributID;
		this.normeBlindagePlomb = normeBlindagePlomb;
		this.statutDispo = statutDispo;
	}


	public String getNormeBlindagePlomb() {
		return normeBlindagePlomb;
	}


	public void setNormeBlindagePlomb(String normeBlindagePlomb) {
		this.normeBlindagePlomb = normeBlindagePlomb;
	}


	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public int getNumeroEtage() {
		return numeroEtage;
	}
	public void setNumeroEtage(int numeroEtage) {
		this.numeroEtage = numeroEtage;
	}
	public String getTypeSalle() {
		return typeSalle;
	}
	public void setTypeSalle(String typeSalle) {
		this.typeSalle = typeSalle;
	}
	public int getEquipementAttributID() {
		return equipementAttributID;
	}
	public void setEquipementAttributID(int equipementAttributID) {
		this.equipementAttributID = equipementAttributID;
	}
	public boolean isStatutDispo() {
		return statutDispo;
	}
	public void setStatutDispo(boolean statutDispo) {
		this.statutDispo = statutDispo;
	}

	@Override
	public String toString() {
		return "SalleRadiologie [nom=" + nom + ", numeroEtage=" + numeroEtage + ", typeSalle=" + typeSalle
				+ ", equipementAttributID=" + equipementAttributID + ", normeBlindagePlomb=" + normeBlindagePlomb
				+ ", statutDispo=" + statutDispo + "]";
	}
	
	
}
