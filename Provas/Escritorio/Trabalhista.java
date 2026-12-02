public class Trabalhista extends ProcessoJuridico {
    // Atributos
    private boolean isentoCustas;

    // Construtores
	public Trabalhista(int numero, String cliente, Double valorCausa, boolean isentoCustas){
		super(numero,cliente, valorCausa);
		this.isentoCustas = isentoCustas;
	}
    // Getters

    public boolean getIsentoCustas() {
        return isentoCustas;
    }

    // Setters

    public void setIsentoCustas(boolean isentoCustas) {
        this.isentoCustas = isentoCustas;
    }

    // Métodos
    
    @Override
    public Double calcularCustasIniciais(){
		if(isentoCustas){
			return 0.0;
		}
		else{
			return getValorCausa() * (2.0 / 100);
		}
	}
	
	public String convocarTestemunha(String nomeTestemunha){
		return "Testemunha " + nomeTestemunha + " convocada para o processo trabalhista nº " + getNumero() + ".";
		
	}
}
