import java.util.Locale;
import java.util.Scanner;

public class  Exercicio22{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double base, alt, area, per, dia;

        System.out.println("Digite a base do retângulo:");
        base = sc.nextDouble();

        System.out.println("Digite a altura do retângulo:");
        alt = sc.nextDouble();

        area = (base * alt);

        per = (base * 2) + (alt * 2);

        dia = Math.sqrt((base * base) + (alt * alt));

        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Perimetro: %.2f%n", per);
        System.out.printf("Diagonal: %.2f%n", dia);

        sc.close();
    }
}
