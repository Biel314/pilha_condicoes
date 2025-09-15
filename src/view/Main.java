package view;

import controller.vetorController;

public class Main {

	public static void main(String[] args) {
		vetorController vetor = new vetorController();
		
		int[] v = {0, 5, 7, -4, 3, 5, -2, -1, 10, 4, 3, -6, 2, -9, 1, -5};
		
		int res = vetor.condicoes(v);
		System.out.println("O tamanho final da pilha é: " + res);
	}

}
