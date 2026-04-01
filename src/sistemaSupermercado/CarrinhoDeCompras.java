package sistemaSupermercado;

import java.util.ArrayList; 
import java.util.List;  

public class CarrinhoDeCompras {
	private List<Produto> produtos;

	public CarrinhoDeCompras(){
		this.produtos = new ArrayList<>();
	}
	
	public void adicionarItem(Produto produtos) {
		this.produtos.add(produtos);
	}
	
	public void processarCompra() {
		double total = 0;
		
		for(int i = 0; i < this.produtos.size(); i++) { 
			Produto p = this.produtos.get(i);
			double precoFinal = p.calcularPrecoFinal();
			
			System.out.print("- ");
	        p.exibirResumo();
	        System.out.println("Preço Final (com taxas/descontos): R$ " + precoFinal);
	        System.out.println("----------------------------------");
	        total += precoFinal;
		}		
		
		System.out.println("Total do carrinho: " + total);
	}
}
