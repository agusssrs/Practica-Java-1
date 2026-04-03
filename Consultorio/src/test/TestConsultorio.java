package test;

import consultorio.Paciente;
import consultorio.Medico;

public class TestConsultorio {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Medico medico = new Medico("Agustin", "Mancini", "Cardiologia");
		
		Paciente paciente1 = new Paciente("Jose", "Perez", 1.80f, 85);
		Paciente paciente2 = new Paciente("Jorge", "Fernandez", 1.60f, 90);

		System.out.println("Pacientes:");
		System.out.println(paciente1.traerNombreCompleto());
		System.out.println(paciente2.traerNombreCompleto());
		
		System.out.println("\nVisita 1");
		
		System.out.println("Paciente: " + paciente1.traerNombreCompleto());
		System.out.println("IMC: " + medico.calcularIMC(paciente1));
		
		System.out.println("\nVisita 1");
		
		System.out.println("Paciente: " + paciente2.traerNombreCompleto());
		System.out.println("IMC: " + medico.calcularIMC(paciente2));
		
		paciente1.setPeso(82);
		paciente2.setPeso(87);
		
		System.out.println("\nVisita 2");
		
		System.out.println("Paciente: " + paciente1.traerNombreCompleto());
		System.out.println("IMC: " + medico.calcularIMC(paciente1));
		
		System.out.println("\nVisita 2");
		
		System.out.println("Paciente: " + paciente2.traerNombreCompleto());
		System.out.println("IMC: " + medico.calcularIMC(paciente2));
		
	}
}
