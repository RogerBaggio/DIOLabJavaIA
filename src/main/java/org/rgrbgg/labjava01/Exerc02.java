package org.rgrbgg.labjava01;

import java.util.Scanner;

public class Exerc02 {
    
    public static void estruturasControleJava() {
        var scanner = new Scanner(System.in);
        System.out.println("Voce escolheu  Estruturas de Controle em Java.");
        System.out.println("Escolha a atividade:");
        System.out.println("1. Gerador de tabuada");
        System.out.println("2. Avaliador de Indice de Massa Corporal (IMC)");
        //System.out.println("3. ");
        //System.out.println("4. ");
        System.out.println("0. voltar");
        var opcao = scanner.nextInt();
        
        switch (opcao) {
            case 1:
                geradorTabuada();
                break;
            case 2:
                avaliadorIMC();
                break;
            case 0:
                System.out.println("Voltando...");
                break;
            default:
                System.out.println("Opção inválida.");
        }

    }

    public static void geradorTabuada() {
        var scanner = new Scanner(System.in);
        System.out.println("Digite um numero para gerar a tabuada:");
        var numero = scanner.nextInt();
        System.out.printf("Tabuada do %d: \n", numero);
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d \n", numero, i, numero * i);
        }
    }
    
    public static void avaliadorIMC() {
        var scanner = new Scanner(System.in);
        System.out.println("Digite seu o em kg:");
        var peso = scanner.nextDouble();
        System.out.println("Digite a altura em metros:");
        var altura = scanner.nextDouble();
        var imc = peso / (altura * altura);
        System.out.printf("IMC calculado: %.2f \n", imc);
        if (imc <= 18.5) {
            System.out.println("Resultado: Abaixo do peso.");
        } else if (imc < 25) {
            System.out.println("Resultado: Peso ideal.");
        } else if (imc < 30) {
            System.out.println("Resultado: Levemente acima do peso.");
        } else if (imc < 35) {
            System.out.println("Resultado: Obesidade Grau I.");
        } else if (imc < 40) {
            System.out.println("Resultado: Obesidade Grau II (Severa).");
        } else {
            System.out.println("Resultado: Obesidade Grau III (Mórbida).");
        }
    }

}
