import java.time.LocalDateTime;
import java.util.ArrayList;

public class Projeto extends Item {
	private ArrayList<Chat> chats;

	public Projeto(String nome) {
		super(nome);
		this.chats = new ArrayList<>();
	}

	@Override
	void criar() {
		this.dataCriacao = LocalDateTime.now();
	}

	@Override
	void excluir() {
		chats.clear();
	}

	@Override
	void renomear(String novoNome) {
		this.nome = novoNome;
	}

	public ArrayList<Chat> getChats() {
		return chats;
	}

	public void setChats(ArrayList<Chat> chats) {
		this.chats = chats;
	}

	public void adicionarChat(Chat chat) {
	    if (chat != null && !chats.contains(chat)) {
	        chats.add(chat);
	        System.out.println("Chat adicionado!");
	    }
	}

	public void removerChat(Chat chat) {
		chats.remove(chat);
	}

	public ArrayList<Chat> listarChats() {
		return chats;
	}
	
	public void pesquisarChat(String nome) {
	    boolean encontrado = false;

	    for (Chat chat : chats) {
	        if (chat.getNome().equalsIgnoreCase(nome)) {
	            System.out.println("Chat encontrado: "
	                    + chat.getNome());
	            encontrado = true;
	        }
	    }

	    if (!encontrado) {
	        System.out.println("Chat não encontrado.");
	    }
	}
}
