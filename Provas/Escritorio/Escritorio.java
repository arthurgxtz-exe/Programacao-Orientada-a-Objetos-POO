public class Escritorio {
    // Atributos
    private ProcessoJuridico[] processos;

    // Construtores
    public Escritorio(){
		this.processos = new ProcessoJuridico[50];
	}

    // Getters

    public ProcessoJuridico[] getProcessos() {
        return processos;
    }

    // Setters

    public void setProcessos(ProcessoJuridico[] processos) {
        this.processos = processos;
    }

    // Métodos
    
    public boolean cadastrarProcesso(Trabalhista processo){
		for(int i = 0; i < processos.length; i++){
			if(processos[i] == null){
				processos[i] = processo;
				return true;
			}
		}
		return false;
	}
	
	public boolean cadastrarProcesso(Tributario processo){
		for(int i = 0; i < processos.length; i++){
			if(processos[i] == null){
				processos[i] = processo;
				return true;
			}
		}
		return false;
	}
	
	public ProcessoJuridico buscarProcesso(int numero){
		for(int i = 0; i < processos.length; i++){
			if(processos[i] != null){
				if(numero == processos[i].getNumero()){
					return processos[i];
				}
			}
			
		}
		return null;
	}
	
	public Double calcularTotalCustasEscritorio(){
		Double total = 0.0;
		for(int i = 0; i < processos.length; i++){
			if(processos[i] != null){
				
				total += processos[i].calcularCustasIniciais();
				
			}
				
		}
		return total;
	}
	
	public String executarRotinaEspecifica(int numero, String parametro){
		ProcessoJuridico p = buscarProcesso(numero);
		
		if(p instanceof Trabalhista){
			Trabalhista t = (Trabalhista) p;
			return t.convocarTestemunha(parametro);
		}
		else if(p instanceof Tributario){
			Tributario t = (Tributario) p;
			return t.anexarComprovante(parametro);
		}
		else{
			return "Processo não encontrado.";
		}
		
		
	}
    
}
