package domeneklasser;


public class PrivateKunde extends Kunde {
	private String buttikReg;

	public PrivateKunde(int kundeNummer, String kundeNavn, String buttikReg) {
		super(kundeNummer, kundeNavn);
		this.buttikReg = buttikReg;
	}

	public String getButtikReg() {
		return buttikReg;
	}

	public void setButtikReg(String buttikReg) {
		this.buttikReg = buttikReg;
	}
	
	@Override
	public String toString() {
		return super.toString(); // Grunnen til å implementere metoden fallt bort etterhvert.
	}
	
	@Override
	public String toFile() {
		return "p," + super.toFile() + "," + buttikReg;
	}

}
