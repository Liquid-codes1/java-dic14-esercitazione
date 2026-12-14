package dic14;

import java.util.Scanner;
public class CinemaTest 
{

	public static void main(String[] args) 
	{
		Cinema mioCinema = new Cinema();
		
		Scanner inputNumero = new Scanner(System.in);
		
		System.out.println("Benvenuti al Cinema JAVITA 156, prego inserire il numero di biglietti che si desidera acquistare: ");
		System.out.println("");
		int bigliettiRichiesti = inputNumero.nextInt(); 
		boolean correttaAssegnazione =mioCinema.controllaBiglietti(bigliettiRichiesti);
		if (correttaAssegnazione)
		{
		mioCinema.stampaRiepilogo();
		}
		
		

	}

}
