package temppokepro;
import java.util.Scanner;

public class MapasMundo
{
	// Variables de colores.
	final String GRIS = "\u001B[90m";
	final String VERDE = "\u001B[32m";
	final String MARRON = "\u001B[38;5;178m";
	final String BLANCO = "\u001B[0m";
	//
	
	// Variables globales de la clase.
    int jugadorPosFila = 1;
    int jugadorPosColumna = 1;    
    final char SIGUIENTE_MAPA = 'S';
    final char ANTERIOR_MAPA = 'B';    
    int indexMapaActual = 0;
    String[] frasesBienvenida = {"¡Te damos la bienvenida a Pueblo Informática!",
    							 "Estás en Bosque Grande. ¡Ten cuidado con los pokemons salvajes!",
    							 "¡Has llegado al Gimnasio Lamarr, demuestra todo lo que has aprendido!"};
    char[][][] mapas =
    {
    	{ // Mapa Pueblo Informática
    		"###############".toCharArray(),
            "#    vvv#     #".toCharArray(),
            "#    vvv# vvv #".toCharArray(),
            "# ##      vvv #".toCharArray(),
            "# ##  ###     S".toCharArray(),
            "#     # # ### #".toCharArray(),
            "#vvv      #vv #".toCharArray(),
            "#vvv ## vv#vv #".toCharArray(),
            "#    ## vv    #".toCharArray(),
            "###############".toCharArray()
    	},
    	
    	{ // Mapa Bosque Grande
    		"#################".toCharArray(),
    		"B     ###     vv#".toCharArray(),
    		"# ### ### ### vv#".toCharArray(),
    		"# #vvvvvvv#☆  vv#".toCharArray(),
    		"# #v##### ### ###".toCharArray(),
    		"#vvvv#   #vvvvvv#".toCharArray(),
    		"### # # ## ### ##".toCharArray(),
    		"#vv    #      # #".toCharArray(),
    		"#vv ##   ##     #".toCharArray(),
    		"##############⚐S⚐".toCharArray()
    	},
    	
    	{ // Mapa Gimnasio
    		"#################".toCharArray(),
    		"#         #######".toCharArray(),
    		"#####     #######".toCharArray(),
    		"#####☺    #######".toCharArray(),
    		"#######     #####".toCharArray(),
    		"#######    ☻#####".toCharArray(),
    		"#####     #######".toCharArray(),
    		"#####☺    #######".toCharArray(),
    		"#######   #######".toCharArray(),
    		"######⚐BBB⚐######".toCharArray()
    	}
    };
    
    char[][] mundoActual = mapas[indexMapaActual];
    //
    
    /**
     * Método que dibuja el mapa en pantalla y añade al jugador en la posición (1,1).
     * @param emojiJugador
     */
    public void imprimirMapa(String emojiJugador)
    {
        for (int i = 0; i < mundoActual.length; i++)
        {
            for (int j = 0; j < mundoActual[i].length; j++)
            {
                if (i == jugadorPosFila && j == jugadorPosColumna)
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
    
    public void cambiarMapa()
    {
    	char salida = mundoActual[jugadorPosFila][jugadorPosColumna];

        if (salida == ANTERIOR_MAPA && indexMapaActual > 0)
        {
        	indexMapaActual--;
            mundoActual = mapas[indexMapaActual];
            mostrarFraseBienvenida();

            jugadorPosFila = 1;
            jugadorPosColumna = 1;
        }
        else if (salida == SIGUIENTE_MAPA && indexMapaActual < mapas.length - 1)
        {
        	indexMapaActual++;
            mundoActual = mapas[indexMapaActual];
            mostrarFraseBienvenida();

            jugadorPosFila = 1;
            jugadorPosColumna = 1;
        }
	}
    
    public void mostrarFraseBienvenida()
    {
    	System.out.println("\n" + frasesBienvenida[indexMapaActual]);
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
            if (mundoActual[jugadorPosFila - 1][jugadorPosColumna] != '#')
                jugadorPosFila--;
        }
        else if (direccion == 's')
        {
            if (mundoActual[jugadorPosFila + 1][jugadorPosColumna] != '#')
                jugadorPosFila++;
        }
        else if (direccion == 'a')
        {
            if (mundoActual[jugadorPosFila][jugadorPosColumna - 1] != '#')
                jugadorPosColumna--;
        }
        else if (direccion == 'd')
        {
            if (mundoActual[jugadorPosFila][jugadorPosColumna + 1] != '#')
                jugadorPosColumna++;
        }
    }
    
    /**
     * Método que se encarga de gestionar la lógica de movimiento del jugador por el mapa con las teclas W, A, S, D.
     * @param emojiJugador
     */
    public void moverJugador(String emojiJugador) // TODO: 
    {
    	mostrarFraseBienvenida();
    	System.out.println("Utiliza W, A, S, D para moverte.\n");
    	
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
                cambiarMapa();
                imprimirMapa(emojiJugador);
            }
            else
            	System.out.println("Tecla inválida. Recuerda: utiliza W, A, S, D para moverte.");
        }
    }
    
    public void barraCarga()
    {
    	System.out.print("Cargando...\n");
    	
    	for (int i = 0; i < 25; i++)
	    {
	        System.out.print("-");

	        try
	        {
	            Thread.sleep(70);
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