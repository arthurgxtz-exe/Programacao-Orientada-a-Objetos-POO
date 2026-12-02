public class Tributario extends ProcessoJuridico {
    // Atributos
	private String tipoImposto;
    // Construtores
    
    public Tributario(int numero, String cliente, Double valorCausa, String tipoImposto){
		super(numero, cliente, valorCausa);
		this.tipoImposto = tipoImposto;
	}
    

    // Getters

    public String getTipoImposto() {
        return tipoImposto;
    }

    // Setters

    public void setTipoImposto(String tipoImposto) {
        this.tipoImposto = tipoImposto;
    }

    // Métodos
    @Override
	public Double calcularCustasIniciais(){
	   Double taxa = 1500.0;
	   return (getValorCausa() * (5.0/100)) + taxa;
   }
   
   public String anexarComprovante(String codigoGuia){
	   return "Guia de recolhimento" + codigoGuia + " anexada ao processo do imposto " + tipoImposto + ".";
   }
}
