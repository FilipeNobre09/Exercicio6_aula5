// RA: 1261947790
// Aluno: Filipe Emanuel Nobre Santos Nogueira
//Data: 25/03/2026

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite um número:");
        int num = scan.nextInt();
        int multiplicador = 1;
        System.out.println("Tabuada:");

        while (multiplicador <=10) {
            int resultado = num*multiplicador;
            System.out.printf("%d X %d = %d", num, multiplicador, resultado);
            System.out.println(" ");
            multiplicador++;
        }

    }
}
