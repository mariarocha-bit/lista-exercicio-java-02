import java.util.Locale;
import java.util.Scanner;

public class  Exercicio25{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double pu, qc, dr, tro;

        System.out.println("Digite o preço unitario do produto:");
        pu = sc.nextDouble();

        System.out.println("Digite a quantidade comprada:");
        qc = sc.nextDouble();

        System.out.println("Digite o dinheiro recebido :");
        dr = sc.nextDouble();

    
      tro = dr - (pu * qc);

      System.out.printf("Troco: %.2f%n", tro);
        

        sc.close();
    }
}