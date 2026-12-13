package temppokepro;
import java.util.Scanner;

public class MapasMundo
{
	// Variables globales de la clase.
    int jugadorPosFila = 1;
    int jugadorPosColumna = 1;
    char[][] mundo =
    {
        "###############".toCharArray(),
        "#    vvv#     #".toCharArray(),
        "#    vvv# vvv #".toCharArray(),
        "# ##      vvv #".toCharArray(),
        "# ##  ###      ".toCharArray(),
        "#     # # ### #".toCharArray(),
        "#vvv      #vv #".toCharArray(),
        "#vvv ## vv#vv #".toCharArray(),
        "#    ## vv    #".toCharArray(),
        "###############".toCharArray()
    };
    //
    
    /**
     * Método que dibuja el mapa en pantalla y añade al jugador en la posición (1,1).
     * @param emojiJugador
     */
    public void imprimirMapa(String emojiJugador)
    {
        for (int i = 0; i < mundo.length; i++)
        {
            for (int j = 0; j < mundo[i].length; j++)
            {
                if (i == jugadorPosFila && j == jugadorPosColumna)
                    System.out.print(emojiJugador);
                else
                    System.out.print(mundo[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * Método que gestiona la lógica interna de movimiento entre las filas y columnas del array.
     * @param direccion Tecla que introduce el jugador para moverse (W,A,S,D).
     */
    public void getTeclaMovimiento(char direccion)
    {
        direccion = Character.toLowerCase(direccion);

        if (direccion == 'w')
        {
            if (mundo[jugadorPosFila - 1][jugadorPosColumna] != '#')
                jugadorPosFila--;
        }
        else if (direccion == 's')
        {
            if (mundo[jugadorPosFila + 1][jugadorPosColumna] != '#')
                jugadorPosFila++;
        }
        else if (direccion == 'a')
        {
            if (mundo[jugadorPosFila][jugadorPosColumna - 1] != '#')
                jugadorPosColumna--;
        }
        else if (direccion == 'd')
        {
            if (mundo[jugadorPosFila][jugadorPosColumna + 1] != '#')
                jugadorPosColumna++;
        }
    }
    
    /**
     * Método que se encarga de gestionar la lógica de movimiento del jugador por el mapa con las teclas W, A, S, D.
     * @param emojiJugador
     */
    public void moverJugador(String emojiJugador)
    {
    	System.out.println("Bienvenido a Pueblo Informática 🏠");
    	System.out.println("Utiliza W, A, S, D para moverte.");
    	
        Scanner teclado = new Scanner(System.in);
        String direccion;
        
        imprimirMapa(emojiJugador);
        
        while (true)
        {
            direccion = teclado.nextLine();
            
            if (direccion.isEmpty())
                continue;
            
            char tecla = Character.toLowerCase(direccion.charAt(0));

            if (tecla == 'w' || tecla == 'a' || tecla == 's' || tecla == 'd')
            {
                getTeclaMovimiento(tecla);
                imprimirMapa(emojiJugador);
            }
            else
            	System.out.println("Tecla inválida. Recuerda: utiliza W, A, S, D para moverte.");
        }
    }
}