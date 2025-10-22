package atividade1Prova;
import java.util.Date;

public class Tratamento {
	// Atributos (conforme diagrama)
	private int idTratamento;
	private Date dataInicio;
	private String status;

	// Método público conforme diagrama (assinatura)
	public void finalizarTratamento() {
		this.status = "Finalizado";
		System.out.println("Tratamento " + idTratamento + " finalizado. Status atual: " + status);
	}
}