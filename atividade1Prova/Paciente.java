package atividade1Prova;
public class Paciente extends Pessoa {
	// Atributos (conforme diagrama)
	private int idPaciente;
	private String convenio;
	private String historicoMedico;

	// Método público conforme diagrama (assinatura)
	public void agendarConsulta() {
		if (convenio == null || convenio.trim().isEmpty()) {
			System.out.println("Paciente " + getNome() + " não possui convênio definido. Agendamento como particular.");
		} else {
			System.out.println("Consulta agendada para: " + getNome() + " (Convênio: " + convenio + ")");
		}
	}
}