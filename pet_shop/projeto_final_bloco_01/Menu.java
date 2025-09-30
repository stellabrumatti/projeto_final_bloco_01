package projeto_final_bloco_01;

import java.util.InputMismatchException;
import java.util.Scanner;

import projeto_final_bloco_01.controller.ProdutoController;
import projeto_final_bloco_01.model.Brinquedos;
import projeto_final_bloco_01.model.Racao;
import projeto_final_bloco_01.model.Produto;
import projeto_final_bloco_01.util.Cores;

public class Menu {
	
	
	// Objeto para ler dados digitados pelo 
	private static final Scanner leia = new Scanner(System.in);
	
	private static final ProdutoController produtoController = new ProdutoController();

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int opcao;
		
		criarProdutosTeste();
		
		Racao m1 = new Racao(1, "Ração Golden Fórmula para Cães Adultos Sabor Peru e Arroz 15kg", 1, 182.00f, "Premier Pet");
		m1.visualizar();
		
		Brinquedos c1 = new Brinquedos(1, "Capivara de Pelúcia", 2, 80.00f, "Cães");
		c1.visualizar();


		// Laço de repetição que mantém o menu rodando até a opção sair ser acionada
		while (true) {

			System.out.println(Cores.TEXT_YELLOW + Cores.ANSI_BLACK_BACKGROUND
					+ "🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾");
			System.out.println("                                                     ");
			System.out.println("            🐶    PETSHOP DO CHIQUINHO 🐶               ");
			System.out.println("                                                     ");
			System.out.println("🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾");
			System.out.println("                                                     ");
			System.out.println("            1 - Criar Produto                        ");
			System.out.println("            2 - Listar todos os Produtos             ");
			System.out.println("            3 - Buscar Produto por ID                ");
			System.out.println("            4 - Atualizar Dados do Produto           ");
			System.out.println("            5 - Apagar Produto                       ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾🐾");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     " + Cores.TEXT_RESET);

			// Tenta capturar a opção digitada
			// Caso o usuário digite algo inválido, mostra mensagem de erro
			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 8");
				leia.nextLine();
			}

			// Se a opção for 0, o sistema será finalizado (System.exit(0))
			if (opcao == 0) {
				System.out.println(Cores.TEXT_WHITE_BOLD + "\n🐶 PETSHOP DO CHIQUINHO 🐶 - Tudo de melhor para os seus bichinhos!");
				sobre();
				leia.close();
				System.exit(0);
			}

			// Verifica qual opção do menu o usuário escolheu e executa a ação
			// correspondente
			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_WHITE + "Criar Produto\n\n");
				 cadastrarProduto();

				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_WHITE + "Listar todos os Produtos\n\n");
				listarProdutos();
				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_WHITE + "Consultar dados do Produto - por ID\n\n");
				 procurarProdutoPorId(); 
				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_WHITE + "Atualizar dados do Produto\n\n");
				atualizarProduto();  
				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_WHITE + "Apagar o Produto\n\n");
				deletarProduto();
				keyPress();
				break;
			default:
				System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				keyPress();
				break;
			}
		}

	}

		// Exibe informações sobre o projeto e a pessoa desenvolvedora
		public static void sobre() {
			System.out.println("\n*********************************************************");
			System.out.println("Projeto Desenvolvido por: ");
			System.out.println("Stella Brumatti - generation@generation.org");
			System.out.println("https://github.com/stellabrumatti/");
			System.out.println("*********************************************************");
	}

	// Método responsável por aguardar o usuário pressionar a tecla Enter para
	// continuar
		
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
		leia.nextLine();
	}
		private static void criarProdutosTeste() {
			produtoController
					.cadastrar(new Racao(produtoController.gerarId(), "Ração Golden Fórmula para Cães Adultos Sabor Peru e Arroz 15kg", 1, 182.00f, "Premier Pet"));
	produtoController
			.cadastrar(new Brinquedos(produtoController.gerarId(),  "Capivara de Pelúcia", 2, 80.00f, "Cães"));
}

		// Método responsável por listar todas as produtos
		private static void listarProdutos() {
			produtoController.listarTodas();
}

		// Método responsável por criar uma nova produto com os dados digitados pelo
		// usuário
		private static void cadastrarProduto() {

			System.out.print("Digite o nome do Produto: ");
			String nome = leia.nextLine();

			System.out.print("Digite o Categoria da produto (1 - Ração | 2 - Brinquedo): ");
			int categoria = leia.nextInt();
			leia.nextLine(); // limpa o \n pendente

			System.out.print("Digite o Preco inicial: ");
			float preco = leia.nextFloat();
			leia.nextLine(); // limpa o \n pendente
			
			switch (categoria) {
			case 1 -> {
				System.out.print("Digite a  marca: ");
				String marca = leia.nextLine();
				leia.nextLine();

		// Automatiza o id da produto através do método gerarId()
		produtoController.cadastrar(new Racao(produtoController.gerarId(), nome, categoria, preco, marca));
		
		// Confirmação extra visível
        System.out.println("✅ Cadastro de Ração concluído!");
			}
			case 2 -> {
		System.out.print("Esse brinquedo é para qual animal?: ");
		String tipoAnimal = leia.nextLine();
		
		produtoController.cadastrar(new Brinquedos(produtoController.gerarId(), nome, categoria, preco, tipoAnimal));
		// Confirmação extra visível
        System.out.println("✅ Cadastro de Brinquedo concluído!");
	 }
	 default -> System.out.println(Cores.TEXT_RED + "Categoria de produto inválido!" + Cores.TEXT_RESET);
	  }
}

		// Método responsável por procurar uma produto já cadastrada pelo número
		private static void procurarProdutoPorId() {

			System.out.print("Digite o id da produto: ");
			int id = leia.nextInt();
			leia.nextLine();

			produtoController.procurarPorId(id);
}

		// Método responsável por excluir uma produto existente pelo id
		private static void deletarProduto() {

			System.out.print("Digite o id da produto: ");
			int id = leia.nextInt();
			leia.nextLine();

			// Busca a produto pelo número
			Produto produto = produtoController.buscarNaCollection(id);

	// Verifica se a produto existe
	if (produto != null) {

		// Confirmação da exclusão
		System.out.print("\nTem certeza que deseja excluir esta produto? (S/N): ");
		String confirmacao = leia.nextLine();

		if (confirmacao.equalsIgnoreCase("S")) {
			produtoController.deletar(id);
		} else {
			System.out.println("\nOperação cancelada!");
		}

	} else {
		System.out.printf("\nA produto número %d não foi encontrada!", id);
	}
}

		// Método responsável por atualizar os dados de uma produto existentepelo id

		private static void atualizarProduto() {

			System.out.print("Digite o número da produto: ");
			int id = leia.nextInt();
			leia.nextLine();

			// Busca a produto pelo número
			Produto produto = produtoController.buscarNaCollection(id);

			// Se a produto existir
			if (produto != null) {

		// Obtém os dados atuais
		String nome = produto.getNome();
		int categoria = produto.getCategoria();
		float preco = produto.getPreco();

		// Atualiza o nome do nome (ou mantém valor atual se apertar Enter)
		System.out.printf(
				"Nome atual: %s\nDigite o novo nome do Nome (Pressione ENTER para manter o valor atual): ", nome);
		String entrada = leia.nextLine();
		nome = entrada.isEmpty() ? nome : entrada;

		// Atualiza preco (ou mantém valor atual se apertar Enter)
		System.out.printf("Preco atual: %.2f\nDigite o novo Preco (Pressione ENTER para manter o valor atual): ",
				preco);
		entrada = leia.nextLine();

		/**
		 * Se o usuário não digitou nada (entrada vazia), mantém o valor atual de
		 * 'agencia'. Caso contrário, converte o valor digitado (String) para número
		 * Real (float), substitui a , pelo . (método replace) e atribui à variável
		 * 'preco'.
		 */
		preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",", "."));

		// Se a produto for do categoria Produto Corrente
		switch (categoria) {
		case 1 -> {

			/**
			 * Como o objeto 'produto' é do categoria genérico Produto, precisamos
			 * convertê-la (casting) para Racao. Isso é necessário porque apenas a
			 * classe Racao possui o atributo 'marca'. Após o casting,conseguimos
			 * acessar o método getmarca() para obter o marca da produto.
			 */
			String marca = ((Racao) produto).getMarca();

			// Atualiza o marca da produto (ou mantém valor atual se apertar Enter)
			System.out.printf(
					"marca atual é: %.2f\nDigite o novo marca ( ENTER para manter o): ", marca);
			entrada = leia.nextLine();
			marca = entrada.isEmpty() ? marca : entrada;

			/**
			 * Na atualização não utilizamos o método gerarId() no atributo 'id'. Isso
			 * porque o número da produto já existe e identifica unicamente essa produto.
			 * 
			 * Se chamarmos 'gerarId()', um novo número seria criado e substituiria o
			 * antigo, o que impediria a atualização dos dados.
			 */
			produtoController.atualizar(new Racao(id, nome, categoria, preco, marca));

		}
		// Se a produto for do categoria Produto Poupança
		case 2 -> {

			/**
			 * Como o objeto 'produto' é do categoria genérico Produto, precisamos
			 * convertê-la (casting) para Brinquedos. Isso é necessário porque apenas a
			 * classe Brinquedos possui o atributo 'tipoAnimal'. Após o casting, conseguimos
			 * acessar o método gettipoAnimal() para obter o dia do aniversário da produto.
			 */
			String tipoAnimal = ((Brinquedos) produto).gettipoAnimal();

			// Atualiza o dia do aniversário (ou mantém valor atual se apertar Enter)
			System.out.printf(
"Tipo de animal atual: %d\nDigite o novo dia do Aniversário (Pressione ENTER para manter o valor atual): ", tipoAnimal);
			entrada = leia.nextLine();
			tipoAnimal = entrada.isEmpty() ? tipoAnimal : entrada;
			produtoController.atualizar(new Brinquedos(id, nome, categoria, preco, tipoAnimal));
		}
		// Se o categoria da produto for inválido
		
		default -> System.out.println(Cores.TEXT_RED + "Categoria de produto inválido!" + Cores.TEXT_RESET);
		}

	} else {
		// Caso a produto não exista
		System.out.printf("\nA produto número %d não foi encontrada!", id);
		
		
			}
		}
	}

