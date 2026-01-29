package domeneklasser;

import java.util.ArrayList;

public abstract class Kunde {
	
	private int kundeNummer;
	private String kundeNavn;
	private ArrayList<Faktura> fakturaene = new ArrayList<Faktura>();
	
	public Kunde() {}
	public Kunde(int kundeNummer, String kundeNavn) {
		this.kundeNummer = kundeNummer;
		this.kundeNavn = kundeNavn;
	}
	public int getKundeNummer() {
		return kundeNummer;
	}
	public String getKundeNavn() {
		return kundeNavn;
	}
	public void setKundeNummer(int kundeNummer) {
		this.kundeNummer = kundeNummer;
	}
	public void setKundeNavn(String kundeNavn) {
		this.kundeNavn = kundeNavn;
	}
	
	public void leggTillFaktura(Faktura f) {
		fakturaene.add(f);
	}
	
	public String toString() {
		return "KundeNummer: " + kundeNummer + "\tKundeNavn: " + kundeNavn; 
	}
	
	public String toFile() {
		return kundeNummer + "," + kundeNavn;
	}
	
	public String fakturaLista () {
		String lista = "";
		 for (Faktura f : fakturaene) { lista += f.toString() + "\n"; }
		return lista;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + kundeNummer;
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Kunde other = (Kunde) obj;
		if (kundeNummer != other.kundeNummer)
			return false;
		return true;
	}
	

}
