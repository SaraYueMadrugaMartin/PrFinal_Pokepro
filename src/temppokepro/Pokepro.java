package temppokepro;

public class Pokepro
{
	String name;
	String emoji;
	String type;
	int	   number;
	boolean descubierto;
	
	public Pokepro (String name, String emoji, String type, int number, boolean descubierto)
	{
		this.name = name;
		this.emoji = emoji;
		this.type = type;
		this.number = number;
		this.descubierto = descubierto;
	}
	
	public Pokepro ()
	{
		this.name = "Unknown";
		this.emoji = "Unknown";
		this.type = "Unknown";
		this.number = -1;
		this.descubierto = false;
	}
}