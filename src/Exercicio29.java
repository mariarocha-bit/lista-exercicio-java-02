import java.util.Locale;
import java.util.Scanner;

public class  Exercicio29{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double a, b, c, aq, at, atz;

        System.out.println("Digite a medida A:");
        a = sc.nextDouble();

        System.out.println("Digite a medida B:");
        b = sc.nextDouble();

        System.out.println("Digite a medida C:");
        c = sc.nextDouble();

       aq = a * a;
       at = (a * b) / 2;
       atz = ((a + b) * c) / 2;

      System.out.printf(" Area do quadrado: %.2f%n", aq);
      System.out.printf(" Area do triangulo: %.2f%n", at);
      System.out.printf(" Area do trapezio: %.2f%n", atz);
        

        sc.close();
    }
}