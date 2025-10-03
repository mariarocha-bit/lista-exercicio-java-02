import java.util.Locale;
import java.util.Scanner;

public class  Exercicio27{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double vh, ht, pag;
        String nome;

        System.out.println("Digite seu nome:");
        nome = sc.nextLine();

        
        System.out.println("Digite valor por hora:");
        vh = sc.nextDouble();

        
        System.out.println("Digite as horas trabalhadas:");
        ht = sc.nextDouble();

       pag = (vh *ht);

      System.out.printf("O pagamento para %s deve ser %.2f%n",nome, pag);
        

        sc.close();
    }
}