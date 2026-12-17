package org.rgrbgg.labjava01;

import java.util.Scanner;

public class PetShop {

    private final static Scanner scanner = new Scanner(System.in);
    
    private final static PetWashingMachine petWashingMachine = new PetWashingMachine();

    public static void exercicioSistemaPetShop() {

        System.out.println("Bem-vindo ao PetShop!\n");
        var opcao = -1;

        do {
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
        
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    setPetInWashingMachine();
                    break;
                case 2:
                    removePetFromWashingMachine();
                    break;
                case 3:
                    startPetBath();
                    break;
                case 4:
                    checkMachineOccupancy();
                    break;
                case 5:
                    checkWaterLevel();
                    break;
                case 6:
                    checkShampooLevel();
                    break;
                case 7:
                    refillWater();
                    break;
                case 8:
                    refillShampoo();
                    break;
                case 9:
                    sanitizeWashingMachine();
                    break;
                case 0:
                    System.out.println("Saindo... Obrigado e volte sempre!");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void setPetInWashingMachine() {
        if (petWashingMachine.getPet() != null) {
            System.out.println("Ja ha um pet na maquina de banho. Retire o pet atual antes de colocar outro.");
            return;
        }
        
        if (!petWashingMachine.isClean()) {
            System.out.println("A maquina de banho precisa ser higienizada antes de colocar um pet.");
            return;
        }

        System.out.println("Digite o nome do pet:");
        
        var petName = scanner.next();
        if(petName == null || petName.isEmpty()) {
            System.out.println("Nome do pet informado vazio. Nenhum pet foi colocado na maquina de banho.");
            return;
        }

        var pet = new Pet();
        pet.setName(petName);
        petWashingMachine.setPet(pet);
        petWashingMachine.setClean(false);
        System.out.println("O pet " + pet.getName() + " foi colocado na maquina de banho.");
    }

    private static void removePetFromWashingMachine() {
        petWashingMachine.removePet();
    }

    private static void startPetBath() {
        petWashingMachine.bathPet();
    }

    private static void checkMachineOccupancy() {
        if (petWashingMachine.getPet() != null) {
            System.out.println("A maquina de banho esta ocupada com o pet " + petWashingMachine.getPet().getName() + ".");
        } else {
            System.out.println("A maquina de banho esta vazia.");
        }
    }

    private static void checkWaterLevel() {
        System.out.println("O nivel de agua da maquina de banho esta em " + petWashingMachine.getWaterContainer() + " litros.");
    }
    
    private static void checkShampooLevel() {
        System.out.println("O nivel de shampoo da maquina de banho esta em " + petWashingMachine.getShampooContainer() + " litros.");
    }

    private static void refillWater() {
        petWashingMachine.refillWater();
    }

    public static void refillShampoo() {
        petWashingMachine.refillShampoo();
    }

    private static void sanitizeWashingMachine() {
        if (petWashingMachine.getPet() != null){
            System.out.println("Nao e possivel higienizar a maquina de banho enquanto houver um pet nela.");
            return;
        }
        petWashingMachine.cleanMachine();
    }
}