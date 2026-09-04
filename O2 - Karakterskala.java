import java.util.Scanner;

public class KarakterKonverterer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Skriv inn poengsum for student " + i + ":  ");
            int poengsum = scanner.nextInt();
            
            while (poengsum < 0 || poengsum > 100) {
                System.out.println("Feil: Ugyldig poengsum! Poengsummen må være mellom 0 og 100.");
                System.out.print("Skriv inn poengsum for student " + i + " på nytt:  ");
                poengsum = scanner.nextInt();
            }
            
            char karakter;
            if (poengsum >= 90) {
                karakter = 'A';
            } else if (poengsum >= 80) {
                karakter = 'B';
            } else if (poengsum >= 60) {
                karakter = 'C';
            } else if (poengsum >= 50) {
                karakter = 'D';
            } else if (poengsum >= 40) {
                karakter = 'E';
            } else {
                karakter = 'F';
            }
            
            System.out.println("Karakter:  " + karakter);
            System.out.println(); 
        }
        
        scanner.close();
    }
}
