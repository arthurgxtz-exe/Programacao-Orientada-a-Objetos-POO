public class Funcionario {
    // Atributos
    private String nome;
    private Double salario;
    private int registro;

    // Construtores
	public Funcionario(String nome, Double salario, int registro){
		this.nome = nome;
		this.salario = salario;
		this.registro = registro;
	}
	
    // Getters

    public String getNome() {
        return nome;
    }

    public Double getSalario() {
        return salario;
    }

    public int getRegistro() {
        return registro;
    }

    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void setRegistro(int registro) {
        this.registro = registro;
    }

    // Métodos
    
    public Double calculaSalario(){
		
		Double imposto = salario * 10.0/100;
		
		return salario - imposto;
		
	}
    
}
