package dic14;

import java.util.ArrayList;
import java.util.Scanner;

public class CinemaBase 
{
	private int spettatoriTotali;
	public int sala = 300;
	public int tick = 0;
	
	public ArrayList<Integer> centro = new ArrayList<>();
	public ArrayList<Integer> sinistra = new ArrayList<>();
	public ArrayList<Integer> destra = new ArrayList<>();
	Scanner input = new Scanner(System.in);
	
	public void setSpettatori(int spettatoriTotali)
	{
		boolean sbagliato = true;
		
		do
		{
			if(spettatoriTotali <= 0 || spettatoriTotali > sala)
			{
				System.out.println("Si prega di inserire un valore valido! (maggiore di 0 e minore o uguale alla grandezza della sala)");
				System.out.println("Inserire un nuovo valore: ");
				spettatoriTotali = input.nextInt();
			}else
			{
				this.spettatoriTotali = spettatoriTotali;
				sbagliato = false;
			}
		}while(sbagliato);
	}
	
	public int getSpettatori()
	{
		return spettatoriTotali;
	}
	
	
	public void assegnaPosti()
	{
		int zona = sala/3;
		for(int i=0; i<getSpettatori();i++)
		{
			if(tick == 0 && centro.size() < zona)
			{
				centro.add(i+1);
			}else if(tick == 1 && sinistra.size() < zona)
			{
				sinistra.add(i+1);
			}else if(tick == 2 && destra.size() < zona)
			{
				destra.add(i+1);
			}
			
			if(tick == 2)
			{
				tick = 0;
			}else
			{
				tick = tick + 1;
			}
		}
	}
	
	public void stampaPosti()
	{
		System.out.println("Assegnazione dei posti effettuata!");
		System.out.println("");
		System.out.println("Stampa del resoconto in corso...");
		
		System.out.println("Zona Sinistra: ");
		for (Integer biglietto : sinistra) 
		{
			System.out.print(biglietto + " ");
		}
		System.out.println("");
		
		System.out.println("Zona Centrale: ");
		for (Integer biglietto : centro) 
		{
			System.out.print(biglietto + " ");
		}
		System.out.println("");
		
		System.out.println("Zona Destra: ");
		for (Integer biglietto : destra) 
		{
			System.out.print(biglietto + " ");
		}
		System.out.println("");
		
		
		System.out.println("Sono stati assegnati: " + sinistra.size() + " posti a sinistra, " + centro.size() + " posti al centro e " + destra.size() + " posti a destra;");
		System.out.println("");
		System.out.println("Totale spettatori: " + getSpettatori() +  " spettatori.");
		System.out.println("");
	}
}
