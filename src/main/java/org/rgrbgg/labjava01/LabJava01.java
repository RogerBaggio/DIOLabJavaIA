package org.rgrbgg.labjava01;

import java.util.Scanner;

import static org.rgrbgg.labjava01.Exerc01.fundamentosLinguagemJava;
import static org.rgrbgg.labjava01.Exerc02.estruturasControleJava;
import static org.rgrbgg.labjava01.JavaBankChallange01.desafiosBancarios;

public class LabJava01 {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Escolha o modulo de exercicios:");
        System.out.println("1. Fundamentos da Linguagem de Programacao Java");
        System.out.println("2. Estruturas de Controle em Java");
        System.out.println("3. Java e a Arte da Abstracao com Classes e Encapsulamento");
        System.out.println("9. Desafios Bancarios");
        System.out.println("0. Sair");
        var opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                fundamentosLinguagemJava();
                break;
            case 2:
                estruturasControleJava();
                break;
            case 3:
                break;
            case 9:
                desafiosBancarios();
                break;
            case 0:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("Opcao invalida.");
        }

    }

}
