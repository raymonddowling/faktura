package kontroll;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.*;
import java.io.*;

import domeneklasser.*;

import hjelpeklasser.Fil;

public class KontrollSalgKunde {
	
	private TreeMap<Integer, Vare> varene = new TreeMap<Integer, Vare>();
	private HashMap<Integer, Kunde> kundene = new HashMap<Integer, Kunde>();
	private TreeMap<Integer, Faktura> fakturene = new TreeMap<Integer, Faktura>();
	private ArrayList<FakturaLinje> linjene = new ArrayList<FakturaLinje>();
	private ArrayList<KundeKontakt> meldingene = new ArrayList<KundeKontakt>();
	private final String VARERFIL = "varer.txt", KUNDERFIL = "kunder.txt", FAKTURAERFIL = "fakuraer.txt", LINJENEFIL = "linjene.txt", KONTAKTFIL = "meldingene.txt";
	
	
	private KontrollSalgKunde() {} 
	
	private static class KontrollSalgKundeHolder {
		private static final KontrollSalgKunde INSTANCE = new KontrollSalgKunde();
	}
	
	public static KontrollSalgKunde getInstance() {
		return KontrollSalgKundeHolder.INSTANCE;
	}
	
	public void nyPrivateKunde (String kundeNavn, String buttikReg) {
		int kundenummer = kundene.size() + 1; //tar ikke hensyn til evt. sletting
		PrivateKunde k = new PrivateKunde (kundenummer, kundeNavn, buttikReg);
		kundene.put(Integer.valueOf(kundenummer), k);
	}
	
	public void nyFirmaKunde (String kundeNavn, String telefon, double kredittgrense) {
		int kundenummer = kundene.size() + 1;
		FirmaKunde firma = new FirmaKunde (kundenummer,kundeNavn, telefon, kredittgrense);
		kundene.put(Integer.valueOf(kundenummer), firma);
	}
	
	public void nyKundeKontakt (Kunde kunde, String medling) {
		meldingene.add(new KundeKontakt(kunde, medling));
	}
	
	public void nyVare (String vareNavn, double pris) {
		int varenummer = 1;
		if (!varene.isEmpty()) {
			varenummer =  varene.lastKey().intValue() + 1;
		}
		Vare v = new Vare (varenummer, vareNavn, pris);
		varene.put(Integer.valueOf(varenummer), v);
	}
	
	public Faktura nyFaktura (int kundeNummer) {
		int fakturanr = 1;
		if (!fakturene.isEmpty()) {
			fakturanr = fakturene.lastKey().intValue() + 1;
		}
		Faktura f = new Faktura (fakturanr, kundeNummer);
		fakturene.put(Integer.valueOf(fakturanr) ,f);
		return f;
	}
	
	public FakturaLinje nyFakturaLinje (Vare varen, int antall, double rabatt, int fakturanr) {
		FakturaLinje fl = new FakturaLinje (varen, antall, rabatt, fakturanr);
		linjene.add(fl);
		return fl;
	}
	public FakturaLinje nyFakturaLinje (Vare varen, int antall, int fakturanr) { // Ingen rabatt til privatekunder
		FakturaLinje fl = new FakturaLinje (varen, antall, fakturanr);
		linjene.add(fl);
		return fl;
	}
	public void lagreFakturaLinje (FakturaLinje fl) {
		linjene.add(fl);
	}
	public void nullStilleRabatt(FakturaLinje fl) {
		fl.setRabatt(0);
	}
	
	public void leggLinjeIFaktura (Faktura f, FakturaLinje fl) {
		f.leggTillFakturaLinje(fl);
	}
	
	public void assocFakturaLinjeMedFaktura (Faktura f, FakturaLinje fl) {
		fl.setFakturanr(f.getFakturaNummer());
	}
	
	public void leggFakturaTillKunde (Faktura f, Kunde k) {
		k.leggTillFaktura(f);
	}
	
	public Vare finnVaren (int varnr) {
		return varene.get(Integer.valueOf(varnr));
	}
	
	public Kunde finnKunden (int kundenr) {
		return kundene.get(Integer.valueOf(kundenr));
	}
	
	public Faktura finnFaktura (int fakturanr) {
		return fakturene.get(Integer.valueOf(fakturanr));
	}
	
	public Faktura sistFaktura () {
		return fakturene.get(fakturene.lastKey());
	}
	
	public ArrayList<Kunde> kundeneList () {
		//returerne en liste over kundene fra hashmap
		ArrayList<Kunde> kundeLista = new ArrayList<Kunde>();
		kundeLista.addAll(kundene.values());
		return kundeLista;
	}
	
	public ArrayList<Vare> vareneList () {
		ArrayList<Vare> vareLista = new ArrayList<Vare>();
		vareLista.addAll(varene.values());
		return vareLista;
	}
	
	public ArrayList<FakturaLinje> fakturaensProdukter(Faktura f) {
		return f.getData();
	}
	
	public String FakturaTotal(Faktura f) {
		double total = f.calcFakturaPris();
		return String.format("%.2f", total);
	}
	
	/*
	 * ########### Les og skriv til / fra filer ###################
	 */
	
	public void lagre(char filKode) throws Exception {
		PrintWriter utfil;
		switch(filKode) {
		case 'v':
			try {
				utfil = Fil.lagSkriveForbindelse(VARERFIL);
				varene.forEach((key, obj) -> utfil.println(key + "," + obj.toFile()));
				utfil.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
		case 'k':
			try {
				utfil = Fil.lagSkriveForbindelse(KUNDERFIL);
				kundene.forEach((key, obj) -> utfil.println(key + "," + obj.toFile()));
				utfil.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
		case 'f':
			try {
				utfil = Fil.lagSkriveForbindelse(FAKTURAERFIL);
				fakturene.forEach((key, obj) -> utfil.println(key + "," + obj.toFile()));
				utfil.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
		case 'l':
			try {
				utfil = Fil.lagSkriveForbindelse(LINJENEFIL);
				for (FakturaLinje fl : linjene) {
					utfil.println(fl.toFile());
				}
				utfil.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
		case 'm':
			try {
				utfil = Fil.lagSkriveForbindelse(KONTAKTFIL);
				for (KundeKontakt m : meldingene) {
					utfil.println(m.toFile());
				}
				utfil.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			break;
		default :
			System.out.println("Igen fil");
		}
		
	}
	
	public void lastInnVarene() throws Exception {
		varene.clear();
		try {
			BufferedReader innfil = Fil.lagLeseForbindelse(VARERFIL);
			String linje = innfil.readLine();
			while (linje != null) {
				StringTokenizer innhold = new StringTokenizer(linje, ",");
				Integer key = Integer.valueOf(innhold.nextToken());
				int varenr = Integer.parseInt(innhold.nextToken());
				String vareNavn = innhold.nextToken();
				double pris = Double.parseDouble(innhold.nextToken());
				varene.put(key, new Vare(varenr, vareNavn, pris));
				linje = innfil.readLine();
			}
			innfil.close();
		}catch (Exception e) {
			throw new Exception("Kan ikke åpne fil");
		}
	}
	
	public void lastInnKundene() throws Exception {
		kundene.clear();
		try {
			BufferedReader innfil = Fil.lagLeseForbindelse(KUNDERFIL);
			String linje = innfil.readLine();
			while (linje != null) {
				StringTokenizer innhold = new StringTokenizer(linje, ",");
				Integer key = Integer.valueOf(innhold.nextToken());
				String type = innhold.nextToken();
				int knr = Integer.parseInt(innhold.nextToken());
				String kNavn = innhold.nextToken();
				if (type.charAt(0) == 'f') {
					String tel = innhold.nextToken();
					Double grense = Double.parseDouble(innhold.nextToken());
					kundene.put(key, new FirmaKunde (knr, kNavn, tel, grense));
				} else {
					String butikkReg = innhold.nextToken();
					kundene.put(key, new PrivateKunde (knr, kNavn, butikkReg));
				}
				linje = innfil.readLine();
			}
			innfil.close();
		} catch (Exception e) {
			throw new Exception("Kan ikke åpne fil");
		}
	}
	
	public void lastInnFakturaene() throws Exception {
		fakturene.clear();
		try {
			BufferedReader innfil = Fil.lagLeseForbindelse(FAKTURAERFIL);
			String linje = innfil.readLine();
			while (linje != null) {
				StringTokenizer innhold = new StringTokenizer(linje, ",");
				Integer key = Integer.valueOf(innhold.nextToken());
				int fakturanr = Integer.parseInt(innhold.nextToken());
				int kundenr = Integer.parseInt(innhold.nextToken());
				String fakturaDato = innhold.nextToken();
				String forfallsDato = innhold.nextToken();
				Faktura f = new Faktura (fakturanr, kundenr, fakturaDato, forfallsDato);
				fakturene.put(key, f);
				leggFakturaTillKunde(f, finnKunden(f.getKundeNummer()));
				linje = innfil.readLine();
			}
			innfil.close();
		} catch (Exception e) {
			throw new Exception("Kan ikke åpne fil");
		}
	}
	
	public void lastInnFakturLinjene() throws Exception {
		linjene.clear();
		try {
			BufferedReader innfil = Fil.lagLeseForbindelse(LINJENEFIL);
			String linje = innfil.readLine();
			while (linje != null) {
				StringTokenizer innhold = new StringTokenizer (linje, ",");
				int varenr = Integer.parseInt(innhold.nextToken());
				int  antall = Integer.parseInt(innhold.nextToken());
				double rabatt = Double.parseDouble(innhold.nextToken());
				int fakturanr = Integer.parseInt(innhold.nextToken());
				Vare v = finnVaren(varenr);
				FakturaLinje fl =  nyFakturaLinje(v, antall, rabatt, fakturanr);
				leggLinjeIFaktura(finnFaktura(fakturanr), fl);
				linje = innfil.readLine();
			}
			innfil.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception ("Kan ikke åpne fil");
		}
	}
	
	public void lastInnMeldingene() throws Exception {
		meldingene.clear();
		try {
			ArrayList<String> objekter = Fil.lesObjekter(KONTAKTFIL, "***");
			for(String o : objekter) {
				StringTokenizer innhold = new StringTokenizer(o, ",");
				int knr = Integer.parseInt(innhold.nextToken());
				String dato = innhold.nextToken();
				String mld = innhold.nextToken();
				Kunde k = finnKunden(knr);
				meldingene.add(new KundeKontakt (k, dato, mld));
			}
		} catch (Exception e) {
			throw new Exception ("Kan ikke åpne fil");
		}
	}
	
	/*
	 * ############## TESTING ###################
	 */
	
	public void printVarene () {
		System.out.println(varene);
		varene.forEach((vnr, desc) -> System.out.println("vnr: " + vnr + "desc: " + desc));
	}
	public void printKundene () {
		System.out.println();
		System.out.println(kundene);
		System.out.println();
	}
	
	public void printLinjene() {
		System.out.println(linjene);
	}
	
	
} // Kontroll Klass
