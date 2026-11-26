
import java.util.ArrayList;

public class Pessoa extends Usuario {
	private String email;
	private String senha;
	private Plano plano;
	private boolean logado;
	private int mensagensEnviadas;
	private int imagensGeradas;
	private ArrayList<Chat> chats = new ArrayList<>();
	private ArrayList<Projeto> projetos = new ArrayList<>();

	public Pessoa() {
		super();
	}

	public Pessoa(String nome, String email, String senha, Plano plano, boolean login) {
		super(nome);
		this.email = email;
		this.senha = senha;
		this.setPlano(plano);
		this.setLogado(login);
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void fazerLogin() {
		this.setLogado(true);
	}

	public boolean podeEnviarMensagem() {
		return mensagensEnviadas < plano.getLimiteMensagem();
	}

	public boolean podeGerarImagem() {
		return imagensGeradas < plano.getLimiteImagem();
	}

	public void registrarMensagem() {
		mensagensEnviadas++;
	}

	public void registrarImagem() {
		imagensGeradas++;
	}

	public int getMensagensEnviadas() {
		return mensagensEnviadas;
	}

	public int getImagensGeradas() {
		return imagensGeradas;
	}

	public ArrayList<Chat> getChats() {
		return chats;
	}

	public ArrayList<Projeto> getProjetos() {
		return projetos;
	}

	public boolean isLogado() {
		return logado;
	}

	public void setLogado(boolean logado) {
		this.logado = logado;
	}

	public Plano getPlano() {
		return plano;
	}

	public void setPlano(Plano plano) {
		this.plano = plano;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
	
	public void fazerLogout() {
	    this.logado = false;
	    System.out.println("Logout realizado!");
	}
	
	public void criarChat(String nome) {
	    Chat novoChat = new Chat(nome);
	    chats.add(novoChat);

	    System.out.println("Chat criado com sucesso!");
	}
	
	public void excluirChat(Chat chat) {
	    if (chats.remove(chat)) {
	        System.out.println("Chat excluído!");
	    } else {
	        System.out.println("Chat não encontrado.");
	    }
	}
	
	public void criarProjeto(String nome) {
	    Projeto novoProjeto = new Projeto(nome);
	    projetos.add(novoProjeto);

	    System.out.println("Projeto criado!");
	}
	
	public void excluirProjeto(Projeto projeto) {
	    if (projetos.remove(projeto)) {
	        System.out.println("Projeto excluído!");
	    } else {
	        System.out.println("Projeto não encontrado.");
	    }
	}
	
	public void listarChats() {
	    if (chats.isEmpty()) {
	        System.out.println("Nenhum chat cadastrado.");
	        return;
	    }

	    for (int i = 0; i < chats.size(); i++) {
	        System.out.println((i + 1) + " - "
	                + chats.get(i).getNome());
	    }
	}
	
	public void listarProjetos() {
	    if (projetos.isEmpty()) {
	        System.out.println("Nenhum projeto cadastrado.");
	        return;
	    }

	    for (int i = 0; i < projetos.size(); i++) {
	        System.out.println((i + 1) + " - "
	                + projetos.get(i).getNome());
	    }
	}
}


