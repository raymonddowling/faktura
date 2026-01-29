package domeneklasser;


public class FirmaKunde extends Kunde {

	private String telefonenr;
	private double kredittgrense;

	public FirmaKunde(int kundeNummer, String kundeNavn, String telefonenr, double kredittgrense) {
		super(kundeNummer, kundeNavn);
		this.telefonenr = telefonenr;
		this.kredittgrense = kredittgrense;
	}

	public String getTelefonenr() {
		return telefonenr;
	}

	public void setTelefonenr(String telefonenr) {
		this.telefonenr = telefonenr;
	}

	public double getKredittgrense() {
		return kredittgrense;
	}

	public void setKredittgrense(double kredittgrense) {
		this.kredittgrense = kredittgrense;
	}
	
	@Override
	public String toString() { // Grunnen til implementering av metoden falt bort etterhvert.
		return super.toString(); 
	}
	
	@Override
	public String toFile() {
		return "f," + super.toFile() + "," + telefonenr + "," + kredittgrense;
	}
	
	

}
