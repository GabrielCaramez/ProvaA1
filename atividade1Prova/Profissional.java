package atividade1Prova;
public class Profissional extends Pessoa {
	// Atributos (conforme diagrama)
	private int idProfissional;
	private String especialidade;
	private String registroConselho;

	// Método público conforme diagrama (assinatura)
	public void realizarAtendimento() {
		System.out.println("Atendimento realizado por " + getNome()
			+ (especialidade != null && !especialidade.isEmpty() ? " (Especialidade: " + especialidade + ")" : ""));
	}
}