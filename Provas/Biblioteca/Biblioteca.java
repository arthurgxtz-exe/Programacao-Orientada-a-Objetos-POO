public class Biblioteca {
    // Atributos
    private Funcionario[] funcionarios;

    // Construtores
    public Biblioteca(){
		this.funcionarios = new Funcionario[10];
	}

    // Getters

    public Funcionario[] getFuncionarios() {
        return funcionarios;
    }

    // Setters

    public void setFuncionarios(Funcionario[] funcionarios) {
        this.funcionarios = funcionarios;
    }

    // Métodos
    
    public boolean adicionaFuncionario(Bibliotecario b){
		
		for(int i = 0; i < funcionarios.length; i++){
			if(funcionarios[i] == null){
				funcionarios[i] =  b;
				return true;
			}
							
		}
		return false;	
	}
	
	public boolean adicionaFuncionario(Auxiliar a){
		
		for(int i = 0; i < funcionarios.length; i++){
			if(funcionarios[i] == null){
				funcionarios[i] =  a;
				return true;
			}
		}
		return false;
	}
	
	public boolean adicionaFuncionario(Atendente a){
		
		for(int i = 0; i < funcionarios.length; i++){
			if(funcionarios[i] == null){
				funcionarios[i] =  a;
				return true;
			}
			
		}
		return false;
		
	}
	
	public boolean excluiFuncionario(String alvo){
		
		for(int i = 0; i < funcionarios.length; i++){
			if(funcionarios[i] != null){
				if(alvo.equals(funcionarios[i].getNome())){
					funcionarios[i] = null;
					for(int j = i; j < funcionarios.length - 1; j++){
						funcionarios[j] = funcionarios [j + 1];
						funcionarios[j + 1] = null;
					}
					return true;
				}
			}
			
		}
		return false;
	}
	
	
	public Funcionario buscaFuncionario(String alvo){
		for(int i = 0; i < funcionarios.length; i++){
			if(funcionarios[i] != null){
				if(alvo.equals(funcionarios[i].getNome())){
					return funcionarios[i];
				}
			}
		}
		
		return null;
		
	}
	
	public Double mostraSalario(String alvo){
		Funcionario aux = buscaFuncionario(alvo);
		if(aux != null){
			return aux.calculaSalario();
		}
		else{
			return 0.0;
		}
		
	}
	
	public String executaTarefa(String nome, String texto){
		
		Funcionario aux = buscaFuncionario(nome);
		
		if(aux instanceof Bibliotecario){
			Bibliotecario b = (Bibliotecario) aux;
			return b.processarEmprestimo(texto);
		}
		else if(aux instanceof Auxiliar){
			Auxiliar a = (Auxiliar) aux;
			return a.organizarLivros(texto);			
		}
		else if(aux instanceof Atendente){
			Atendente a = (Atendente) aux;
			return a.atenderUsuario(texto);
		}
		else {
			return "Funcionario não encontrado.";
		}
		
	}
	
	
	
	
    
}
