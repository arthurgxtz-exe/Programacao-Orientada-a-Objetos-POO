public class Atendente extends Funcionario {
    // Atributos
    private String turno;

    // Construtores
    
    public Atendente(int registro, String turno, String nome, Double salario){
		super(nome, salario, registro);
		this.turno = turno;
	}

    // Getters

    public String getTurno() {
        return turno;
    }

    // Setters

    public void setTurno(String turno) {
        this.turno = turno;
    }

    // Métodos
    @Override
     public Double calculaSalario(){
		Double total;
		Double acrescimo;
		Double imposto;
		
		if(turno.equals("NOITE")){
			acrescimo = getSalario() * 20.0 /100;
			total = getSalario() +  acrescimo;
			imposto = total * 10.0/100;
			return total - imposto;
		}
		else{
			return super.calculaSalario();
		}
		
	}
	
	public String atenderUsuario(String nome){
		
		return  "Usuário " + nome + " atendido no turno " + turno + ".";
	}
}
