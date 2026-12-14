package org.rgrbgg.labjava01;

import java.util.Scanner;

public class Exerc01 {

    public static void fundamentosLinguagemJava() {
        var scanner = new Scanner(System.in);
        System.out.println("Voce escolheu Fundamentos da Linguagem de Programacao Java.");
        System.out.println("Escolha a atividade:");
        System.out.println("1. Calcular Idade");
        System.out.println("2. Calcular Area do Quadrado");
        System.out.println("3. Calcular Area do retangulo");
        System.out.println("4. Calcular diferenca de idades");
        System.out.println("0. Voltar");
        var opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                calcularIdade();
                break;
            case 2:
                calcularAreaQuadrado();
                break;
            case 3:
                calcularAreaRetangulo();
                break;
            case 4:
                calcularDiferencaIdades();
                break;
            case 0:
                System.out.println("Voltando...");
                break;
            default:
                System.out.println("Opcao invalida.");
        }

    }

    public static void calcularIdade() {
        var scanner = new Scanner(System.in);
        System.out.println("Qual o seu nome?");
        var nome = scanner.nextLine();
        System.out.println("Qual seu ano de nascimento?");
        var anoNascimento = scanner.nextInt();
        System.out.printf("Ola %s, voce tem %s anos. \n", nome, 2026 - anoNascimento);
    }

    public static void calcularAreaQuadrado() {
        var scanner = new Scanner(System.in);
        System.out.println("Qual o tamanho, em metros, do lado do quadrado?");
        var lado = scanner.nextDouble();
        System.out.printf("Area do quadrado: %.2f metros quadrados. \n", lado * lado);
    }

    public static void calcularAreaRetangulo() {
        var scanner = new Scanner(System.in);
        System.out.println("Qual o tamanho, em metros, da base do retangulo?");
        var base = scanner.nextDouble();
        System.out.println("Qual o tamanho, em metros, da altura do retangulo?");
        var altura = scanner.nextDouble();
        System.out.printf("Area do retangulo: %.2f metros quadrados. \n", base * altura);
    }

    public static void calcularDiferencaIdades() {
        var scanner = new Scanner(System.in);
        System.out.println("Qual o nome da primeira pessoa?");
        var nome1 = scanner.nextLine();
        System.out.println("Qual o ano de nascimento da primeira pessoa?");
        var anoNascimento1 = Integer.parseInt(scanner.nextLine());
        System.out.println("Qual o nome da segunda pessoa?");
        var nome2 = scanner.nextLine();
        System.out.println("Qual o ano de nascimento da segunda pessoa?");
        var anoNascimento2 = Integer.parseInt(scanner.nextLine());
        System.out.printf("Diferenca de idade entre %s e %s: %d anos. \n", nome1, nome2, Math.abs(anoNascimento1 - anoNascimento2));
    }

}
