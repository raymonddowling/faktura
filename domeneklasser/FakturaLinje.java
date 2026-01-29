package domeneklasser;

public class FakturaLinje {
	
	private Vare varen;
	private int antall;
	private double rabatt;
	private int fakturanr; // for lesing fra fil og assosiasjon.

	public FakturaLinje(Vare varen, int antall, double rabatt, int faktuaranr) {
		this.varen = varen;
		this.antall = antall;
		this.rabatt = rabatt;
		this.fakturanr = faktuaranr;
	}
	
	public FakturaLinje(Vare varen, int antall, int fakturanr) {
		this.varen = varen;
		this.antall = antall;
		this.fakturanr = fakturanr;
		rabatt = 0.0;
	}
	
	public FakturaLinje(Vare varen, int antall, double rabatt) { //midlertidlig ukjent fakturanummer
		this.varen = varen;
		this.antall = antall;
		this.rabatt = rabatt;
	}

	public int getAntall() {
		return antall;
	}
	
	public void setAntall(int antall) {
		this.antall = antall;
	}
	
	public String getRabatt() {
		return String.format("%.2f", rabatt);
	}
	
	public void setRabatt(double rabatt) {
		this.rabatt = rabatt;
	}
	
	public int getFakturanr() {
		return fakturanr;
	}

	public void setFakturanr(int fakturanr) {
		this.fakturanr = fakturanr;
	}

	public String getPris() {
		return (calcTotalPris());
	}

	
	public String getVaren() { return varen.toString(); }
	 
	public String toString() {
		return "Vare nr: " + varen.getVarenr() + " Vare Navn: " + varen.getVareNavn() + " Antall : " + antall	 + " Pris: " + String.format("%.2f", varen.getPris()) + " Rabatt: " + String.format("%.2f", rabatt) + " Total Pris: " + calcTotalPris();
	}
	
	public String toFile() {
		return varen.getVarenr() + "," + antall + "," + rabatt + "," + fakturanr;
	}
	
	private String calcTotalPris() {
		double total =  (varen.getPris() - rabatt) * antall;
		return String.format("%.2f", total);
	}


	

}
