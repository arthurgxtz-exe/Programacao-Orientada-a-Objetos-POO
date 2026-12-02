public class Auxiliar extends Funcionario {
    // Atributos
    private String setor;
	
    // Construtores
    public Auxiliar(int registro, String setor, String nome, Double salario){
		super(nome, salario, registro);
		this.setor = setor;
	}

    // Getters

    public String getSetor() {
        return setor;
    }

    // Setters

    public void setSetor(String setor) {
        this.setor = setor;
    }

    // Métodos
    
    @Override
    public Double calculaSalario(){
		Double total;
		Double acrescimo;
		Double imposto;
		
		if(setor.equals("ACERVO")){
			acrescimo = getSalario() * 15.0 / 100;
			total = getSalario() + acrescimo;
			imposto = total * 10.0/100;
			return total - imposto;
		}
		else if(setor.equals("LIMPEZA")){
			acrescimo = getSalario() * 5.0 /100;
			total = getSalario() +  acrescimo;
			imposto = total * 10.0/100;
			return total - imposto;
		}
		else{
			return super.calculaSalario();
		}
		
	}
	
	public String organizarLivros(String genero){
		return "Livros de " + genero + " organizados no " + setor + ".";
	}
}
