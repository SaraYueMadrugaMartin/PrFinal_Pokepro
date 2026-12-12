package pokepro;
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
	final String AZUL = "\u001B[34m";
	//
	
	String opcionSiNo = new String(BLANCO + "(" + VERDE + "s" + BLANCO + "/" + ROJO + "n" + BLANCO + ")");
	
	// Variables globales.
	Scanner teclado = new Scanner(System.in); // Variable global para poder introducir entradas de teclado.
	Pokepro[] pokepro = new Pokepro[9];
	//
	
	/**
	 * Método main del programa.
	 * @param args
	 */
	public static void main(String[] args)
	{
		MainPokepro game = new MainPokepro();
		
		game.menuInicial();
    }
	
	/**
	 * Método que se encarga de gestionar qué cabecera mostrar.
	 * @param cabecera Nombre de la cabecera que se quiere mostrar.
	 */
	public void imprimirCabeceras(String cabecera)
	{
		if(cabecera == "titulo")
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
		else if(cabecera == "prokedex")
		{
		    System.out.println("*=====*=====*=====*=====*=====*=====*=====*=====*");
		    System.out.println("███████████████████████████████████████████████████");
		    System.out.println("█    ██    ███    ██  ██  █     █    ██     █  █  █");
		    System.out.println("█  █  █  █  █  ██  █  █  ██  ████  █  █  ████  █  █");
		    System.out.println("█    ██    ██  ██  █    ███    ██  █  █    ███   ██");
		    System.out.println("█  ████  █  █  ██  █  █  ██  ████  █  █  ████  █  █");
		    System.out.println("█  ████  █  ██    ██  ██  █     █    ██     █  █  █");
		    System.out.println("▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀");
		    System.out.println("*=====*=====*=====*=====*=====*=====*=====*=====*\n");
		}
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
		}
		else if(opcion == 1)
		{
			exportarProkedex();
			System.out.println("¿Quieres volver al menú principal(1) o salir del juego(2)? \n(1/2)");
			teclaSeleccionada = teclado.nextLine();
			
			if(teclaSeleccionada.equalsIgnoreCase("1"))
				menuInicial();
			else if(teclaSeleccionada.equalsIgnoreCase("2"))
				System.exit(0);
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
	 * Método que gestiona la lógica para la exportación del documento con la información de la PROkedex.
	 */
	public void exportarProkedex()
	{
		File carpetaExports = new File("exports");

	    if (!carpetaExports.exists())
	    	carpetaExports.mkdirs();

	    File archivo = new File(carpetaExports, "prokedex.txt");

	    try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo)))
	    {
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
		
		System.out.println("¿Quieres volver al menú principal(1) o salir del juego(2)? \n(1/2)");
		teclaSeleccionada = teclado.nextLine();
	}
}