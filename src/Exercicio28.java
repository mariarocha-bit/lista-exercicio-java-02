import java.util.Locale;
import java.util.Scanner;

public class  Exercicio28{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double dp, cg, cm;

        System.out.println("Digite a distancia percorrida:");
        dp = sc.nextDouble();

        System.out.println("Digite o combustivel gasto:");
        cg = sc.nextDouble();

       cm = (dp / cg);

      System.out.printf("O consumo médio de ser de %.3f%n" ,cm);
        

        sc.close();
    }
}