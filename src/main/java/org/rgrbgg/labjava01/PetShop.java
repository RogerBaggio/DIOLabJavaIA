package org.rgrbgg.labjava01;

import java.util.Scanner;

public class PetShop {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao PetShop!");
        System.out.println("Escolha uma opcao:");
        System.out.println("1. Colocar pet na maquina de banho");
        System.out.println("2. Retirar pet da maquina de banho");
        System.out.println("3. Dar banho no pet");
        System.out.println("4. Verificar status de banho do pet");
        System.out.println("5. Verificar nivel de agua da maquinda");
        System.out.println("6. Verificar nivel de shampoo da maquina");
        System.out.println("7. Reabastecer agua da maquina de banho");
        System.out.println("8. Reabastecer shampoo da maquina de banho");
        System.out.println("9. Higienizar maquina de banho");
        System.out.println("0. Sair");

        Scanner scanner = new Scanner(System.in);
        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("1. em desenvolvimento");
                break;
            case 2:
                System.out.println("2. em desenvolvimento");
                break;
            case 3:
                System.out.println("3. em desenvolvimento");
                break;
            case 4:
                System.out.println("4. em desenvolvimento");
                break;
             case 5:
                System.out.println("5. em desenvolvimento");
                break;
            case 6:
                System.out.println("6. em desenvolvimento");
                break;
             case 7:
                System.out.println("7. em desenvolvimento");
                break;
            case 8:
                System.out.println("8. em desenvolvimento");
                break;
            case 9:
                System.out.println("9. em desenvolvimento");
                break;
            case 0:
                System.out.println("Saindo... Obrigado e volte sempre!");
                break;
            default:
                System.out.println("Opcao invalida.");
        }

        scanner.close();
    }
}