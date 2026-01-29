package hjelpeklasser;

import java.util.GregorianCalendar;
import java.util.Calendar;
import java.util.Locale;

public class Regnskap {
	
	private static final Locale NB = new Locale("NB");  //bruk norske navn på datoene
	private static final GregorianCalendar idag = new GregorianCalendar();
	
	public static String fakturaDato () {
		return lokalDato(idag);
	}
	
	public static String forfallsDato () {
		GregorianCalendar forfallsDato = (GregorianCalendar)idag.clone();
		forfallsDato.add(Calendar.DAY_OF_MONTH, 14); //Betalingsfrist 14 dag frem i tid
		return lokalDato(forfallsDato);
	}
	
	private static String lokalDato (GregorianCalendar dato) {
		String måned = dato.getDisplayName(2, 2, NB); // fullt navn på måned 
		return dato.get(Calendar.DAY_OF_MONTH) + "-" + måned + "-" + dato.get(Calendar.YEAR);
	}
}
