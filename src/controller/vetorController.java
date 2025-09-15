package controller;

import dev.gsgs.Pilha;

public class vetorController {
	
	
	public vetorController() {
		super();
	}
	
	public int condicoes(int[] arr) {
		Pilha p = new Pilha();
		int i;
		int f = arr.length;
		int r = 0;
		
		for(i=0; i<f; i++) {
			if(arr[i] >= 0) {
				p.push(arr[i]);
				
			} else {
				for(int j=1; j<=2; j++) {
					try {
						r += p.pop();
					} catch (Exception e) {
						System.err.println(e.getMessage());
					}
				}
				
				p.push(arr[i]);
				p.push(r);
				
				r = 0;
			}
			
		}
		
		return p.size();
	}

}
