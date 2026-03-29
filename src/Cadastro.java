import java.util.HashSet;

public class Cadastro {

	public static void main(String[] args) throws Exception {
		HashSet<Pessoa> cadastro = new HashSet<>();
		
		cadastro.add(new Pessoa("Alice", 30));
		cadastro.add(new Pessoa("Bob", 25));
		cadastro.add(new Pessoa("Alice", 30));
		cadastro.add(new Pessoa("Carlos", 30));
		cadastro.add(new Pessoa("Bob", 25));
		cadastro.add(new Pessoa("Alice", 28));
		cadastro.add(new Pessoa("Diana", 22));
		
		
		System.out.println("Cadastrados");
		for (Pessoa p : cadastro) {
			System.out.println("- " + p);
		}
		
		System.out.println("Explicação do resultado do passo 4"
				+ "\nPessoas que tentaram ser cadastradas com mesmo nome e mesma idade foram encaradas como duplicadas. "
				+ "\nNo momento em que uma das duas, nome ou idade, ou ambas foram alteradas, eles foram encarados como diferentes.");
	}

}
