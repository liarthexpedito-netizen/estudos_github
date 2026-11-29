import java.util.InputMismatchException;
import java.util.Scanner;

public class Calcular_idade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Digite seu nome: ");
            String nome = sc.nextLine();

            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();

            if (idade >= 18) {
                System.out.println(nome + " é maior de idade");
            } else {
                System.out.println(nome + " não é maior de idade");
            }
            
        } catch (InputMismatchException i) {
            System.out.println("Erro na entrada de dados, o campo 'idade' aceita apenas números inteiros");
        } finally {
            sc.close();
        }
    }
}
