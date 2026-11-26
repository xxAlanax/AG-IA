import java.time.LocalDateTime;

public class Mensagem {
	private LocalDateTime dataEnvio;
	private String conteudo;
	private String remetente;

	public Mensagem(String conteudo, String remetente) {
	    this.dataEnvio = LocalDateTime.now();
	    this.setConteudo(conteudo);
	    this.setRemetente(remetente);
	}
	
	public Mensagem(LocalDateTime dataEnvio, String conteudo, String remetente) {
		this.setDataEnvio(dataEnvio);
		this.setConteudo(conteudo);
		this.setRemetente(remetente);
	}

	public LocalDateTime getDataEnvio() {
		return dataEnvio;
	}

	public void setDataEnvio(LocalDateTime dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public String getConteudo() {
		return conteudo;
	}

	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}

	public String getRemetente() {
		return remetente;
	}

	public void setRemetente(String remetente) {
		this.remetente = remetente;
	}

	public void enviarMensagem(Chat chat) {
	    if (chat != null && conteudo != null && !conteudo.trim().isEmpty()) {
	        chat.adicionarMensagem(this);
	        System.out.println("Mensagem enviada!");
	    } else {
	        System.out.println("Não foi possível enviar a mensagem.");
	    }
	}
}
