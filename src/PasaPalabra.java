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

	private static int ESTADO_SIN_CONTESTAR = 0;
	private static int ESTADO_ACERTADA = 1;
	private static int ESTADO_FALLADA = 2;

	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		int estadoPreguntaA = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaE = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaI = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaO = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaU = ESTADO_SIN_CONTESTAR;
		
		int contadorAciertos = 0;
		int contadorFallos = 0;

		System.out.println("Bienvenido a PasaPalabra, cuanto quieres ganar hoy?");

		String respuesta;

		do {

			// Pregunta A
			if (estadoPreguntaA == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_A);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_A)) {
						System.out.println("Acierto");
						estadoPreguntaA = ESTADO_ACERTADA;
						contadorAciertos++;
					} else {
						System.out.println("Fallo");
						estadoPreguntaA = ESTADO_FALLADA;
						contadorFallos++;
					}
				}
			}

			// Pregunta E
			if (estadoPreguntaE == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_E);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_E)) {
						System.out.println("Acierto");
						estadoPreguntaE = ESTADO_ACERTADA;
						contadorAciertos++;
					} else {
						System.out.println("Fallo");
						estadoPreguntaE = ESTADO_FALLADA;
						contadorFallos++;
					}
				}
			}

			// Pregunta I
			if (estadoPreguntaI == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_I);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_I)) {
						System.out.println("Acierto");
						estadoPreguntaI = ESTADO_ACERTADA;
						contadorAciertos++;
					} else {
						System.out.println("Fallo");
						estadoPreguntaI = ESTADO_FALLADA;
						contadorFallos++;
					}
				}
			}

			// Pregunta O
			if (estadoPreguntaO == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_O);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_O)) {
						System.out.println("Acierto");
						estadoPreguntaO = ESTADO_ACERTADA;
						contadorAciertos++;
					} else {
						System.out.println("Fallo");
						estadoPreguntaO = ESTADO_FALLADA;
						contadorFallos++;
					}
				}
			}

			// Pregunta U
			if (estadoPreguntaU == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_U);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_U)) {
						System.out.println("Acierto");
						estadoPreguntaU = ESTADO_ACERTADA;
						contadorAciertos++;
					} else {
						System.out.println("Fallo");
						estadoPreguntaU = ESTADO_FALLADA;
						contadorFallos++;
					}
				}
			}
		} while (estadoPreguntaA == ESTADO_SIN_CONTESTAR
				|| estadoPreguntaE == ESTADO_SIN_CONTESTAR
				|| estadoPreguntaI == ESTADO_SIN_CONTESTAR
				|| estadoPreguntaO == ESTADO_SIN_CONTESTAR
				|| estadoPreguntaU == ESTADO_SIN_CONTESTAR); //
		
		// Mostrar el numero de aciertos y fallos:
		System.out.println("Pasapalabra finalizado, has acertado "+contadorAciertos+" y fallado "+contadorFallos);
	}

}
