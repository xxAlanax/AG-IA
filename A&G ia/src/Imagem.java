import java.time.LocalDateTime;

public class Imagem implements Geravel {
	private String formato;
	private String descricao;
	private LocalDateTime dataCriacao;

	public Imagem(String descricao) {
		this.descricao = descricao;
		this.formato = "PNG";
		this.dataCriacao = LocalDateTime.now();
	}

	@Override
	public String gerar() {
	    if (descricao == null || descricao.trim().isEmpty()) {
	        return "Descrição da imagem inválida.";
	    }

	    return "[Imagem " + formato
	            + " gerada a partir de: \""
	            + descricao + "\"]";
	}

	public String getFormato() {
		return formato;
	}

	public void setFormato(String formato) {
		this.formato = formato;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public LocalDateTime getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(LocalDateTime dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
}
