package h2; //Uebung 2, Hausaufgabe 2

public class H2_main {

	public static void main(String[] args) {
		
		int i = 1;
		int j = 3;
		int k = 2;
		int min = 0;
		int max = 0;
		
		// Annahme: Ohne Loops und Arrays, nur mit if und else
		// Annahme: i,j,k sind ungleich

		// Minimum
		if (i < j && i < k) {
            min = i;
        } else if (j < i && j < k) {
            min = j;
        } else {
            min = k;
        }

        // Maximum
        if (i > j && i > k) {
            max = i;
        } else if (j > i && j > k) {
            max = j;
        } else {
            max = k;
        }


        System.out.println("i = " + i + ", j = " + j + ", k = " + k);
        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " + max);
    }
}