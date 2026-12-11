package pokepro;
import java.util.Scanner;

public class MainPokepro
{
	public static void main(String[] args)
	{
		MainPokepro game = new MainPokepro();
		
		game.menuInicial();
    }
	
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
	
	public void menuInicial()
	{
		Scanner teclado = new Scanner(System.in);		
		String[] nombresOpciones = {"Nuevo Juego", "Exportar PROkedex", "Abrir PROkedex", "Salir"};
		int seleccionOpcion = 0;
		boolean menuActivo = true;
		
		imprimirCabecera(); // Llamada al método de imprimir el título del juego.

		while (menuActivo)
		{
			String teclaSeleccionada = teclado.nextLine(); // Variable para guardar la tecla que pulsa el jugador.
			
		    for (int i = 0; i < nombresOpciones.length; i++)
		    {
		        if (i == seleccionOpcion)
		            System.out.println("\u25CF " + "< " + nombresOpciones[i] + " >" + " Pulsa ENTER para confirmar la opción.");
		        else
		            System.out.println("\u25CB " + nombresOpciones[i]);
		    }
		    System.out.println("Pulsa W para cambiar a la opción de arriba o S para cambiar a la opción de abajo y pulsa Enter.");

		    switch (teclaSeleccionada.toLowerCase()) // TODO: No sé si cambiarlo mejor a if-else.
		    {
		        case "w":
		            if (seleccionOpcion > 0)
		                seleccionOpcion--;
		            break;

		        case "s":
		            if (seleccionOpcion < nombresOpciones.length - 1)
		                seleccionOpcion++;
		            break;

		        case "":
		            switch (seleccionOpcion)
		            {
		                case 0:
		                    System.out.println("¡Comienzas una nueva partida!");
		                    break;

		                case 1:
		                    System.out.println("Has abierto tu PROkedex.");
		                    break;

		                case 2:
		                    System.out.println("Has exportado tu PROkedex.");
		                    break;

		                case 3:
		                    System.out.println("¿Estás seguro de que quieres salir?");
		                    break;
		            }
		            menuActivo = false;
		            break;
		    }
		}
	}
}