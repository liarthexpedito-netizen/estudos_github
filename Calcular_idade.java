import java.util.InputMismatchException;
import java.util.Scanner;

public class Calcular_idade  {
    public static void main(String[] args) throws Excecao_personalizada  {

        int idade;
        String nome;

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite seu nome");
            nome = sc.nextLine();
            System.out.print("Digite sua idade: ");
            idade = sc.nextInt();
        } catch (InputMismatchException i) {
            throw new Excecao_personalizada("O campo idade aceita apenas números inteiros.");
        }
        
        System.out.println("Seu nome é " + nome + " e você tem " + idade + " de idade."); 
    }
}

class Excecao_personalizada extends Exception {
    public Excecao_personalizada(String mensagem) {
        super(mensagem);
    }
}
