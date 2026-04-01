package sistemaSupermercado;

public class Fornecedor {
	private String nomeEmpresa;
	private String nif;
	private String paisOrigem;
	
	public Fornecedor(String nomeEmpresa, String nif, String paisOrigem) {
		this.nomeEmpresa = nomeEmpresa;
		this.nif = nif;
		this.paisOrigem = paisOrigem;
	}
	
	public String getNomeEmpresa() {
		return nomeEmpresa;
	}
	public void setNomeEmpresa(String nomeEmpresa) {
		this.nomeEmpresa = nomeEmpresa;
	}
	
	public String getNif() {
		return nif;
	}
	
	public void setNif(String nif) {
		this.nif = nif;
	}
	
	public String getPaisOrigem() {
		return paisOrigem;
	}
	public void setPaisOrigem(String paisOrigem) {
		this.paisOrigem = paisOrigem;
	}
	
	public void exibirDetalhesFornecedor(){
		System.out.println("Exibindo detalhes do fornecedor abaixo!");
		System.out.println("Nome da empresa: " + this.nomeEmpresa);
		System.out.println("Número de identificação fiscal: " + this.nif);
		System.out.println("País de origem do fornecedor: " + this.paisOrigem);
	}
}
