import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.util.InputMismatchException;

public class Principal {

	static Scanner teclado = new Scanner(System.in);
	static ArrayList<Pessoa> usuarios = new ArrayList<>();
	static Plano gratuito = new Plano("Gratuito", 0.0, 50, 5);


public static void conversar(Pessoa usuario) {

    System.out.print("Digite o nome do chat: ");
    String nome = teclado.nextLine();

    if (nome.trim().isEmpty()) {
        System.out.println("Nome inválido!");
        return;
    }

    Chat chat = null;

    for (Chat c : usuario.getChats()) {
        if (c.getNome().equalsIgnoreCase(nome)) {
            chat = c;
            break;
        }
    }

    if (chat == null) {
        System.out.println("Criando novo chat...");
        usuario.criarChat(nome);

        chat = usuario.getChats().get(
            usuario.getChats().size() - 1
        );

    } else {
        System.out.println("Abrindo chat: " + chat.getNome());
    }


    AgenteIA agente = new AgenteIA("A&G IA", "A&G");


    System.out.println("\n===== HISTÓRICO DA CONVERSA =====");

    for (Mensagem m : chat.getConversa()) {
        System.out.println(
            m.getRemetente() + ": " + m.getConteudo()
        );
    }

    System.out.println("\nDigite 'sair' para encerrar a conversa.");


    while (true) {

        System.out.print("\nVocê: ");
        String texto = teclado.nextLine();

        if (texto.equalsIgnoreCase("sair")) {
            System.out.println("Conversa encerrada!");
            break;
        }

        if (texto.trim().isEmpty()) {
            System.out.println("Digite uma mensagem válida!");
            continue;
        }


        if (!usuario.podeEnviarMensagem()) {
            System.out.println("Limite de mensagens atingido!");
            break;
        }


        Mensagem mensagemUsuario = new Mensagem(
            LocalDateTime.now(),
            texto,
            usuario.getNome()
        );

        chat.adicionarMensagem(mensagemUsuario);
        usuario.registrarMensagem();

        String resposta = agente.gerarResposta(texto);

        Mensagem mensagemIA = new Mensagem(
            LocalDateTime.now(),
            resposta,
            "A&G IA"
        );

        chat.adicionarMensagem(mensagemIA);

        System.out.println("A&G IA: " + resposta);
    }
}

	
	public static void criarConta() {

		System.out.println("\n====== CRIAR CONTA ======");

		System.out.print("Nome: ");
		String nome = teclado.nextLine();

		System.out.print("Email: ");
		String email = teclado.nextLine();

		for (Pessoa p : usuarios) {
			if (p.getEmail().equalsIgnoreCase(email)) {
				System.out.println("Email já cadastrado!");
				return;
			}
		}

		System.out.print("Senha: ");
		String senha = teclado.nextLine();

		Pessoa novaPessoa = new Pessoa(nome, email, senha, gratuito, false);

		usuarios.add(novaPessoa);

		System.out.println("Conta criada");
	}

	public static void fazerLogin() {

		System.out.println("\n====== LOGIN ======");

		System.out.print("Email: ");
		String email = teclado.nextLine();

		System.out.print("Senha: ");
		String senha = teclado.nextLine();

		for (Pessoa p : usuarios) {

			if (p.getEmail().equalsIgnoreCase(email)
					&& p.getSenha().equals(senha)) {

				p.fazerLogin();

				System.out.println("Login realizado!");
				menuPrincipal(p);
				return;
			}
		}

		System.out.println("Email ou senha incorretos");
	}
	
	public static void gerenciarChats(Pessoa usuario) {

	    System.out.println("\n===== GERENCIAR CHATS =====");
	    System.out.println("1 - Criar chat");
	    System.out.println("2 - Listar chats");
	    System.out.println("3 - Excluir chat");

	    System.out.print("Escolha: ");
	    int opcao = teclado.nextInt();
	    teclado.nextLine();

	    switch (opcao) {

	        case 1:
	            System.out.print("Nome do chat: ");
	            String nome = teclado.nextLine();

	            usuario.criarChat(nome);
	            break;

	        case 2:
	            usuario.listarChats();
	            break;

	        case 3:
	            usuario.listarChats();

	            System.out.print("Digite o nome do chat: ");
	            String nomeExcluir = teclado.nextLine();

	            Chat encontrado = null;

	            for (Chat c : usuario.getChats()) {
	                if (c.getNome().equalsIgnoreCase(nomeExcluir)) {
	                    encontrado = c;
	                    break;
	                }
	            }

	            if (encontrado != null) {
	                usuario.excluirChat(encontrado);
	            } else {
	                System.out.println("Chat não encontrado.");
	            }
	            break;

	        default:
	            System.out.println("Opção inválida!");
	    }
	}
	
	public static void gerenciarProjetos(Pessoa usuario) {

	    System.out.println("\n===== GERENCIAR PROJETOS =====");
	    System.out.println("1 - Criar projeto");
	    System.out.println("2 - Listar projetos");
	    System.out.println("3 - Excluir projeto");

	    System.out.print("Escolha: ");
	    int opcao = teclado.nextInt();
	    teclado.nextLine();

	    switch (opcao) {

	        case 1:
	            System.out.print("Nome do projeto: ");
	            String nome = teclado.nextLine();

	            usuario.criarProjeto(nome);
	            break;

	        case 2:
	            usuario.listarProjetos();
	            break;

	        case 3:
	            usuario.listarProjetos();

	            System.out.print("Nome do projeto: ");
	            String nomeExcluir = teclado.nextLine();

	            Projeto encontrado = null;

	            for (Projeto p : usuario.getProjetos()) {
	                if (p.getNome().equalsIgnoreCase(nomeExcluir)) {
	                    encontrado = p;
	                    break;
	                }
	            }

	            if (encontrado != null) {
	                usuario.excluirProjeto(encontrado);
	            } else {
	                System.out.println("Projeto não encontrado.");
	            }
	            break;

	        default:
	            System.out.println("Opção inválida!");
	    }
	}
	
	public static void pesquisarConversas(Pessoa usuario) {

	    System.out.print("Digite uma palavra para pesquisar: ");
	    String palavra = teclado.nextLine();

	    boolean encontrou = false;

	    for (Chat chat : usuario.getChats()) {

	        if (chat.busca(palavra)) {
	            System.out.println("Encontrado no chat: "
	                    + chat.getNome());

	            encontrou = true;
	        }
	    }

	    if (!encontrou) {
	        System.out.println("Nenhuma conversa encontrada.");
	    }
	}
	
	public static void gerarImagem(Pessoa usuario) {

	    if (!usuario.podeGerarImagem()) {
	        System.out.println("Limite de imagens atingido!");
	        return;
	    }

	    System.out.print("Descreva a imagem: ");
	    String descricao = teclado.nextLine();

	    Imagem imagem = new Imagem(descricao);

	    System.out.println(imagem.gerar());

	    usuario.registrarImagem();
	}
	
	public static void consultarPlano(Pessoa usuario) {

	    usuario.getPlano().consultarLimites();

	    System.out.println("Mensagens utilizadas: "
	            + usuario.getMensagensEnviadas());

	    System.out.println("Imagens utilizadas: "
	            + usuario.getImagensGeradas());
	}

	public static void menuPrincipal(Pessoa usuario) {

	    int opcao;

	    do {
	        System.out.println("\n========== A&G IA ==========");
	        System.out.println("Bem-vindo, " + usuario.getNome());

	        System.out.println("\n1 - Conversar com a IA");
	        System.out.println("2 - Gerenciar chats");
	        System.out.println("3 - Gerenciar projetos");
	        System.out.println("4 - Pesquisar conversas");
	        System.out.println("5 - Gerar imagem");
	        System.out.println("6 - Consultar plano");
	        System.out.println("7 - Fazer logout");
	        System.out.println("0 - Sair");

	        System.out.print("\nEscolha uma opção: ");
	        
	        try {
				opcao = teclado.nextInt();
			    teclado.nextLine();

			    switch (opcao) {
					
			    case 1:
	                conversar(usuario);
	                break;

	            case 2:
	                gerenciarChats(usuario);
	                break;

	            case 3:
	                gerenciarProjetos(usuario);
	                break;

	            case 4:
	                pesquisarConversas(usuario);
	                break;

	            case 5:
	                gerarImagem(usuario);
	                break;

	            case 6:
	                consultarPlano(usuario);
	                break;

	            case 7:
	                usuario.fazerLogout();
	                break;

	            case 0:
	                usuario.fazerLogout();
	                System.out.println("Saindo da conta...");
	                break;

	            default:
	                System.out.println("Opção inválida!");
		        }
			} catch (InputMismatchException e) {
			    System.out.println("Erro: digite apenas números!");
			    teclado.nextLine();
			    opcao = -1;
	
			}
			} while (usuario.isLogado());
	}
	public static void main(String[] args) {

		int opcao = -1;

		do {
			System.out.println("\n========== A&G IA ==========");
			System.out.println("1 - Criar conta");
			System.out.println("2 - Fazer login");
			System.out.println("0 - Sair");

			System.out.println("Escolha uma opção:");
			
			try {
				opcao = teclado.nextInt();
			    teclado.nextLine();

			    switch (opcao) {
					
		            case 1:
		            	criarConta();
		            	
		            case 2:
		            	fazerLogin();
		            case 3:
		            	System.out.println("Saindo!");
		            	break;
		            default:
		                System.out.println("Opção inválida!");
		        }
			} catch (InputMismatchException e) {
			    System.out.println("Erro: digite apenas números!");
			    teclado.nextLine();
			    opcao = -1;
	
			}
			} while (opcao != 0);
		
		}
	}
