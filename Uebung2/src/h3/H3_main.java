package h3; //Uebung 2, Hausaufgabe 3

public class H3_main {

	public static void main(String[] args) {
		
		int i = 140;
		int j = 150;
		int k = 2;
		
		boolean Ausdruck1;
			Ausdruck1 = i > j ;// Wann Klammer und wann nicht?
		boolean Ausdruck2;
			Ausdruck2 = i > 200;
		boolean Ausdruck3;
			Ausdruck3 = j > 100;
			
		k = -10;
		
		/* 1.)
		 * Ist Ausdruck 1 wahr und Ausdruck 2 und Ausdruck 3 sind nicht wahr, dann wird k auf 1 gesetzt.
		*/
		if ((Ausdruck1 == true) && (Ausdruck2 == false) && (Ausdruck3 == false)) {
			k = 1;
		}
		
		/* 2.)
		 * Sind Ausdruck 1 und Ausdruck 2 wahr und ist Ausdruck 3 nicht wahr, dann wird kauf 2 gesetzt.
		*/
		if ((Ausdruck1 == true) && (Ausdruck2 == true) && (Ausdruck3 == false)) {
			k = 2;
		}
		
		/* 3.)
		 * Sind Ausdruck 1 und Ausdruck 2 und Ausdruck 3 wahr, dann wird k auf 3 gesetzt.
		*/
		if ((Ausdruck1 == true) && (Ausdruck2 == true) && (Ausdruck3 == true)) {
			k = 3;
		}
		
		/* 4.)
		 * Sind alle drei Ausdrücke nicht wahr, dann hat k den Wert 4 nach Abschluss des Programms.
		*/
		if ((Ausdruck1 == false) && (Ausdruck2 == false) && (Ausdruck3 == false)) {
			k = 4;
		}
		
		/* 5.)
		 * In allen anderen Fällen hat k den Wert -10 nach Abschluss des Programms.
		k wird in Zeile 18 auf -10 gesetzt
		*/
		
        System.out.println("i = " + i + ", j = " + j + ", k = " + k);
    }
}