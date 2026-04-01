package sistemaSupermercado;

public class ProdutoAlimenticio extends Produto {
	private int diasValidade;
	
	public ProdutoAlimenticio(String nome, int codigoBarras, double precoBase, Fornecedor fornecedor, int diasValidade) {
		super(nome, codigoBarras, precoBase, fornecedor );
		this.diasValidade = diasValidade;
	}
	
	public int getDiasValidade() {
		return this.diasValidade;
	}
	
	public void setDiasValidade(int diasValidade) {
		this.diasValidade = diasValidade;
	}
	
	@Override
	public double calcularPrecoFinal() {
		
		double precoComMargem = this.getPrecoBase() * 1.20;
		
		if (this.diasValidade <= 5){
			return precoComMargem * 0.70; 
		}
		
		return precoComMargem;
	}
}
