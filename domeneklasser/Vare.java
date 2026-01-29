package domeneklasser;

public class Vare {
	
	private int varenr;
	private String vareNavn;
	private double pris;
	
	public Vare(int varenr, String vareNavn, double pris) {
		this.varenr = varenr;
		this.vareNavn = vareNavn;
		this.pris = pris;
	}

	public int getVarenr() {
		return varenr;
	}

	public void setVarenr(int varenr) {
		this.varenr = varenr;
	}

	public String getVareNavn() {
		return vareNavn;
	}

	public void setVareNavn(String vareNavn) {
		this.vareNavn = vareNavn;
	}

	public double getPris() {
		return pris;
	}

	public void setPris(double pris) {
		this.pris = pris;
	}

	@Override
	public String toString() {
		
		return "VNr: " + varenr + " - " + vareNavn + " (enhetspris: " + String.format("%.2f", pris) + ")";
	}
	
	public String toFile() {
		return varenr + "," + vareNavn + "," + pris ;
	}
	
}
