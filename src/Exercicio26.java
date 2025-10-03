import java.util.Locale;
import java.util.Scanner;

public class  Exercicio26{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double raio, area;

        System.out.println("Digite o raio do circulo:");
        raio = sc.nextDouble();

      area = Math.PI * (raio * raio);

      System.out.printf("Area: %.3f%n", area);
        

        sc.close();
    }
}