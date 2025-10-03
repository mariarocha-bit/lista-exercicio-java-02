import java.util.Locale;

public class  Exercicio23{
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);

        double idd = 25;
        double id = 30;
        
        String nome = "Ana Paula";
        String nom = "Carlos Jose";

        System.out.println("Dados da primeira pessoa:");
        System.out.println("Nome: " + nome);
        System.out.printf("Idade: %.2f%n",idd);

        System.out.println("Dados da segunda pessoa:");
        System.out.println("Nome: " + nom);
        System.out.printf("Idade: %.2f%n",id);

        double me = (idd + id) /2;

        System.out.printf("A idade média da %s e do %s é de: %.1f%n", nome, nom, me);
    }
}
