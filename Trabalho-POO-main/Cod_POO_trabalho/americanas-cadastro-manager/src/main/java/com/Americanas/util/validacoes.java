package util;

import java.util.Scanner;

public class validacoes {

    public static String validarString(Scanner scanner, String mensagem) {
        String valor;
        do {
            System.out.print(mensagem);
            valor = scanner.nextLine().trim();
        } while (valor.isEmpty());
        return valor;
    }

    public static double validarDouble(Scanner scanner, String mensagem, double min) {
        double valor;
        do {
            System.out.print(mensagem);
            while (!scanner.hasNextDouble()) {
                System.out.println("⚠ Valor inválido! Digite um número.");
                scanner.next();
            }
            valor = scanner.nextDouble();
            scanner.nextLine(); // consumir quebra de linha //
        } while (valor <= min);
        return valor;
    }

    public static int validarInteiro(Scanner scanner, String mensagem, int min, int max) {
        int valor;
        do {
            System.out.print(mensagem);
            while (!scanner.hasNextInt()) {
                System.out.println("⚠ Valor inválido! Digite um número inteiro.");
                scanner.next();
            }
            valor = scanner.nextInt();
            scanner.nextLine();
        } while (valor < min || valor > max);
        return valor;
    }

    public static boolean validarCPF(String cpf) {
        return cpf != null && cpf.matches("\\d{11}");
    }

    public static boolean validarEmail(String email) {
        return email != null && email.contains("@");
    }
}
