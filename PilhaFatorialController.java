package controller;
import biblioteca.pilhainteiros.Pilha;

public class PilhaFatorialController {
	
	public long fatorial(int n) throws Exception {
		Pilha p = new Pilha();
		
		for (int i = n; i > 1; i--) {
			p.push(i);
		}
		
		long resultado = 1;
		
		while (!p.isEmpty()) {
			resultado = resultado * p.pop();
		}
		
		return resultado;
	}
}