import java.util.Scanner;

public class bhaskara {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Double delta, x1, x2, a, b, c;

		System.out.println("Digite o valor de a: ");
		a = sc.nextDouble();

		System.out.println("Digite o valor de b: ");
		b = sc.nextDouble();

		System.out.println("Digite o valor de c: ");
		c = sc.nextDouble();

		delta = Math.pow(b, 2.0) - 4 * a * c;

		System.out.println("O valor de delta é " + delta);

		if (delta < 0) {
			System.out.println("Delta negativo, a equação não possui raízes.");
		} else if (delta == 0) {
			x1 = (-b) / (2.0 * a);
			System.out.println("A equação possui uma raiz real: x = " + x1);
		} else {
			x1 = ((-b) + Math.sqrt(delta)) / (2.0 * a);
			x2 = ((-b) - Math.sqrt(delta)) / (2.0 * a);
			System.out.println("O valor de x1 é " + x1 + " e o valor de x2 é " + x2);
		}

		sc.close();
	}
}