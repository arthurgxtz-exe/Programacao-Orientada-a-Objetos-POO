public class ProcessoJuridico {
    // Atributos
    private int numero;
    private String cliente;
    private Double valorCausa;
    

    // Construtores
    public ProcessoJuridico(int numero, String cliente, Double valorCausa){
		this.numero = numero;
		this.cliente = cliente;
		this.valorCausa = valorCausa;
	}

    // Getters

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public Double getValorCausa() {
        return valorCausa;
    }

    // Setters

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setValorCausa(Double valorCausa) {
        this.valorCausa = valorCausa;
    }

    // Métodos
    
    public Double calcularCustasIniciais(){
		return valorCausa * (5.0 /100);
	}
    
}
