import java.util.Locale;
import java.util.Scanner;

public class  Exercicio24{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int vx, vy, soma;

        System.out.println("Digite o valor de X:");
        vx = sc.nextInt();

        System.out.println("Digite o valor de Y:");
        vy = sc.nextInt();

        soma = (vx + vy);

        System.out.printf("SOMA = %d%n ", soma);

        sc.close();
    }
}
