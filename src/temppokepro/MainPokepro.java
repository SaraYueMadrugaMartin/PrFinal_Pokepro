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
	final static String GRIS = "\u001B[90m";
	final static String MARRON = "\u001B[38;5;178m";
	final static String opcionSiNo = (BLANCO + "(" + VERDE + "s" + BLANCO + "/" + ROJO + "n" + BLANCO + ")");
	
	final static char SIGUIENTE_MAPA = 'S';
    final static char ANTERIOR_MAPA = 'B';
	//
	
	/**
	 * Método main del programa. Crea los objetos necesarios (mapa y jugador) y ejecuta el menú principal.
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
		boolean menuActivo = true;
		
		imprimirCabeceras("titulo"); // Llamada al método de imprimir el título del juego.
		
		System.out.println(AZUL + "Pulsa W para cambiar a la opción de arriba o S para cambiar a la opción de abajo y pulsa Enter." + BLANCO);
		
		while (menuActivo)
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
		    	menuActivo = false;
		    	ejecutarOpciones(teclado, seleccionOpcion, pokepro, jugador);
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
			nuevoJuego(teclado, jugador);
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
				menuInicial(teclado, pokepro, jugador);
		}
	}
	
	/**
	 * Método que se encarga de gestionar la lógica de la opción de Nuevo Juego.
	 * Ofrece al jugador elegir entre las tres PokePRO.
	 * Lanza al siguiente nivel.
	 */
	public static void nuevoJuego(Scanner teclado, Pokepro jugador)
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
	    	System.out.println("Has elegido a... " + Assets.VERDESAURIO_TYPE + " " + Assets.VERDESAURIO_NAME + " " + Assets.VERDESAURIO_EMOJI);
	    }	    	
	    else if (seleccion.equals("2"))
	    {
	    	jugador.name = Assets.FLAMAMANDRA_NAME;
	    	jugador.type = Assets.FLAMAMANDRA_TYPE;
	    	jugador.emoji = Assets.FLAMAMANDRA_EMOJI;
	    	System.out.println("Has elegido a... " + Assets.FLAMAMANDRA_TYPE + " " + Assets.FLAMAMANDRA_NAME + " " + Assets.FLAMAMANDRA_EMOJI);
	    }
	    else if (seleccion.equals("3"))
	    {
	    	jugador.name = Assets.SQUIRTUGA_NAME;
	    	jugador.type = Assets.SQUIRTUGA_TYPE;
	    	jugador.emoji = Assets.SQUIRTUGA_EMOJI;
	    	System.out.println("Has elegido a... " + Assets.SQUIRTUGA_TYPE + " " + Assets.SQUIRTUGA_NAME + " " + Assets.SQUIRTUGA_EMOJI);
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
	    moverJugador(teclado, jugador.emoji);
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
		    if (pokepro[i] == null) // Para comprobar que los huecos del array ya ha sido asignados.
		        pokepro[i] = new Pokepro();

		    System.out.println("Number = " + pokepro[i].number);
		    System.out.println("Name = " + pokepro[i].name);
		    System.out.println("Emoji = " + pokepro[i].emoji);
		    System.out.println("Type = " + pokepro[i].type);
		    // System.out.println("Descubierto = " + pokepro[i].descubierto); // Añadir para saber si se ha descubierto o no.
		    System.out.println("----------------------");
		}
		preguntaContinuar(teclado, pokepro, jugador);
	}
	
	/**
	 * 
	 * @param teclado
	 * @param pokepro
	 * @param jugador
	 */
	public static void preguntaContinuar(Scanner teclado, Pokepro[] pokepro, Pokepro jugador)
	{
		String teclaSeleccionada;
		
		do
		{
			System.out.println("¿Quieres volver al menú principal(1) o salir del juego(2)? \n(1/2)");
			teclaSeleccionada = teclado.nextLine();
			
			if (!teclaSeleccionada.equals("1") && !teclaSeleccionada.equals("2"))
				System.out.println("Tecla no válida, inténtalo de nuevo.");
		}

		while (!teclaSeleccionada.equals("1") && !teclaSeleccionada.equals("2"));
		
		if (teclaSeleccionada.equals("1"))
			menuInicial(teclado, pokepro, jugador);
		else
		{
			System.out.println("¡Hasta otra! Tus pokémons te estarán esperando.");
			System.exit(0);
		}
	}
	
	// LÓGICA MAPAS //
	/**
	 * 
	 * @param ruta
	 * @return
	 */
	public static char[][] cargarMapa(String ruta)
	{
	    char[][] mapa = null;

	    try (BufferedReader lector = new BufferedReader(new FileReader(ruta)))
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
	
	public static char[][][] crearMapas()
	{
	    char[][][] mapas = {cargarMapa("maps/PUEBLO_INFORMATICA.txt"), cargarMapa("maps/BOSQUE_GRANDE.txt"), cargarMapa("maps/GIMNASIO_LAMARR.txt")};

	    return mapas;
	}
	
	/**
	 * 
	 * @param mundoActual
	 * @param posJugador
	 * @param emojiJugador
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
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
    
	/**
	 * 
	 * @param mapas
	 * @param indexMapaActual
	 * @param posJugador
	 * @param frasesBienvenida
	 * @return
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
    
    public static void mostrarFraseBienvenida(int indexMapaActual, String[] frasesBienvenida)
    {
    	System.out.println("\n" + frasesBienvenida[indexMapaActual]);
	}
    
    /**
     * 
     * @param direccion
     * @param mundoActual
     * @param posJugador
     * @return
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
        
        posJugador[0] = nuevaFila;
        posJugador[1] = nuevaColumna;
        
        return true;
    }
    
    /**
     * 
     * @param teclado
     * @param emojiJugador
     */
    public static void moverJugador(Scanner teclado, String emojiJugador)
    {
    	char[][][] mapas = crearMapas();    	
    	int[] posJugador = {1, 1}; // [0] = fila; [1] = columna
    	int indexMapaActual = 0;

        String[] frasesBienvenida =
        {
            "¡Te damos la bienvenida a Pueblo Informática!",
            "Estás en Bosque Grande. ¡Ten cuidado con los pokemons salvajes!",
            "¡Has llegado al Gimnasio Lamarr, demuestra todo lo que has aprendido!"
        };
        
        for (char[][] mapa : mapas)
        {
            if (mapa == null)
            {
                System.out.println("No se han podido cargar todos los mapas.");
                return;
            }
        }

        mostrarFraseBienvenida(indexMapaActual, frasesBienvenida);
        
    	System.out.println("Utiliza W, A, S, D para moverte.\n");
        
    	imprimirMapa(mapas[indexMapaActual], posJugador, emojiJugador);
        
        while (true)
        {
        	String direccion = teclado.nextLine();
            
            if (direccion.isEmpty())
                continue;
            
            char tecla = Character.toLowerCase(direccion.charAt(0));

            boolean movimientoRealizado = getTeclaMovimiento(tecla, mapas[indexMapaActual], posJugador);

            if (movimientoRealizado)
            {
                indexMapaActual = cambiarMapa(mapas, indexMapaActual, posJugador, frasesBienvenida);
                imprimirMapa(mapas[indexMapaActual], posJugador, emojiJugador);
            }
            else
            	System.out.println("No puedes moverte en esa dirección.");
        }
    }
    
    /**
     * 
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

/*
 * TODO: Recordatorios menos prioritarios:
 * - Asignar bien los colores correspondientes a cada tipo de texto (texto normal, avisos, sugerencias, etc).
 * - ¿Quieres sobreescribir el archivo .txt?
 * - Gestionar las opciones si falla la exportación del .txt.
 * - Meter como pequeña carga (delays) ¿?
 * - Comprobar todos las opciones malas que pueden meter los usuarios y gestionarlas.
 * - Aviso si quieren salir: Si sales del juego, se perderán todos los datos de la PROkedex, ¿estás seguro que quieres salir?
 */