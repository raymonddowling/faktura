package domeneklasser;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

import hjelpeklasser.Regnskap;
import kontroll.KontrollSalgKunde;

public class testCal {

	private static final Locale NB = new Locale("NB");

/*	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * GregorianCalendar today = new GregorianCalendar (); GregorianCalendar
		 * birthday = new GregorianCalendar (1977, 11, 20); GregorianCalendar forfall =
		 * (GregorianCalendar)birthday.clone(); forfall.add(Calendar.DAY_OF_MONTH, 14);
		 * 
		 * //System.out.println(today.toString());
		 * System.out.println(today.get(Calendar.YEAR) + "/" +
		 * today.getDisplayName(Calendar.MONTH, 2, NB) + "/" +
		 * today.get(Calendar.DAY_OF_MONTH)); // for (int i = 0; i < 20; i ++) { //
		 * System.out.println("Field: " + i + "\t" + birthday.get(i)); // }
		 * //System.out.println(birthday.getDisplayName(Calendar.MONTH, 0, NULL));
		 * System.out.println(birthday.getDisplayName(2, 2, NB));
		 * System.out.println(birthday.getDisplayName(Calendar.MONTH, 2, NB));
		 * //System.out.println(Calendar.MARCH); System.out.println("Forfall: " +
		 * forfall.get(Calendar.DAY_OF_MONTH) + "-" + forfall.getDisplayName(2,2,NB) +
		 * "-" + forfall.get(1));
		 * 
		 * String test = forfall.get(Calendar.DAY_OF_MONTH) + "-" +
		 * forfall.getDisplayName(2, 2, NB); System.out.println("Fin Dato: " + test);
		 * System.out.println(test.charAt());
		
		
		KontrollSalgKunde ksg = KontrollSalgKunde.getInstance(); */
		
		/*ksg.nyVare("Hammer", 105.90);
		ksg.nyVare("Skrutrekker", 88.90);
		ksg.nyPrivateKunde("Hansen", "Oslo");
		ksg.nyPrivateKunde("Nora", "Trondheim butikken");
		ksg.nyFirmaKunde("Meg AS", "123", 10000.00);
		
		
		Kunde k = ksg.finnKunden(1);
		ksg.nyFaktura(k.getKundeNummer());
		Faktura sist = ksg.sistFaktura();
		FakturaLinje fl = ksg.nyFakturaLinje(ksg.finnVaren(1), 2, sist.getFakturaNummer());
		ksg.leggLinjeIFaktura(sist, fl);
		fl = ksg.nyFakturaLinje(ksg.finnVaren(2), 3, sist.getFakturaNummer());
		ksg.leggLinjeIFaktura(sist, fl);
		ksg.leggFakturaTillKunde(sist, ksg.finnKunden(sist.getKundeNummer()));
		System.out.println(k);
		System.out.println("Ny Faktura");
		ksg.nyFaktura(k.getKundeNummer());
		sist = ksg.sistFaktura();
		fl = ksg.nyFakturaLinje(ksg.finnVaren(2), 12, sist.getFakturaNummer());
		sist.leggTillFakturaLinje(fl);
		ksg.leggFakturaTillKunde(sist, k);
		System.out.println(k);
		k = ksg.finnKunden(3);
		ksg.nyFaktura(k.getKundeNummer());;
		sist = ksg.sistFaktura();
		fl = ksg.nyFakturaLinje(ksg.finnVaren(1), 10, 50.00, sist.getFakturaNummer());
		ksg.leggLinjeIFaktura(sist, fl);
		fl = ksg.nyFakturaLinje(ksg.finnVaren(2), 5, 20.00, sist.getFakturaNummer());
		ksg.leggLinjeIFaktura(sist, fl);
		ksg.leggFakturaTillKunde(sist, k);
		System.out.println(ksg.finnKunden(3));
		
		System.out.println("\nSkriv ALT til fil ");
		char[] koder = {'v', 'k', 'f', 'l'};
		for (char filKode : koder) {
 			System.out.println(filKode);
			
			try { ksg.lagre(filKode);
			} catch (Exception e) {
				e.printStackTrace();
			}
		*/	 
		/* ###################################################
		 * ####### INNLESING AV ALLE FILENE ##################
		 * ###################################################
		 * ## 1. Vare
		 * ## 2. Kunder
		 * ## 3. Faktura
		 * ## 4. Linje
		 * ###################################################
		 */
	
/*	try {
		ksg.lastInnVarene();
	} catch (Exception e) {
		e.printStackTrace();
	}
//	ksg.printVarene();
	
	try {
		ksg.lastInnKundene();
	} catch (Exception e) {
		e.printStackTrace();
	}
//	ksg.printKundene();
	
	try {
		ksg.lastInnFakturaene();
	} catch (Exception e) {
		e.printStackTrace();
	}
	
	try {
		ksg.lastInnFakturLinjene();
	} catch (Exception e) {
		e.printStackTrace();
	} 
	ksg.printLinjene(); 
	
	try {
		ksg.lastInnMeldingene();
	} catch (Exception e) {
		e.printStackTrace();
	}

	}//main */

} // klasse
