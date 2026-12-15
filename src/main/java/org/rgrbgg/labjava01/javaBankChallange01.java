package org.rgrbgg.labjava01;

import java.util.Scanner;

public class JavaBankChallange01 {

    public static void desafiosBancarios() {
        var scanner = new Scanner(System.in);
        System.out.println("Voce escolheu Desafios Bancários.");
        System.out.println("Escolha a atividade:");
        System.out.println("1. Validar Operacao");
        System.out.println("2. Validar Acesso");
        System.out.println("0. Voltar");
        var opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                validarOperacao();
                break;
            case 2:
                validarAcesso();
                break;
            case 0:
                System.out.println("Voltando...");
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    //01. Validar Operacao
    public static void validarOperacao () {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual é a operação bancária que você deseja realizar? (DEPOSITO, SAQUE ou TRANSFERENCIA)");
        String operacao = scanner.nextLine();

        boolean operacaoValida = false;
        
        // A validacao deve ser exata, respeitando maiusculas e minusculas.
        // Compare a entrada com os tres codigos permitidos.
        if (operacao.equals("DEPOSITO") || operacao.equals("SAQUE") || operacao.equals("TRANSFERENCIA")){
        // TODO: atualize a variavel operacaoValida para true se a operacao for DEPOSITO, SAQUE ou TRANSFERENCIA.
          operacaoValida = true;
        }

        System.out.println(operacaoValida ? "VALID" : "INVALID");

        scanner.close();
    }

    //02. Validar Acesso
    public static void validarAcesso() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Qual o codigo informado?");
    String codigoInformado = scanner.nextLine();
    System.out.println("Qual o codigo esperado?");
    String codigoEsperado = scanner.nextLine();
        
    System.out.println(codigoInformado.equals(codigoEsperado)?"ACESSO LIBERADO":"ACESSO NEGADO");
    }
}