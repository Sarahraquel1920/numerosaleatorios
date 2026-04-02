import java.util.Random;

public class Principal {
    public static void main(String[] args) throws Exception {

        Random rand = new Random();
        int numero = rand.nextInt(100);

        int n1 = rand.nextInt(100);
        int n2 = rand.nextInt(100);

        int soma = n1 + n2;

        System.out.println("Número: " + n1 );
        System.out.println("Número: " + n2 );
        System.out.println("Resultado: " + soma);

        
    }
}
