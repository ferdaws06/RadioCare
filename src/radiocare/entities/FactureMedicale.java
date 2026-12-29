package radiocare.entities;

import java.time.LocalDate;

public class FactureMedicale {
	private int numFacture;
	private int idPatient;
	private int idRdv;
	private double montantHT;
	private double tauxTva;
	private double tauxTTC;
	private double partAssurance;
	private double tauxPatient;
	private String statutPaiement;
	private LocalDate dateFacture;
	
	
	public FactureMedicale() {};
	
	public FactureMedicale(int numFacture, int idPatient, int idRdv, double montantHT, double tauxTva,
			double tauxTTC, double partAssurance, double tauxPatient, String statutPaiement,LocalDate dateFacture) {
		super();
		this.numFacture = numFacture;
		this.idPatient = idPatient;
		this.idRdv = idRdv;
		this.montantHT = montantHT;
		this.tauxTva = tauxTva;
		this.tauxTTC = tauxTTC;
		this.partAssurance = partAssurance;
		this.tauxPatient = tauxPatient;
		this.statutPaiement = statutPaiement;
		this.dateFacture=dateFacture;
	}
	public int getNumFacture() {
		return numFacture;
	}
	public void setNumFacture(int numFacture) {
		this.numFacture = numFacture;
	}
	public int getIdPatient() {
		return idPatient;
	}
	public void setIdPatient(int idPatient) {
		this.idPatient = idPatient;
	}
	public int getIdRdv() {
		return idRdv;
	}
	public void setIdRdv(int idRdv) {
		this.idRdv = idRdv;
	}
	public double getMontantHT() {
		return montantHT;
	}
	public void setMontantHT(double montantHT) {
		this.montantHT = montantHT;
	}
	public double getTauxTva() {
		return tauxTva;
	}
	public void setTauxTva(double tauxTva) {
		this.tauxTva = tauxTva;
	}
	public double getTauxTTC() {
		return tauxTTC;
	}
	public void setTauxTTC(double tauxTTC) {
		this.tauxTTC = tauxTTC;
	}
	public double getPartAssurance() {
		return partAssurance;
	}
	public void setPartAssurance(double partAssurance) {
		this.partAssurance = partAssurance;
	}
	public double getTauxPatient() {
		return tauxPatient;
	}
	public void setTauxPatient(double tauxPatient) {
		this.tauxPatient = tauxPatient;
	}
	public String getStatutPaiement() {
		return statutPaiement;
	}
	public void setStatutPaiement(String statutPaiement) {
		this.statutPaiement = statutPaiement;
	}

	public LocalDate getDateFacture() {
		return dateFacture;
	}

	public void setDateFacture(LocalDate dateFacture) {
		this.dateFacture = dateFacture;
	}

	@Override
	public String toString() {
		return "FactureMedicale [numFacture=" + numFacture + ", idPatient=" + idPatient + ", idRdv=" + idRdv
				+ ", montantHT=" + montantHT + ", tauxTva=" + tauxTva + ", tauxTTC=" + tauxTTC + ", partAssurance="
				+ partAssurance + ", tauxPatient=" + tauxPatient + ", statutPaiement=" + statutPaiement
				+ ", dateFacture=" + dateFacture + "]";
	}

	
	
	
	

}
