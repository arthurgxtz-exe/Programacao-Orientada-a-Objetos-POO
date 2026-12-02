import java.util.Scanner;

public class Principal {
	public static void detalhar(Funcionario[] equipe){
		for(int i = 0; i < equipe.length; i++){
			if(equipe[i] != null){
				System.out.println(equipe[i].getNome());
				if(equipe[i] instanceof Gerente){
					Gerente g1 = (Gerente) equipe[i];
					g1.autorizarPagamento();
				}
			}
		}
	}
	public static void buscarGerente(Funcionario[] equipe, String alvo){
		for(int i = 0; i < equipe.length; i++){
			if(equipe[i] != null){
				if(alvo.equals(equipe[i].getNome())){
					if(equipe[i] instanceof Gerente){
						Gerente g1 = (Gerente) equipe[i];
						g1.autorizarPagamento();
						return;
						
					}
					else{
						System.out.println("O funcionario não é Gerente!");
						return;
					}
				}
			}
		}
		System.out.println("Funcionario não encontrado!");
	}
    public static void main(String[] args) {
        Funcionario [] equipe = new Funcionario[10];
        equipe[0] = new Funcionario("Ana");
		equipe[1] = new Gerente("Carlos");
		equipe[2] = new Gerente("Marcos");
		
		//detalhar(equipe);
		
		buscarGerente(equipe, "Marcos");
    }
}
