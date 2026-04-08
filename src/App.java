// Nome: Miguel José
// RA: 1261944632
import java.util.Scanner;


public class App {

    public static boolean ehPar(int numero){
        if(numero %2 == 0){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um Número para saber se é par ou impar: ");
        int n1 = scanner.nextInt();

        boolean n = ehPar(n1);

         if(n){
            System.out.println("O número é PAR");
        }else{
            System.out.println("O número é ÍMPAR");
        }

        scanner.close();
    }
}
