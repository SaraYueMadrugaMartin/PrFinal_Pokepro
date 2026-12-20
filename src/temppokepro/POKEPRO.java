package temppokepro;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class POKEPRO
{
	// CONSTANTES DE LOS MAPAS
	final static char JUGADOR = 'P';
	final static char MURO = '#';
	final static char CESPED = 'v';
	final static char VACIO = ' ';
	final static double PROBABILIDAD_POKEMON = 0.25;

	/**
	 * Método que se encarga de la partida. Va cargando los tres mapas en orden
	 * (Pueblo Informática, Bosque Grande y Gimnasio Lamarr) y cuando se termina
	 * el último se vuelve al menú.
	 * @param prokedex Array con los pokemons de la PROkedex.
	 * @param emoji Emoji del pokemon que ha elegido el jugador.
	 * @param teclado Scanner para leer las teclas.
	 */
	public static void jugarPartida(Pokepro[] prokedex, String emoji, Scanner teclado)
	{
		String[] ficheros = {"PUEBLO_INFORMATICA.txt", "BOSQUE_GRANDE.txt", "GIMNASIO_LAMARR.txt"};
		String[] nombres = {"Pueblo Informática", "Bosque Grande", "Gimnasio Lamarr"};
		int numMapa = 0;
		boolean hayError = false;

		while (numMapa < 3 && !hayError)
		{
			char[][] mapa = cargarMapa(ficheros[numMapa]);

			if (mapa == null)
			{
				System.out.println("Error: no se ha podido cargar el mapa " + ficheros[numMapa]);
				hayError = true;
			}
			else
			{
				if (numMapa == 0)
					System.out.println("Empiezas tu partida en " + nombres[numMapa]);
				else
					System.out.println("Avanzaste a " + nombres[numMapa]);

				moverPorElMapa(mapa, emoji, prokedex, teclado);
				numMapa++;
			}
		}

		if (!hayError)
			System.out.println("¡Enhorabuena! Has superado el Gimnasio Lamarr. Vuelves al menú principal.");
	}

	/**
	 * Método que lee un mapa del fichero y lo guarda en una matriz de char.
	 * Primero se lee el fichero para saber cuántas filas tiene y cuál es la fila
	 * más larga, y después se vuelve a leer para ir guardando los caracteres.
	 * Si una fila es más corta se rellena con espacios.
	 * @param fichero Nombre del fichero que está en la carpeta maps.
	 * @return La matriz con el mapa o null si no se ha podido leer.
	 */
	public static char[][] cargarMapa(String fichero)
	{
		char[][] mapa = null;

		try
		{
			// Primera vez: contamos filas y miramos la más larga
			Scanner lector = new Scanner(new File("maps/" + fichero), "UTF-8");
			int filas = 0;
			int columnas = 0;

			while (lector.hasNextLine())
			{
				String linea = lector.nextLine();
				if (linea.length() > 0)
				{
					filas++;
					if (linea.length() > columnas)
						columnas = linea.length();
				}
			}
			lector.close();

			// Si el fichero está vacío o es muy pequeño no se puede jugar
			if (filas >= 2 && columnas >= 2)
			{
				// Segunda vez: guardamos los caracteres en la matriz
				mapa = new char[filas][columnas];
				lector = new Scanner(new File("maps/" + fichero), "UTF-8");
				int i = 0;

				while (i < filas)
				{
					String linea = lector.nextLine();
					if (linea.length() > 0)
					{
						for (int j = 0; j < columnas; j++)
						{
							if (j < linea.length())
								mapa[i][j] = linea.charAt(j);
							else
								mapa[i][j] = VACIO;

							// En nuestros mapas la S es la salida (hueco) y la B la ponemos como muro
							if (mapa[i][j] == 'S')
								mapa[i][j] = VACIO;
							else if (mapa[i][j] == 'B')
								mapa[i][j] = MURO;
						}
						i++;
					}
				}
				lector.close();
			}
		}
		catch (FileNotFoundException e)
		{
			mapa = null;
		}

		return mapa;
	}

	/**
	 * Método que mueve al jugador por el mapa con las teclas W, A, S, D hasta
	 * que sale por el hueco del borde.
	 * El jugador se guarda en la matriz con una 'P'. En la variable debajo
	 * guardamos lo que había en esa casilla para no borrar el césped.
	 * @param mapa Matriz del mapa actual.
	 * @param emoji Emoji del jugador.
	 * @param prokedex Array con los pokemons de la PROkedex.
	 * @param teclado Scanner para leer las teclas.
	 */
	public static void moverPorElMapa(char[][] mapa, String emoji, Pokepro[] prokedex, Scanner teclado)
	{
		int fila = 1;
		int columna = 1;
		char debajo = mapa[fila][columna];
		mapa[fila][columna] = JUGADOR;
		boolean salir = false;

		while (!salir)
		{
			pintarMapa(mapa, emoji);
			System.out.print("Comando: ");
			String tecla = teclado.nextLine();

			int nuevaFila = fila;
			int nuevaColumna = columna;
			boolean teclaValida = true;

			if (tecla.equals("w"))
				nuevaFila--;
			else if (tecla.equals("s"))
				nuevaFila++;
			else if (tecla.equals("a"))
				nuevaColumna--;
			else if (tecla.equals("d"))
				nuevaColumna++;
			else
			{
				teclaValida = false;
				System.out.println("Tecla no válida. Usa W, A, S o D.");
			}

			if (teclaValida)
			{
				// Primero miramos si se sale de la matriz, porque si no da error
				if (nuevaFila < 0 || nuevaFila >= mapa.length || nuevaColumna < 0 || nuevaColumna >= mapa[0].length)
				{
					salir = true;
				}
				else if (mapa[nuevaFila][nuevaColumna] == VACIO || mapa[nuevaFila][nuevaColumna] == CESPED)
				{
					// Dejamos lo que había antes y movemos la P
					mapa[fila][columna] = debajo;
					fila = nuevaFila;
					columna = nuevaColumna;
					debajo = mapa[fila][columna];
					mapa[fila][columna] = JUGADOR;

					// Si pisa césped puede salir un pokemon (25%)
					if (debajo == CESPED && Math.random() < PROBABILIDAD_POKEMON)
						encuentroSalvaje(prokedex, teclado);
				}
				else if (mapa[nuevaFila][nuevaColumna] == MURO)
				{
					System.out.println("No puedes moverte en esa dirección, hay un muro.");
				}
				else
				{
					hablarConIcono(mapa[nuevaFila][nuevaColumna]);
				}
			}
		}
	}

	/**
	 * Método que muestra un mensaje cuando el jugador se choca con un icono
	 * del mapa. El jugador no se puede poner encima.
	 * @param icono El icono con el que se ha chocado.
	 */
	public static void hablarConIcono(char icono)
	{
		if (icono == '☆')
			System.out.println("☆ ¡Una estrella brillante! Pero está muy alta para cogerla.");
		else if (icono == '⚐')
			System.out.println("⚐ Esta bandera marca la salida de la zona.");
		else if (icono == '☺')
			System.out.println("☺ Entrenador: ¡Bienvenido al gimnasio!");
		else if (icono == '☻')
			System.out.println("☻ Líder Lamarr: La salida está al fondo, ¡suerte!");
		else
			System.out.println("No puedes moverte en esa dirección.");
	}

	// ==============================================================
	// TEMPORAL: esto es solo para probar mi parte. Se borra al juntarlo.
	// ==============================================================

	public static void main(String[] args)
	{
		Scanner teclado = new Scanner(System.in);
		Pokepro[] prokedex = new Pokepro[9];
		for (int i = 0; i < 9; i++)
			prokedex[i] = new Pokepro();

		jugarPartida(prokedex, Assets.FLAMAMANDRA_EMOJI, teclado);
	}

	public static void pintarMapa(char[][] mapa, String emoji)
	{
		for (int i = 0; i < mapa.length; i++)
		{
			for (int j = 0; j < mapa[i].length; j++)
			{
				if (mapa[i][j] == JUGADOR)
					System.out.print(emoji);
				else
					System.out.print("" + mapa[i][j] + mapa[i][j]);
			}
			System.out.println();
		}
	}

	public static void encuentroSalvaje(Pokepro[] prokedex, Scanner teclado)
	{
		System.out.println("(prueba) Ha aparecido un pokemon salvaje");
	}
}