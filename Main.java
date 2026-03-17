import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("digite um número: ");

        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        System.out.println("Digite outro número: ");
        Scanner sc2 = new Scanner(System.in);
        int num2 = sc2.nextInt();

        System.out.println("Escolha uma operação: 1.soma , 2.subtração , 3.multiplicação , 4.divisão");
        Scanner sc3 = new Scanner(System.in);
        int op = sc3.nextInt();

        if (op == 1) {
            System.out.println("A soma de " + num1 + " e " + num2 + " é igual a : " + (num1 + num2));

        } else if (op == 2) {
            System.out.println("A diferença entre " + num1 + " e " + num2 + " é igual a : " + (num1 - num2));

        } else if (op == 3) {
            System.out.println("A multiplicação entre " + num1 + " e " + num2 + " é igual a: " + (num1 * num2));

        } else if (op == 4) {
            System.out.println("A divisão entre " + num1 + " e " + num2 + " é igual a: " + (num1 / num2));

        } else {
            System.out.println("Você digitou valores inválidos, encerrando o sistema.");
        }
        sc.close();
        sc2.close();
        sc3.close();

    }
}