import java.util.Scanner;

public class Calcular_idade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.print("Digite seu nome: ");
            String nome = sc.nextLine();

            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();

            if (idade >= 18) {
                System.out.println(nome + " é maior de idade");
            } else {
                System.out.println(nome + " não é maior de idade");
            }
            
        sc.close();
    }
}
