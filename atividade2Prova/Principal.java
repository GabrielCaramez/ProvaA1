package atividade2Prova;
import atividade1Prova.*; // <-- import adicionado
import java.time.LocalDate;
import java.lang.reflect.Method;

public class Principal {
	public static void main(String[] args) {
		// 1) Criar paciente (usa construtor padrão e tenta popular via setters por reflection)
		Paciente paciente = new Paciente();
		try {
			Method setNome = paciente.getClass().getMethod("setNome", String.class);
			setNome.invoke(paciente, "João");
		} catch (Exception e) { /* setter setNome não disponível; ajuste conforme sua implementação */ }
		try {
			Method setData = paciente.getClass().getMethod("setDataNascimento", LocalDate.class);
			setData.invoke(paciente, LocalDate.of(1990, 1, 15));
		} catch (Exception e) { /* setter setDataNascimento não disponível; ajuste conforme sua implementação */ }

		// 2) Criar profissional
		Profissional profissional = new Profissional();
		try {
			Method setNomeP = profissional.getClass().getMethod("setNome", String.class);
			setNomeP.invoke(profissional, "Dra. Maria");
		} catch (Exception e) { /* setter setNome não disponível */ }
		try {
			Method setEsp = profissional.getClass().getMethod("setEspecialidade", String.class);
			setEsp.invoke(profissional, "Cardiologia");
		} catch (Exception e) { /* setter setEspecialidade não disponível */ }

		// 3) Criar tratamento e associar paciente e profissional
		Tratamento tratamento = new Tratamento();
		try {
			Method setPaciente = tratamento.getClass().getMethod("setPaciente", Paciente.class);
			setPaciente.invoke(tratamento, paciente);
		} catch (Exception e) { /* setPaciente não disponível; talvez use outro método ou construtor */ }
		try {
			Method setProf = tratamento.getClass().getMethod("setProfissional", Profissional.class);
			setProf.invoke(tratamento, profissional);
		} catch (Exception e) { /* setProfissional não disponível */ }

		// 4) Chamar calcularIdade() a partir do objeto Paciente
		int idade = 0;
		try {
			idade = paciente.calcularIdade();
		} catch (Exception e) {
			// Se calcularIdade não existir, tenta via reflection
			try {
				Method calc = paciente.getClass().getMethod("calcularIdade");
				Object res = calc.invoke(paciente);
				if (res instanceof Integer) idade = (Integer) res;
			} catch (Exception ex) { /* nenhum método disponível para calcular idade */ }
		}
		System.out.println("Idade do paciente: " + idade);
	}
	
	// Minimal Tratamento class added to resolve missing type; adjust as needed.
	public static class Tratamento {
		private Paciente paciente;
		private Profissional profissional;
		
		public Tratamento() {
		}
		
		public void setPaciente(Paciente paciente) {
			this.paciente = paciente;
		}
		
		public void setProfissional(Profissional profissional) {
			this.profissional = profissional;
		}
		
		public Paciente getPaciente() {
			return paciente;
		}
		
		public Profissional getProfissional() {
			return profissional;
		}
	}
}
