import java.util.Locale;
import java.util.Scanner;

public class  Exercicio21{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double lar, com, val, te, vf;

        System.out.println("Digite a largura do terreno:");
        lar = sc.nextDouble();

        System.out.println("Digite o comprimento do terreno:");
        com = sc.nextDouble();

        System.out.println("Digite o valor por metro quadrado:");
        val = sc.nextDouble();

        te = (lar * com);

        vf = (te * val);

        System.out.printf("Area do terreno: %.2f%n", te);
        System.out.printf("Preço do terreno: %.2f%n", vf);





        sc.close();
    }
}
