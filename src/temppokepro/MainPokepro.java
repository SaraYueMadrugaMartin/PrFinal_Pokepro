package temppokepro;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class MainPokepro
{
	// Variables de colores.
	final String VERDE = "\u001B[32m";
	final String ROJO = "\u001B[31m";
	final String AMARILLO = "\u001B[33m";
	final String BLANCO = "\u001B[0m";
	final String AZUL = "\u001B[96m";
	//
	
	// Variables globales de la clase.
	Scanner teclado = new Scanner(System.in); // Variable global para poder introducir entradas de teclado.
	Pokepro[] pokepro = new Pokepro[9];
	String opcionSiNo = (BLANCO + "(" + VERDE + "s" + BLANCO + "/" + ROJO + "n" + BLANCO + ")");
	Pokepro jugador;
	MapasMundo mapa;
	//
	
	/**
	 * Método main del programa. Crea los objetos necesarios (mapa y jugador) y ejecuta el menú principal.
	 * @param args
	 */
	public static void main(String[] args)
	{
		MainPokepro game = new MainPokepro();
		
		game.mapa = new MapasMundo();
		game.jugador = new Pokepro();
		game.menuInicial();
    }
	
	/**
	 * Método que se encarga de mostrar el menú inicial al jugador.
	 * Gestiona la lógica de elegir entre las opciones.
	 */
	public void menuInicial()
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
		    	ejecutarOpciones(seleccionOpcion);
		    }
		}
	}
		
	/**
	 * Método que se encarga de gestionar qué cabecera mostrar.
	 * @param cabecera Nombre de la cabecera que se quiere mostrar.
	 */
	public void imprimirCabeceras(String cabecera)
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
	public void ejecutarOpciones(int opcion)
	{
		String teclaSeleccionada;
		
		if(opcion == 0)
		{
			System.out.println("¡Comienzas una nueva partida!");
			// TODO: Lógica de pasar al primer mundo.
			nuevoJuego();
		}
		else if(opcion == 1)
		{
			exportarProkedex();
			preguntaContinuar();
		}
		else if(opcion == 2)
		{
			System.out.println("Se ha abierto tu PROkedex.");
			abrirProkedex();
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
				menuInicial();
		}
	}
	
	/**
	 * Método que se encarga de gestionar la lógica de la opción de Nuevo Juego.
	 * Ofrece al jugador elegir entre las tres PokePRO.
	 * Lanza al siguiente nivel.
	 */
	public void nuevoJuego()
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
	    
	    String seleccion = pedirPokePRO();
	    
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
	    mapa.barraCarga();
	    mapa.moverJugador(jugador.emoji);
	}
	
	/**
	 * Método que gestiona la elección del jugador sobre las PokePRO.
	 * Se repite la petición de la tecla hasta que el usuario introduce una opción válida (1, 2 o 3).
	 * @return teclaSeleccionada La opción que elige el jugador de tipo String.
	 */
	public String pedirPokePRO()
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
	public void exportarProkedex()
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
	            escritor.write("Descubierto = " + pokepro[i].descubierto);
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
	public void abrirProkedex()
	{
		String teclaSeleccionada;
		
		imprimirCabeceras("prokedex"); // Llamada al método de imprimir la cabecera de la pantalla de Prokedex.
		
		for (int i = 0; i < pokepro.length; i++)
		{
		    if (pokepro[i] == null) // Para comprobar que los huecos del array ya ha sido asignados.
		        pokepro[i] = new Pokepro();

		    System.out.println("Number = " + pokepro[i].number);
		    System.out.println("Name = " + pokepro[i].name);
		    System.out.println("Emoji = " + pokepro[i].emoji);
		    System.out.println("Type = " + pokepro[i].type);
		    System.out.println("Descubierto = " + pokepro[i].descubierto);
		    System.out.println("----------------------");
		}
		preguntaContinuar();
	}
	
	public void preguntaContinuar()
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
			menuInicial();
		else
		{
			System.out.println("¡Hasta otra! Tus pokémons te estarán esperando.");
			System.exit(0);
		}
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