import java.util.Scanner;

public class Fakultet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n = 0;
        do {
            System.out.print("Skriv inn et heltall større enn 0: ");
            n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Tallet må være større enn 0. Vennligst prøv igjen.");
            }
        } while (n <= 0);
        
        long faktorial = 1;
        for (int i = 1; i <= n; i++) {
            faktorial *= i;
        }

        System.out.println(n + "! = " + faktorial);
        
        scanner.close();
    }
}