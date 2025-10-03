import java.util.Locale;
import java.util.Scanner;

public class  Exercicio210{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int ds, h, m, s, r;

        System.out.println("Digite a duração em segundos:");
        ds = sc.nextInt();

        h = ds / 3600;
        r = ds % 3600;
        m = r / 60;
        s = r % 60;

      System.out.println(h + ":" + m + ":" + s);
        

        sc.close();
    }
}