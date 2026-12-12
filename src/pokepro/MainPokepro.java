package pokepro;
import java.util.Scanner;

public class MainPokepro
{
	Scanner teclado = new Scanner(System.in);
	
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
	 * Método inicial para mostrar el título del juego.
	 */
	public void imprimirCabecera()
	{
		System.out.println("--------------------------------------------------------");
		System.out.println("██████╗░░█████╗░██╗░░██╗███████╗██████╗░██████╗░░█████╗░");
		System.out.println("██╔══██╗██╔══██╗██║░██╔╝██╔════╝██╔══██╗██╔══██╗██╔══██╗");
		System.out.println("██████╔╝██║░░██║█████═╝░█████╗░░██████╔╝██████╔╝██║░░██║");
		System.out.println("██╔═══╝░██║░░██║██╔═██╗░██╔══╝░░██╔═══╝░██╔══██╗██║░░██║");
		System.out.println("██║░░░░░╚█████╔╝██║░╚██╗███████╗██║░░░░░██║░░██║╚█████╔╝");
		System.out.println("╚═╝░░░░░░╚════╝░╚═╝░░╚═╝╚══════╝╚═╝░░░░░╚═╝░░╚═╝░╚════╝░");
		System.out.println("--------------------------------------------------------");
		
		
		System.out.println("\n\n¡Bienvenido a Pokepro!");
		System.out.println("\n--------------------------");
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
		
		imprimirCabecera(); // Llamada al método de imprimir el título del juego.

		while (menuActivo)
		{			
		    for (int i = 0; i < nombresOpciones.length; i++)
		    {
		        if (i == seleccionOpcion)
		            System.out.println("\u25CF " + "< " + nombresOpciones[i] + " >" + " Pulsa ENTER para confirmar la opción.");
		        else
		            System.out.println("\u25CB " + nombresOpciones[i]);
		    }
		    System.out.println("Pulsa W para cambiar a la opción de arriba o S para cambiar a la opción de abajo y pulsa Enter.");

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
			System.out.println("Se ha exportado tu PROkedex en la carpeta 'exports'."); // TODO: Hacer la lógica de exportar el archivo.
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
			// TODO: Lógica de abrir la PROkedex.
		}
		else if(opcion == 3)
		{
			System.out.println("¿Estás seguro de que quieres salir? (s/n)");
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
}