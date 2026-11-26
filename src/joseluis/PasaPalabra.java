package joseluis;

import java.util.Scanner;

public class PasaPalabra {

	// Crear las preguntas y las respuestas para las VOCALES A E I O U
	// CONSTANTES, DE TIPO STRING
	private static String PREGUNTA_A = "Fruto del olivo del que se obtiene aceite";
	private static String RESPUESTA_A = "Aceituna";

	private static String PREGUNTA_E = "Animal grande con trompa";
	private static String RESPUESTA_E = "Elefante";

	private static String PREGUNTA_I = "País cuya capital es Roma";
	private static String RESPUESTA_I = "Italia";

	private static String PREGUNTA_O = "Momento adecuado para conseguir o hacer algo";
	private static String RESPUESTA_O = "Oportunidad";

	private static String PREGUNTA_U = "Fruta que se usa para hacer vino";
	private static String RESPUESTA_U = "Uva";

	private static String PASAPALABRA = "pasapalabra";

	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("Bienvenido a PasaPalabra, cuanto quieres ganar hoy?");

		// Pregunta O
		System.out.println(PREGUNTA_O);
		String respuesta = teclado.nextLine();
		if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
			System.out.println("Siguiente pregunta");
		} else { // AQUI JOSE LUIS, TE FALTA EL ELSE DEL PASAPALABRA

			if (respuesta.equalsIgnoreCase(RESPUESTA_O)) {
				System.out.println("Acierto");
			} else {
				System.out.println("Fallo");
			}
		}

		// Pregunta U
		System.out.println(PREGUNTA_U);
		respuesta = teclado.nextLine();
		if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
			System.out.println("Siguiente pregunta");
		}

	}

}
