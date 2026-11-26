import java.time.LocalDateTime;
import java.util.ArrayList;

public class Chat extends Item {
	private int qtdmensagens;
	private ArrayList<Mensagem> conversa;

	public Chat(String nome) {
		super(nome);
		this.conversa = new ArrayList<>();
		this.qtdmensagens = 0;
	}

	@Override
	void criar() {
		this.dataCriacao = LocalDateTime.now();
	}

	@Override
	void excluir() {
		conversa.clear();
		qtdmensagens = 0;
	}

	@Override
	void renomear(String novoNome) {
		this.nome = novoNome;
	}

	public boolean busca(String palavra) {
		for (Mensagem m : conversa) {
			if (m.getConteudo().toLowerCase().contains(palavra.toLowerCase())) {
				return true;
			}
		}
		return false;
	}

	public void adicionarMensagem(Mensagem novaMensagem) {
		conversa.add(novaMensagem);
		qtdmensagens = conversa.size();
	}

	public int getQtdmensagens() {
		return qtdmensagens;
	}

	public void setQtdmensagens(int qtdmensagens) {
		this.qtdmensagens = qtdmensagens;
	}

	public ArrayList<Mensagem> getConversa() {
		return conversa;
	}

	public void setConversa(ArrayList<Mensagem> conversa) {
	    this.conversa = conversa;
	    atualizarQuantidade();
	}
	
	public void atualizarQuantidade() {
	    qtdmensagens = conversa.size();
	}
	
	public void listarMensagens() {
	    if (conversa.isEmpty()) {
	        System.out.println("Nenhuma mensagem encontrada.");
	        return;
	    }

	    for (Mensagem m : conversa) {
	        System.out.println(m.getRemetente() + ": "
	                + m.getConteudo());
	    }  
	}
	
	public void removerMensagem(Mensagem mensagem) {
	    if (conversa.remove(mensagem)) {
	        qtdmensagens = conversa.size();
	        System.out.println("Mensagem removida!");
	    } else {
	        System.out.println("Mensagem não encontrada.");
	    }
	}
}

