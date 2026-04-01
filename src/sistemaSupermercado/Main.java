package sistemaSupermercado;

public class Main {

	public static void main(String[] args) {
		Fornecedor amazon = new Fornecedor("amazon", "1", "norte-americana");
		Fornecedor vendedorAmbulante = new Fornecedor("feira", "6125", "Brasil");	
		
		ProdutoAlimenticio repolho  = new ProdutoAlimenticio("repolho", 132, 5.87, vendedorAmbulante, 3);
		ProdutoEletronico arduino = new ProdutoEletronico("Arduino", 124124, 50.00, amazon, 10);
		
		CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
		
		carrinho.adicionarItem(repolho);
		carrinho.adicionarItem(arduino);
		
		carrinho.processarCompra();
	}

}
 