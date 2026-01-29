package domeneklasser;

import hjelpeklasser.Regnskap;

public class KundeKontakt {
	
	private Kunde kunden;
	private String dato;
	private String melding;
	private String endOfObjectMarker = "***";
	
	public KundeKontakt(Kunde kunden, String dato, String melding) {
		this.kunden = kunden;
		this.dato = dato;
		this.melding = melding;
	}

	public KundeKontakt(Kunde kunden, String melding) {
		this.kunden = kunden;
		this.melding = melding;
		this.dato = Regnskap.fakturaDato(); //idag
	}

	public Kunde getKunden() {
		return kunden;
	}

	public void setKunden(Kunde kunden) {
		this.kunden = kunden;
	}

	public String getDato() {
		return dato;
	}

	public void setDato(String dato) {
		this.dato = dato;
	}

	public String getMelding() {
		return melding;
	}

	public void setMelding(String melding) {
		this.melding = melding;
	}
	
	public String toFile() {
		return kunden.getKundeNummer() + "," + dato + "," + melding +"," + endOfObjectMarker;
	}
	
	
	
	
	

}
