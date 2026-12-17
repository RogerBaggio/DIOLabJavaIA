package org.rgrbgg.labjava01;

import java.util.Scanner;

public class Exerc03 {

    public static void abstracaoEncapsulamentoJava() {
        var scanner = new Scanner(System.in);
        System.out.println("Java e a Arte da Abstracao com Classes e Encapsulamento.");
        System.out.println("Escolha a atividade:");
        System.out.println("1. Calcular Idade");
        System.out.println("2. Calcular Area do Quadrado");
        System.out.println("3. Calcular Area do retangulo");
        System.out.println("0. Voltar");
        var opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                //exercicioContaBancaria();
                System.out.println("Funcao ainda nao implementada.");
                break;
            case 2:
                //exercicioFunçoesAutomovel();
                System.out.println("Funcao ainda nao implementada.");
                break;
            case 3:
                exercicioSistemaPetShop();
                break;
            case 0:
                System.out.println("Voltando...");
                break;
            default:
                System.out.println("Opcao invalida.");
        }

    }


    public static void exercicioSistemaPetShop() {
        PetShop.exercicioSistemaPetShop();
    }
}
