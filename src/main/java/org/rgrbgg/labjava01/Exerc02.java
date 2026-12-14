package org.rgrbgg.labjava01;

import java.util.Scanner;

public class Exerc02 {
    
    public static void estruturasControleJava() {
        var scanner = new Scanner(System.in);
        System.out.println("Voce escolheu Estruturas de Controle em Java.");
        System.out.println("Escolha a atividade:");
        System.out.println("1. Gerador de tabuada");
        System.out.println("2. Avaliador de Indice de Massa Corporal (IMC)");
        System.out.println("3. Gerador de numeros pares ou impares");
        System.out.println("4. Divisao ate resto diferente de zero");
        System.out.println("0. voltar");
        var opcao = scanner.nextInt();
        
        switch (opcao) {
            case 1:
                geradorTabuada();
                break;
            case 2:
                avaliadorIMC();
                break;
            case 3:
                geradorNumerosParesImpares();
                break;
            case 4:
                divisaoPorZero();
                break;
            case 0:
                System.out.println("Voltando...");
                break;
            default:
                System.out.println("Opcao invalida.");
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
            System.out.println("Resultado: Obesidade Grau III (Morbida).");
        }
    }

    public static void geradorNumerosParesImpares() {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro numero");
        var numero1 = scanner.nextInt();
        System.out.println("Digite um segundo numero, maior q o anterior, para gerar a lista de pares ou impares");
        var numero2 = scanner.nextInt();
        System.out.println("Escolha o tipo de listagem:");
        System.out.println("1. Numeros Impares");
        System.out.println("2. Numeros Pares");
        var escolha = scanner.nextInt();

        if (escolha == 1) {
            System.out.printf("Gerando numeros impares de %d ate %d \n", numero1, numero2);
            for (int i = numero1; i <= numero2; i++) {
               if (i % 2 != 0) {
                   System.out.print(i +", ");
               }
            }
        } else if (escolha == 2) {
            System.out.printf("Gerando numeros pares de %d ate %d \n", numero1, numero2);
            for (int i = numero1; i <= numero2; i++) {
                if (i % 2 == 0) {
                    System.out.print(i +", ");
                } 
            } 
        } else {
            System.out.println("Opcao invalida.");
        }
    }

    public static void divisaoPorZero() {
        var scanner = new Scanner(System.in);
        System.out.println("Digite um numero para a divisao");
        var divisor = scanner.nextInt();
        var resultado = 0;

        while (resultado == 0) {
            System.out.println("Digite o segundo numero para iniciar a divisao");
            var numero = scanner.nextInt();
            if (numero > divisor) {
                resultado = numero % divisor;
                System.out.println("Resultado da divisao: " + resultado);
            } else {
                System.out.println("Digite outro numero.");
            }
        }
        System.out.println("Fim, resto da divisao diferente de zero.");
    }

}
