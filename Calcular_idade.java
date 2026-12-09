import java.util.Scanner;
import java.util.InputMismatchException;
import  java.util.Locale;

public class Calcular_idade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        try {

            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();

            System.out.println("Seu nome é " + nome + " e você tem " + idade + " anos de idade.");

        } catch (InputMismatchException i) {
            System.out.println("Erro no campo de entrada 'idade', digite apenas números inteiros.");
        }
        
        sc.close();
    }
}
