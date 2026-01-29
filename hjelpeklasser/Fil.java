package hjelpeklasser;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Fil {
	
	public static PrintWriter lagSkriveForbindelse(String filnavn) {
		try {
			FileWriter filForbindelse = new FileWriter(filnavn);				
			BufferedWriter skriveBuffer = new BufferedWriter(filForbindelse);
			PrintWriter skriver = new PrintWriter(skriveBuffer);
			return skriver;			
		}catch(IOException e) {return null;}
	} //Metode
	
	public static BufferedReader lagLeseForbindelse(String filnavn) {
		try {
			FileReader filForbindelse = new FileReader(filnavn);
			BufferedReader leser = new BufferedReader(filForbindelse);
			return leser;
		}catch(IOException e){return null;}		
	} //metode{
	
	public static ArrayList<String> lesObjekter(String filnavn, String endOfObject) { // Når objektet innholder \n karakter
		Scanner scan;
		ArrayList<String> objekter = new ArrayList<>();
		try {
			scan = new Scanner(new File(filnavn));
			scan.useDelimiter(Pattern.compile(endOfObject));
			while(scan.hasNext()) {
				objekter.add(scan.next());
			}
			return objekter;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return null;
		}
		
	}

}
