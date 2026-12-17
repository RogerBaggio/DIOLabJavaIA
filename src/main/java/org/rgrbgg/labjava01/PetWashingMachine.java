package org.rgrbgg.labjava01;

public class PetWashingMachine {
	private boolean clean = true;
	private int waterContainer = 30;
	private int shampooContainer = 10;
	private Pet pet;

	public boolean isClean() {
		return clean;
	}

	public void setClean(boolean clean) {
		this.clean = clean;
	}

	public int getWaterContainer() {
		return waterContainer;
	}

	public void setWaterContainer(int waterContainer) {
		this.waterContainer = waterContainer;
	}

	public int getShampooContainer() {
		return shampooContainer;
	}

	public void setShampooContainer(int shampooContainer) {
		this.shampooContainer = shampooContainer;
	}

	public Pet getPet() {
		return pet;
	}

	public void setPet(Pet pet) {
		this.pet = pet;
	}

    public void bathPet() {
        if (pet != null && this.waterContainer >= 10 && this.shampooContainer >= 2) {
            pet.setClean(true);
            this.setClean(false);
            this.waterContainer -= 10;
            this.shampooContainer -= 2;
            System.out.println("O pet " + pet.getName() + " foi lavado com sucesso!");
        } else {
            System.out.println("Nao e possivel executar a acao. Verifique se ha um pet na maquina e/ou se ha agua e shampoo suficientes.");
        }
    }

    public void removePet() {
        if (this.getPet() != null) {
            System.out.println("O pet " + this.getPet().getName() + " foi retirado da maquina de banho.");
            this.pet = null;
        } else {
            System.out.println("Nao ha nenhum pet na maquina de banho.");
        }
    }

    public void refillWater() {
        if (this.waterContainer < 30) {
            this.waterContainer += 2;
            System.out.println("O reservartorio de agua da maquina de banho foi reabastecido para " + this.waterContainer + " litros.");
            return;
        }
        System.out.println("O reservatorio de agua da maquina de banho ja esta cheio.");
    }

    public void refillShampoo() {
        if (this.shampooContainer < 10) {
            this.shampooContainer += 2;
            System.out.println("O reservatorio de shampoo da maquina de banho foi reabastecido para " + this.shampooContainer + " litros.");
            return;
        } 
        System.out.println("O reservatorio de shampoo da maquina de banho ja esta cheio.");   
    }

    public void cleanMachine() {
        clean = true;
        this.waterContainer -= 3;
        this.shampooContainer -= 1;
        System.out.println("A maquina de banho foi higienizada com sucesso!");
    }
}
