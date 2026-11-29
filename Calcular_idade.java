import java.util.InputMismatchException;
import java.util.Scanner;
import  java.util.Locale;

public class Calcular_idade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        try {

            System.out.print("Digite seu nome: ");
            String nome = sc.nextLine();
            
            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();

            System.out.print("Digite sua altura: ");
            Double altura = sc.nextDouble();

           if (idade >= 18 && altura >= 1.60) {
                System.out.println(nome + " está apto a servir ao exército brasileiro.");
            } else if (idade < 18) {
                System.out.println(nome + " não possui idade mínima");
            } else if (altura < 1.60) {
                System.out.println(nome + " não possui estatura mínima");
            }
            
        } catch (InputMismatchException i) {
            System.out.println("Erro na entrada de dados, o campo 'idade' aceita apenas números inteiros");
        } finally {
            sc.close();
        }
    }
}
