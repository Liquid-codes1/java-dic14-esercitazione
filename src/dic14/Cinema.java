package dic14;

import java.util.ArrayList;

public class Cinema 
{
	private ArrayList<Integer> sinistra = new ArrayList<>();
	private ArrayList<Integer> centro = new ArrayList<>();
	private ArrayList<Integer> destra = new ArrayList<>();
	
	private int postiTotali = 300;
	private int postiResidui = postiTotali;
	private int prossimoBiglietto = 1;
	private int prossimaZona = 0; // 0 è il centro, 1 è sinistra e 2 è destra;
	
	public boolean controllaPosti(int numeroBiglietti)
	{
		System.out.println("");
		System.out.println("La richiesta d'acquisto di " + numeroBiglietti + " è stata registrata! Controllo in corso...");
		System.out.println("");

		boolean postiDisponibili;
		if (numeroBiglietti <= 0 || numeroBiglietti > postiResidui)
		{
			postiDisponibili = false;
			System.out.println("");
			System.out.println("Si prega di inserire un numero di biglietti maggiore di 0 e minore di " + postiResidui + "!");
			System.out.println("");
		} else
		{
			System.out.println("");
			System.out.println("Sono stati acquistati: " + numeroBiglietti + " biglietti!");
			System.out.println("");
			postiDisponibili = true;
		}
		return postiDisponibili;
	}
	
	public boolean controllaBiglietti(int numeroBiglietti)
	{
		boolean controllato = controllaPosti(numeroBiglietti);
		if (controllato)
		{
			System.out.println("");
			System.out.println("Assegnazione del posto a sedere in corso...");
			System.out.println("");
			for (int i = 0; i < numeroBiglietti; i++)
			{
				boolean assegnato = false;
				while (!assegnato)
				{
			if (prossimaZona == 0 && centro.size() < 100)
			{
				centro.add(prossimoBiglietto);
				assegnato = true;
			}else if (prossimaZona == 1 && sinistra.size() < 100)
			{
				sinistra.add(prossimoBiglietto);
				assegnato = true;
			}else if (prossimaZona == 2 && destra.size() < 100)
			{
				destra.add(prossimoBiglietto);
				assegnato = true;
			}
			
			if (prossimaZona == 2)
			{
				prossimaZona = 0;
			} else
			{
				prossimaZona++;
			}
			}
				prossimoBiglietto++;
				postiResidui--;
		}
			return true;
		}
		return false;
	}
	
	public void stampaRiepilogo()
	{
		System.out.println("");
		System.out.println("Stampa della situazione attuale della sala: ");
		System.out.println("");
		System.out.println("Zona sinistra: ");
		for (Integer zonaSinistra : sinistra) 
		{
			System.out.print(zonaSinistra + " ");
		}
		System.out.println("");
		System.out.println("Zona centrale: ");
		for (Integer zonaCentrale : centro) 
		{
			System.out.print(zonaCentrale + " ");
		}
		System.out.println("");
		System.out.println("Zona destra: ");
		for (Integer zonaDestra : destra) 
		{
			System.out.print(zonaDestra + " ");
		}
		System.out.println("");
		System.out.println("Sono stati assegnati: " + sinistra.size() + " posti a sinistra, " + centro.size() + " posti al centro e " + destra.size() + " posti a destra;");
		System.out.println("");
		System.out.println("Totale spettatori: " + (postiTotali - postiResidui) + " spettatori.");
	}
}
