package atividade1Prova;
import java.util.Date;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

public class Pessoa {
	// Atributos (conforme diagrama)
	private String nome;
	private String cpf;
	private Date dataNascimento;

	// Método público conforme diagrama (assinatura)
	public int calcularIdade() {
		if (dataNascimento == null) {
			return 0;
		}
		LocalDate nascimento = dataNascimento.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate hoje = LocalDate.now();
		return Period.between(nascimento, hoje).getYears();
	}

	// Getter mínimo para uso em subclasses
	public String getNome() {
		return nome;
	}
}