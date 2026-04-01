package sistemaSupermercado;

public abstract class Produto {
	private String nome;
	private int codigoBarras;
	private double precoBase;
	private Fornecedor fornecedor;
	
	public Produto(String nomeProduto, int codigoBarras, double precoBase, Fornecedor fornecedor) {
		this.nome = nomeProduto;
		this.codigoBarras = codigoBarras;
		this.precoBase = precoBase;
		this.fornecedor = fornecedor;
	}
	
	public String getNomeProduto() {
		return nome;
	}
	
	public void setNomeProduto(String nomeProduto) {
		this.nome = nomeProduto;
	}
	
	public int getCodigoDeBarras() {
		return codigoBarras;
	}
	
	public void setCodigoDeBarras(int codigoDeBarras) {
		this.codigoBarras = codigoDeBarras;
	}
	
	public double getPrecoBase() {
		return precoBase;
	}
	
	public void setPrecoBase(double precoBase) {
		this.precoBase = precoBase;
	}
	
	public Fornecedor getFornecedor() {
		return fornecedor;
	}
	
	public void setFornecedor(Fornecedor fornecedor) {
		this.fornecedor = fornecedor;
	}
	
	public abstract double calcularPrecoFinal();
	
	public void exibirResumo() {
		System.out.println("Nome do produto: " + this.nome);
		System.out.println("Preço base do produto: "+ this.precoBase);
	}
}
