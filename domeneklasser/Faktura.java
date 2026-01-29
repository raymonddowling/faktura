package domeneklasser;

import java.util.ArrayList;

import hjelpeklasser.Regnskap;

public class Faktura {
	
	private int fakturaNummer;
	private int kundeNummer;
	private String fakturaDato, forfallsDato;
	private ArrayList<FakturaLinje> data = new ArrayList<FakturaLinje>();
	
	public Faktura(int fakturaNummer, int kundeNummer) {
		this.fakturaNummer = fakturaNummer;
		this.kundeNummer = kundeNummer;
		fakturaDato = Regnskap.fakturaDato();
		forfallsDato = Regnskap.forfallsDato();
	}
	
	public Faktura(int fakturaNummer, int kundeNummer, String fakturaDato, String forfallsDato) { //Opprette objekt fra fil
		this.fakturaNummer = fakturaNummer;
		this.kundeNummer = kundeNummer;
		this.fakturaDato = fakturaDato;
		this.forfallsDato = forfallsDato;
	}

	public int getFakturaNummer() {
		return fakturaNummer;
	}

	public void setFakturaNummer(int fakturaNummer) {
		this.fakturaNummer = fakturaNummer;
	}

	public int getKundeNummer() {
		return kundeNummer;
	}

	public void setKundeNummer(int kundeNummer) {
		this.kundeNummer = kundeNummer;
	}

	public String getFakturaDato() {
		return fakturaDato;
	}

	public void setFakturaDato(String fakturaDato) {
		this.fakturaDato = fakturaDato;
	}

	public String getForfallsDato() {
		return forfallsDato;
	}

	public void setForfallsDato(String forfallsDato) {
		this.forfallsDato = forfallsDato;
	}
	
	public ArrayList<FakturaLinje> getData() {
		return data;
	}
	
	@Override
	public String toString() {
		return "Faktura [fakturaNummer=" + fakturaNummer + ", kundeNummer=" + kundeNummer + ", fakturaDato="
				+ fakturaDato + ", forfallsDato=" + forfallsDato + "]\n"
				+ linjene();
	}
	
	public String toFile() {
		return fakturaNummer + "," + kundeNummer + "," + fakturaDato + "," + forfallsDato;
	}
	
	
	public void leggTillFakturaLinje (FakturaLinje fl) {
		data.add(fl);
	}

	private String linjene() {
		String linje ="";
		for(FakturaLinje fl : data) {
			linje += fl.toString() + "\n";
		}
		double totalPris = calcFakturaPris();
		linje += "Total " + String.format("%.2f", totalPris);
		return linje;
	}

	public double calcFakturaPris() {
		double total = 0.0;
		for (FakturaLinje fl : data) {
			double pris = Double.parseDouble(fl.getPris());
			total += pris;
		}
		return total;
	}

}
