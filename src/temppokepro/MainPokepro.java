package temppokepro;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MainPokepro
{
	// CONSTANTES
	final static String VERDE = "\u001B[32m";
	final static String ROJO = "\u001B[31m";
	final static String AMARILLO = "\u001B[33m";
	final static String BLANCO = "\u001B[0m";
	final static String AZUL = "\u001B[96m";
	final static String MARRON = "\u001B[38;5;178m";
	final static String ROSA = "\u001B[95m";
	final static String opcionSiNo = (BLANCO + "(" + VERDE + "s" + BLANCO + "/" + ROJO + "n" + BLANCO + ")");
	final static String opcionUnoDos = (BLANCO + "(" + VERDE + "1" + BLANCO + "/" + ROJO + "2" + BLANCO + ")");
	
	final static char SIGUIENTE_MAPA = 'S';
    final static char ANTERIOR_MAPA = 'B';
	//
	
	/**
	 * Método principal del programa. Inicializa el Scanner, la PROkedex y el jugador, y ejecuta el menú principal.
	 * @param args
	 */
	public static void main(String[] args)
	{
		Scanner teclado = new Scanner(System.in);
		Pokepro[] pokepro = new Pokepro[9];
		Pokepro jugador = new Pokepro();
		
		menuInicial(teclado, pokepro, jugador);
    }
	
	/**
	 * Método que se encarga de mostrar el menú inicial al jugador.
	 * Gestiona la lógica de elegir entre las opciones.
	 */
	public static void menuInicial(Scanner teclado, Pokepro[] pokepro, Pokepro jugador)
	{
		String[] nombresOpciones = {"Nuevo Juego", "Exportar PROkedex", "Abrir PROkedex", "Salir"};
		int seleccionOpcion = 0;
		
		imprimirCabeceras("titulo"); // Llamada al método de imprimir el título del juego.
		
		System.out.println(AZUL + "Pulsa W para cambiar a la opción de arriba o S para cambiar a la opción de abajo y pulsa Enter." + BLANCO);
		
		while (true)
		{			
		    for (int i = 0; i < nombresOpciones.length; i++)
		    {
		        if (i == seleccionOpcion)
		            System.out.println(VERDE + "\u25CF " + "< " + nombresOpciones[i] + " >" + AZUL + " Pulsa ENTER para confirmar la opción." + BLANCO);
		        else
		            System.out.println("\u25CB " + nombresOpciones[i]);
		    }
		    
		    String teclaSeleccionada = teclado.nextLine(); // Variable para guardar la tecla que pulsa el jugador.
		    
		    if(teclaSeleccionada.equalsIgnoreCase("w") && seleccionOpcion > 0)
		    	seleccionOpcion--;
		    else if(teclaSeleccionada.equalsIgnoreCase("s") && seleccionOpcion < nombresOpciones.length - 1)
		    	seleccionOpcion++;
		    else if(teclaSeleccionada.isEmpty())
		    {
		    	ejecutarOpciones(teclado, seleccionOpcion, pokepro, jugador);
		    	imprimirCabeceras("titulo");
		    }
		}
	}
		
	/**
	 * Método que se encarga de gestionar qué cabecera mostrar.
	 * @param cabecera Nombre de la cabecera que se quiere mostrar.
	 */
	public static void imprimirCabeceras(String cabecera)
	{
		if(cabecera.equals("titulo"))
		{
			System.out.println("--------------------------------------------------------");
			System.out.println(ROJO + "██████╗░░█████╗░██╗░░██╗███████╗██████╗░██████╗░░█████╗░" + BLANCO);
			System.out.println(ROJO + "██╔══██╗██╔══██╗██║░██╔╝██╔════╝██╔══██╗██╔══██╗██╔══██╗" + BLANCO);
			System.out.println(ROJO + "██████╔╝██║░░██║█████═╝░█████╗░░██████╔╝██████╔╝██║░░██║" + BLANCO);
			System.out.println(ROJO + "██╔═══╝░██║░░██║██╔═██╗░██╔══╝░░██╔═══╝░██╔══██╗██║░░██║" + BLANCO);
			System.out.println(ROJO + "██║░░░░░╚█████╔╝██║░╚██╗███████╗██║░░░░░██║░░██║╚█████╔╝" + BLANCO);
			System.out.println(ROJO + "╚═╝░░░░░░╚════╝░╚═╝░░╚═╝╚══════╝╚═╝░░░░░╚═╝░░╚═╝░╚════╝░" + BLANCO);
			System.out.println("--------------------------------------------------------");
			
			
			System.out.println("\n\n¡Bienvenido a Pokepro!");
			System.out.println("\n--------------------------");
		}
		else if(cabecera.equals("prokedex"))
		{
		    System.out.println("*=====*=====*=====*=====*=====*=====*=====*=====*");
		    System.out.println("███████████████████████████████████████████████████");
		    System.out.println("█    ██    ███    ██  ██  █     █    ██     █  █  █");
		    System.out.println("█  █  █  █  █  ██  █  █  ██  ████  █  █  ████  █  █");
		    System.out.println("█    ██    ██  ██  █    ███    ██  █  █    ███   ██");
		    System.out.println("█  ████  █  █  ██  █  █  ██  ████  █  █  ████  █  █");
		    System.out.println("█  ████  █  ██    ██  ██  █     █    ██     █  █  █");
		    System.out.println("███████████████████████████████████████████████████");
		    System.out.println("*=====*=====*=====*=====*=====*=====*=====*=====*\n");
		}
	}
	
	/**
	 * Método que se encarga de gestionar la lógica de las opciones que se ofrecen al jugador.
	 * @param opcion Número de la opción que ha escogido el jugador en el menú.
	 */
	public static void ejecutarOpciones(Scanner teclado, int opcion, Pokepro[] pokepro, Pokepro jugador)
	{
		String teclaSeleccionada;
		
		if(opcion == 0)
		{
			System.out.println("¡Comienzas una nueva partida!");
			// TODO: Lógica de pasar al primer mundo.
			nuevoJuego(teclado, jugador, pokepro);
		}
		else if(opcion == 1)
		{
			exportarProkedex(pokepro);
			preguntaContinuar(teclado, pokepro, jugador);
		}
		else if(opcion == 2)
		{
			System.out.println("Se ha abierto tu PROkedex.");
			abrirProkedex(teclado, pokepro, jugador);
		}
		else if(opcion == 3)
		{
			System.out.println(AZUL + "¿Estás seguro de que quieres salir?" + opcionSiNo);
			teclaSeleccionada = teclado.nextLine();
			if(teclaSeleccionada.equalsIgnoreCase("s"))
			{
				System.out.println("¡Hasta otra! Tus pokémons te estarán esperando.");
				System.exit(0);
			}
			else if(teclaSeleccionada.equalsIgnoreCase("n"))
				return;
		}
	}
	
	/**
	 * Método que se encarga de gestionar la lógica de la opción de Nuevo Juego.
	 * Ofrece al jugador elegir entre las tres PokePRO.
	 * Lanza al siguiente nivel.
	 */
	public static void nuevoJuego(Scanner teclado, Pokepro jugador, Pokepro[] pokepro)
	{
		String teclaSeleccionada;
		
		System.out.println("Elige una PokePRO con la que jugar.");

		System.out.println(".================================================.");
	    System.out.println("|                                                |");
	    System.out.println("|       . - .         . - .         . - .        |");
	    System.out.println("|      (  o  ) 🌿    (  o  ) 🔥    (  o  ) 💧    |");
	    System.out.println("|       ' - '         ' - '         ' - '        |");
	    System.out.println("|        [1]           [2]           [3]         |");
	    System.out.println("'================================================'");
	    
	    String seleccion = pedirPokePRO(teclado);
	    
	    if (seleccion.equals("1"))
	    {
	    	jugador.name = Assets.VERDESAURIO_NAME;
	    	jugador.type = Assets.VERDESAURIO_TYPE;
	    	jugador.emoji = Assets.VERDESAURIO_EMOJI;
	    	jugador.number = Assets.VERDESAURIO_POKEPRO;
	    	System.out.println("Has elegido a... " + Assets.VERDESAURIO_TYPE + " " + Assets.VERDESAURIO_NAME + " " + Assets.VERDESAURIO_EMOJI);
	    }	    	
	    else if (seleccion.equals("2"))
	    {
	    	jugador.name = Assets.FLAMAMANDRA_NAME;
	    	jugador.type = Assets.FLAMAMANDRA_TYPE;
	    	jugador.emoji = Assets.FLAMAMANDRA_EMOJI;
	    	jugador.number = Assets.FLAMAMANDRA_POKEPRO;
	    	System.out.println("Has elegido a... " + Assets.FLAMAMANDRA_TYPE + " " + Assets.FLAMAMANDRA_NAME + " " + Assets.FLAMAMANDRA_EMOJI);
	    }
	    else if (seleccion.equals("3"))
	    {
	    	jugador.name = Assets.SQUIRTUGA_NAME;
	    	jugador.type = Assets.SQUIRTUGA_TYPE;
	    	jugador.emoji = Assets.SQUIRTUGA_EMOJI;
	    	jugador.number = Assets.SQUIRTUGA_POKEPRO;
	    	System.out.println("Has elegido a... " + Assets.SQUIRTUGA_TYPE + " " + Assets.SQUIRTUGA_NAME + " " + Assets.SQUIRTUGA_EMOJI);
	    }
	    
	    int numero = jugador.number;

	    if (pokepro[numero] == null)
	    {
	        pokepro[numero] = new Pokepro();
	        pokepro[numero].number = jugador.number;
	        pokepro[numero].name = jugador.name;
	        pokepro[numero].emoji = jugador.emoji;
	        pokepro[numero].type = jugador.type;

	        System.out.println(VERDE + "¡Pokemon inicial registrado en la PROkedex!" + BLANCO);
	    }
	    
	    System.out.println("Pulsa ENTER para empezar tu partida en Pueblo Informática 🏠");
	    
	    do
	    {
	        teclaSeleccionada = teclado.nextLine();

	        if (!teclaSeleccionada.isEmpty())
	        	System.out.println("Debes pulsar ENTER para continuar.");
	    }
	    while (!teclaSeleccionada.isEmpty());
	    
	    System.out.println("¡Genial! Preparáos tu pokemon y tú para empezar una nueva aventura...\n");
	    barraCarga();
	    moverJugador(teclado, jugador.emoji, pokepro);
	}
	
	/**
	 * Método que gestiona la elección del jugador sobre las PokePRO.
	 * Se repite la petición de la tecla hasta que el usuario introduce una opción válida (1, 2 o 3).
	 * @return teclaSeleccionada La opción que elige el jugador de tipo String.
	 */
	public static String pedirPokePRO(Scanner teclado)
	{
		String teclaSeleccionada;

	    do
	    {
	    	System.out.print("Introduce el número de la PokePRO: ");
	        teclaSeleccionada = teclado.nextLine();

	        if (!teclaSeleccionada.equals("1") && !teclaSeleccionada.equals("2") && !teclaSeleccionada.equals("3"))
	        	System.out.println("Tecla no válida, inténtalo de nuevo.");

	    }
	    while (!teclaSeleccionada.equals("1") && !teclaSeleccionada.equals("2") &&!teclaSeleccionada.equals("3"));
	    
	    return teclaSeleccionada;
	}
	
	/**
	 * Método que gestiona la lógica para la exportación del documento con la información de la PROkedex.
	 * Imprime la cabecera y los datos de los pokemons.
	 */
	public static void exportarProkedex(Pokepro[] pokepro)
	{
		File carpetaExports = new File("exports");
		File archivo = new File(carpetaExports, "myLastPROkedex.txt");

	    if (!carpetaExports.exists())
	    	carpetaExports.mkdirs();

	    try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo)))
	    {
	    	escritor.write(
	    			"*=====*=====*=====*=====*=====*=====*=====*=====*\n" +
	    		    "███████████████████████████████████████████████████\n" +
	    		    "█    ██    ███    ██  ██  █     █    ██     █  █  █\n" +
	    		    "█  █  █  █  █  ██  █  █  ██  ████  █  █  ████  █  █\n" +
	    		    "█    ██    ██  ██  █    ███    ██  █  █    ███   ██\n" +
	    		    "█  ████  █  █  ██  █  █  ██  ████  █  █  ████  █  █\n" +
	    		    "█  ████  █  ██    ██  ██  █     █    ██     █  █  █\n" +
	    		    "███████████████████████████████████████████████████\n" +
	    		    "*=====*=====*=====*=====*=====*=====*=====*=====*\n"
	    		);
            
	        for (int i = 0; i < pokepro.length; i++)
	        {
	            if (pokepro[i] == null)
	                pokepro[i] = new Pokepro();
	            
	            escritor.write("Number = " + pokepro[i].number);
	            escritor.newLine();
	            escritor.write("Name = " + pokepro[i].name);
	            escritor.newLine();
	            escritor.write("Emoji = " + pokepro[i].emoji);
	            escritor.newLine();
	            escritor.write("Type = " + pokepro[i].type);
	            escritor.newLine();
	            // escritor.write("Descubierto = " + pokepro[i]); // Añadir algo para saber si se ha descubierto o no.
	            escritor.newLine();
	            escritor.write("--------------------------");
	            escritor.newLine();
	        }
	        System.out.println("Se ha exportado tu PROkedex en la carpeta 'exports'.");

	    }
	    catch (IOException e) // Aviso para errores que pueden surgir al intentar exportar.
	    {
	        System.out.println("No se ha podido exportar correctamente la PROkedex: " + e.getMessage());
	        System.out.println("¿Quieres intentar exportar la PROkedex de nuevo?" + opcionSiNo);
	    }
	}
	
	/**
	 * Método que gestiona la lógica de abrir la Prokédex.
	 * Primero se inicializa la lista comprobando que los huecos del array estén vacíos.
	 * Rellena los huecos del array vacíos con los atributos de cada uno de los pokemons.
	 * Pregunta al usuario si quiere continuar en el juego o si quiere salir.
	 */
	public static void abrirProkedex(Scanner teclado, Pokepro[] pokepro, Pokepro jugador)
	{
		imprimirCabeceras("prokedex"); // Llamada al método de imprimir la cabecera de la pantalla de Prokedex.
		
		for (int i = 0; i < pokepro.length; i++)
		{
		    if (pokepro[i] == null)
		    {
		    	System.out.println("Number = -1");
		        System.out.println("Name = Unknown");
		        System.out.println("Emoji = Unknown");
		        System.out.println("Type = Unknown");
		    }
		    else
		    {
		        System.out.println("Number = " + pokepro[i].number);
		        System.out.println("Name = " + pokepro[i].name);
		        System.out.println("Emoji = " + pokepro[i].emoji);
		        System.out.println("Type = " + pokepro[i].type);
		    }

		    System.out.println("----------------------");
		}
		preguntaContinuar(teclado, pokepro, jugador);
	}
	
	/**
	 * Método que gestiona el volver al menú inicial o salir del juego.
	 * @param teclado Scanner para leer la opción seleccionada.
	 * @param pokepro Array de la PROkedex.
	 * @param jugador Objeto que representa al jugador.
	 */
	public static void preguntaContinuar(Scanner teclado, Pokepro[] pokepro, Pokepro jugador)
	{
		String teclaSeleccionada;
		
		do
		{
			System.out.println("¿Quieres volver al menú principal(1) o salir del juego(2)? " + opcionUnoDos);
			teclaSeleccionada = teclado.nextLine();
			
			if (!teclaSeleccionada.equals("1") && !teclaSeleccionada.equals("2"))
				System.out.println("Tecla no válida, inténtalo de nuevo.");
		}

		while (!teclaSeleccionada.equals("1") && !teclaSeleccionada.equals("2"));
		
		if (teclaSeleccionada.equals("1"))
			return;
		else
		{
			System.out.println("¡Hasta otra! Tus pokémons te estarán esperando.");
			System.exit(0);
		}
	}
	
	// LÓGICA MAPAS //
	/**
	 * Método que carga un mapa desde un archivo de texto en UTF-8.
	 * @param ruta Ruta del archivo del mapa.
	 * @return Matriz del mapa o null si se produce un error de lectura.
	 */
	public static char[][] cargarMapa(String ruta)
	{
	    char[][] mapa = null;

	    try (BufferedReader lector = new BufferedReader(new FileReader(ruta, java.nio.charset.StandardCharsets.UTF_8)))
	    {
	        java.util.ArrayList<char[]> filas = new java.util.ArrayList<>();
	        String linea;

	        while ((linea = lector.readLine()) != null)
	        	filas.add(linea.toCharArray());

	        mapa = filas.toArray(new char[0][]);
	    }
	    catch (IOException e)
	    {
	        System.out.println("Error al cargar el mapa: " + e.getMessage());
	    }

	    return mapa;
	}
	
	/**
	 * Método que carga los tres mapas del juego.
	 * @return Array con las matrices de los mapas.
	 */
	public static char[][][] crearMapas()
	{
	    char[][][] mapas = {cargarMapa("maps/PUEBLO_INFORMATICA.txt"), cargarMapa("maps/BOSQUE_GRANDE.txt"), cargarMapa("maps/GIMNASIO_LAMARR.txt")};

	    return mapas;
	}
	
	/**
	 * Método que se encarga de imprimir el mapa actual y la posición del jugador.
	 * Tiene en cuenta los símbolos de límites, hierba, salidas y otros elementos interactuables del mapa.
	 * @param mundoActual Matriz del mapa actual.
	 * @param posJugador Coordenadas del jugador.
	 * @param emojiJugador Emoji que representa al jugador.
	 */
	public static void imprimirMapa(char[][] mundoActual, int[] posJugador, String emojiJugador)
    {
        for (int i = 0; i < mundoActual.length; i++)
        {
            for (int j = 0; j < mundoActual[i].length; j++)
            {
                if (i == posJugador[0] && j == posJugador[1])
                    System.out.print(emojiJugador);
                else if(mundoActual[i][j] == '#')
                    System.out.print(MARRON + mundoActual[i][j] + " " + BLANCO);
                else if(mundoActual[i][j] == 'v')
                	System.out.print(VERDE + mundoActual[i][j] + " " + BLANCO);
                else if (mundoActual[i][j] == SIGUIENTE_MAPA || mundoActual[i][j] == ANTERIOR_MAPA)
                    System.out.print("  ");
                else if (mundoActual[i][j] == '☆' || mundoActual[i][j] == '⚐' || mundoActual[i][j] == '☺' || mundoActual[i][j] == '☻')
                   System.out.print(ROSA + mundoActual[i][j] + " " + BLANCO);
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
    
	/**
	 * Método que gestiona la lógica de cambiar de mapa cuando se llega a la salida de cada región.
	 * @param mapas Array con todos los mapas.
	 * @param indexMapaActual Índice del mapa actual.
	 * @param posJugador Coordenadas del jugador.
	 * @param frasesBienvenida Mensajes de bienvenida de cada mapa.
	 * @return Índice del mapa resultante.
	 */
    public static int cambiarMapa(char[][][] mapas, int indexMapaActual, int[] posJugador, String[] frasesBienvenida)
    {
    	char salida = mapas[indexMapaActual][posJugador[0]][posJugador[1]];

        if (salida == ANTERIOR_MAPA && indexMapaActual > 0)
            indexMapaActual--;
        else if (salida == SIGUIENTE_MAPA && indexMapaActual < mapas.length - 1)
            indexMapaActual++;
        else
            return indexMapaActual;

        posJugador[0] = 1;
        posJugador[1] = 1;

        mostrarFraseBienvenida(indexMapaActual, frasesBienvenida);

        return indexMapaActual;
	}
    
    /**
     * Método que muestra el mensaje de bienvenida del mapa actual.
     * @param indexMapaActual Índice del mapa actual.
     * @param frasesBienvenida Array con los mensajes de bienvenida.
     */
    public static void mostrarFraseBienvenida(int indexMapaActual, String[] frasesBienvenida)
    {
    	System.out.println("\n" + frasesBienvenida[indexMapaActual]);
	}
    
    /**
     * Método que comprueba las teclas introducidas para ejecutar la dirección que escoge el jugador para moverse en el mapa.
     * @param direccion Tecla de movimiento introducida.
     * @param mundoActual Matriz del mapa actual.
     * @param posJugador Coordenadas del jugador.
     * @return true si el movimiento se realiza y false si no.
     */
    public static boolean getTeclaMovimiento(char direccion, char[][] mundoActual, int[] posJugador)
    {
    	int nuevaFila = posJugador[0];
    	int nuevaColumna = posJugador[1];
        direccion = Character.toLowerCase(direccion);

        if (direccion == 'w')
            nuevaFila--;
        else if (direccion == 's')
            nuevaFila++;
        else if (direccion == 'a')
            nuevaColumna--;
        else if (direccion == 'd')
            nuevaColumna++;
        else
        	return false;

        if (nuevaFila < 0 || nuevaFila >= mundoActual.length || nuevaColumna < 0 || nuevaColumna >= mundoActual[nuevaFila].length || mundoActual[nuevaFila][nuevaColumna] == '#')
        	return false;
        
        char casilla = mundoActual[nuevaFila][nuevaColumna];

        if (casilla == '☆' || casilla == '⚐' || casilla == '☺' || casilla == '☻')
        {
            hablarNPC(casilla);
            return false;
        }

        if (casilla != ' ' && casilla != 'v' && casilla != SIGUIENTE_MAPA && casilla != ANTERIOR_MAPA)
            return false;

        posJugador[0] = nuevaFila;
        posJugador[1] = nuevaColumna;

        return true;
    }
    
    /**
     * Método que gestiona el sistema de movimiento del jugador y la exploración de los mapas.
     * @param teclado Scanner para leer las teclas.
     * @param emojiJugador Emoji que representa al jugador.
     * @param pokepro Array de la PROkedex.
     */
    public static void moverJugador(Scanner teclado, String emojiJugador, Pokepro[] pokepro)
    {
    	char[][][] mapas = crearMapas();    	
    	int[] posJugador = {1, 1}; // [0] = fila; [1] = columna
    	int indexMapaActual = 0;
    	double probabilidadPokemon = 0.25;

        String[] frasesBienvenida =
        {
            "¡Te damos la bienvenida a Pueblo Informática!",
            "Estás en Bosque Grande. ¡Ten cuidado con los pokemons salvajes!",
            "¡Has llegado al Gimnasio Lamarr, demuestra todo lo que has aprendido!"
        };
        
        for (int i = 0; i < mapas.length; i++)
        {
            if (mapas[i] == null || mapas[i].length < 2 || mapas[i][1].length < 2)
            {
                System.out.println("No se han podido cargar todos los mapas correctamente.");
                return;
            }
        }

        mostrarFraseBienvenida(indexMapaActual, frasesBienvenida);
        
    	System.out.println("Utiliza W, A, S, D para moverte y P para volver al menú.\n");
        
    	imprimirMapa(mapas[indexMapaActual], posJugador, emojiJugador);
        
        while (true)
        {
        	if (!teclado.hasNextLine())
                return;
        	
        	String direccion = teclado.nextLine().trim();
        	
        	if (direccion.equalsIgnoreCase("p"))
        	{
        	    if (pauseGame(teclado))
        	        return;

        	    continue;
        	}
            
            if (direccion.isEmpty())
                continue;
            
            if (direccion.length() != 1)
            {
                System.out.println("Tecla no válida. Usa W, A, S o D.");
                continue;
            }
            
            char tecla = Character.toLowerCase(direccion.charAt(0));

            boolean movimientoRealizado = getTeclaMovimiento(tecla, mapas[indexMapaActual], posJugador);

            if (movimientoRealizado)
            {
            	char casilla = mapas[indexMapaActual][posJugador[0]][posJugador[1]];
            	
            	if (indexMapaActual == mapas.length - 1 && casilla == SIGUIENTE_MAPA)
            	{
            	    System.out.println(VERDE + "¡Enhorabuena! Has llegado al final del Gimnasio Lamarr." + BLANCO);
            	    String respuesta;

            	    do
            	    {
            	        System.out.println("¿Quieres volver al menú principal(1) o salir del juego(2)? " + opcionUnoDos);
            	        respuesta = teclado.nextLine().trim();

            	        if (!respuesta.equals("1") && !respuesta.equals("2"))
            	            System.out.println("Tecla no válida. Introduce 1 o 2.");
            	    }
            	    while (!respuesta.equals("1") && !respuesta.equals("2"));

            	    if (respuesta.equals("1"))
            	        return;

            	    System.out.println("¡Hasta otra! Tus pokémons te estarán esperando.");
            	    System.exit(0);
            	}
            	
                if (casilla == 'v' && Math.random() < probabilidadPokemon)
                    capturaPokemon(pokepro, teclado);

                indexMapaActual = cambiarMapa(mapas, indexMapaActual, posJugador, frasesBienvenida);
                imprimirMapa(mapas[indexMapaActual], posJugador, emojiJugador);
            }
            else
            	System.out.println("No puedes moverte en esa dirección.");
        }
    }
    
    /**
     * Método que gestiona la pausa del juego y pregunta si se desea volver al menú principal.
     * @param teclado Scanner para leer la respuesta.
     * @return true si se desea volver al menú y false si no.
     */
    public static boolean pauseGame(Scanner teclado)
    {
        String respuesta;

        do
        {
            System.out.print("¿Quieres volver al menú principal? " + opcionSiNo);
            respuesta = teclado.nextLine().trim();

            if (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n"))
                System.out.println("Respuesta no válida. Usa s o n.");
        }
        while (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n"));

        return respuesta.equalsIgnoreCase("s");
    }
    
    /**
     * Método que muestra un mensaje según el icono de interacción.
     * @param icono Emoji del icono seleccionado.
     */
    public static void hablarNPC(char icono)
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
    
    /**
     * Método que gestiona el sistema de encuentro y captura de un pokémon salvaje.
     * Se pregunta al jugador si quiere capturarlo o no. Tiene un 50% de probabilidades de capturarlo si decide lanzarle la pokeball.
     * @param pokepro Array de la PROkedex.
     * @param teclado Scanner para leer la respuesta del jugador.
     */
    public static void capturaPokemon(Pokepro[] pokepro, Scanner teclado)
    {
    	String[] nombres =
    	    {
    	        Assets.VOLTACHU_NAME,
    	        Assets.VERDESAURIO_NAME,
    	        Assets.FLAMAMANDRA_NAME,
    	        Assets.SQUIRTUGA_NAME,
    	        Assets.GUSANOPIE_NAME,
    	        Assets.MIAURICIO_NAME,
    	        Assets.GENGANSTER_NAME,
    	        Assets.EEVEECTOR_NAME,
    	        Assets.DORMILAX_NAME
    	    };

    	    String[] emojis =
    	    {
    	        Assets.VOLTACHU_EMOJI,
    	        Assets.VERDESAURIO_EMOJI,
    	        Assets.FLAMAMANDRA_EMOJI,
    	        Assets.SQUIRTUGA_EMOJI,
    	        Assets.GUSANOPIE_EMOJI,
    	        Assets.MIAURICIO_EMOJI,
    	        Assets.GENGANSTER_EMOJI,
    	        Assets.EEVEECTOR_EMOJI,
    	        Assets.DORMILAX_EMOJI
    	    };

    	    String[] tipos =
    	    {
    	        Assets.VOLTACHU_TYPE,
    	        Assets.VERDESAURIO_TYPE,
    	        Assets.FLAMAMANDRA_TYPE,
    	        Assets.SQUIRTUGA_TYPE,
    	        Assets.GUSANOPIE_TYPE,
    	        Assets.MIAURICIO_TYPE,
    	        Assets.GENGANSTER_TYPE,
    	        Assets.EEVEECTOR_TYPE,
    	        Assets.DORMILAX_TYPE
    	    };

    	    int numero = (int) (Math.random() * nombres.length);

    	    System.out.println(AMARILLO + "¡Ha aparecido un Pokemon salvaje!" + BLANCO);
    	    System.out.println(tipos[numero] + " " + nombres[numero] + " " + emojis[numero]);
    	    
    	    String respuesta;

    	    do
    	    {
    	        System.out.print("¿Quieres intentar capturarlo con una pokeball? " + opcionSiNo);
    	        respuesta = teclado.nextLine().trim();

    	        if (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n"))
    	            System.out.println("Respuesta no válida. Usa s o n.");

    	    }
    	    while (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n"));

    	    if (respuesta.equalsIgnoreCase("s"))
    	    {
    	        if (Math.random() < 0.25)
    	        {
    	            if (pokepro[numero] == null)
    	            {
    	                pokepro[numero] = new Pokepro();
    	                pokepro[numero].number = numero;
    	                pokepro[numero].name = nombres[numero];
    	                pokepro[numero].emoji = emojis[numero];
    	                pokepro[numero].type = tipos[numero];

    	                System.out.println(VERDE + "¡Pokemon capturado y registrado!" + BLANCO);
    	            }
    	            else
    	            	System.out.println("Pokemon capturado. Ya está registrado en la PROkedex.");
    	        }
    	        else
    	        	System.out.println(ROJO + "¡El Pokemon ha escapado de la pokeball!" + BLANCO);
    	    }
    	    else
    	    	System.out.println("Has dejado escapar al Pokemon.");
    }
    
    /**
     * Método que muestra una barra de carga antes de iniciar la partida.
     */
    public static void barraCarga()
    {
    	System.out.print("Cargando...\n");
    	
    	for (int i = 0; i < 20; i++)
	    {
	        System.out.print("-");

	        try
	        {
	            Thread.sleep(60);
	        }
	        catch (InterruptedException e)
	        {
	            Thread.currentThread().interrupt();
	            return;
	        }
	    }
    	System.out.println();
	}
}