public class Bibliotecario extends Funcionario{
    // Atributos
    private String cargo;

    // Construtores
    public Bibliotecario(int registro, String cargo, String nome, Double salario){
		super(nome, salario, registro);
		this.cargo = cargo;
	}

    // Getters

    public String getCargo() {
        return cargo;
    }

    // Setters

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    // Métodos
    
    @Override
    public Double calculaSalario(){
		Double total;
		Double acrescimo;
		Double imposto;
		
		if(cargo.equals("JUNIOR")){
			acrescimo = getSalario() * 10.0 / 100;
			total = getSalario() + acrescimo;
			imposto = total * 10.0/100;
			return total - imposto;
		}
		else if(cargo.equals("SENIOR")){
			acrescimo = getSalario() * 30.0 /100;
			total = getSalario() +  acrescimo;
			imposto = total * 10.0/100;
			return total - imposto;
		}
		else{
			return super.calculaSalario();
		}
		
		
	}
	
	public String processarEmprestimo(String titulo){
		return "Empréstimo de " + titulo + " processado por " + cargo +  ".";
	}
    
    
}
