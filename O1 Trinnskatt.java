import java.util.Scanner;

class O1Trinnskatt {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double inntekt = scanner.nextDouble();
		double skatt = 0.0;

		if (inntekt > 226100) {
			skatt += (Math.min(inntekt, 318300) - 226100) * 0.017;
		}
		if (inntekt > 318300) {
			skatt += (Math.min(inntekt, 725050) - 318300) * 0.040;
		}
		if (inntekt > 725050) {
			skatt += (Math.min(inntekt, 980100) - 725050) * 0.137;
		}
		if (inntekt > 980100) {
			skatt += (Math.min(inntekt, 1467200) - 980100) * 0.168;
		}
		if (inntekt > 1467200) {
			skatt += (inntekt - 1467200) * 0.178;
		}

		System.out.printf("%.2f%n", skatt);
		scanner.close();
	}
}
