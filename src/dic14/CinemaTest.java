package dic14;

import java.util.Scanner;
public class CinemaTest 
{

	public static void main(String[] args) 
	{
		Cinema mioCinema = new Cinema();
		Scanner inputNumero = new Scanner(System.in);
		
		//prima a parole, poi al codice: teoricamente potrei inserire 	semplicemente:
		//"System.out.println("Inserisci la grandezza totale della sala:");
		//int capienza = inputNumero.nextInt();
		//impostaSala = mioCinema.setPostiTotali(capienza);
		//Ma cosa succede? Se l'utente sbaglia, il programma lo rifiuta e si chiude... E così non ha senso; quindi mettiamolo dentro ad un ciclo: "la sala è impostata? no, e finchè non è impostata, stampa il messaggio di richiesta + lo scanner
		
		
		boolean impostaSala = false;
		while (!impostaSala) 
		{
			System.out.println("Inserisci la grandezza totale della sala:");
			int capienza = inputNumero.nextInt();
			impostaSala = mioCinema.setPostiTotali(capienza);
		}
		
		while (mioCinema.getPostiResidui() > 0)
		{
			System.out.println("");
			System.out.println("Benvenuto al cinema JAVITA156!");
			System.out.println("");
			System.out.println("Posti disponibili: " + mioCinema.getPostiResidui());
			System.out.println("Quanti biglietti si desidera acquistare? (inserire 0 per terminare l'inserimento");
			
			int bigliettiDesiderati = inputNumero.nextInt();
			
//come indicato nel messaggio, se l'utente inserisce 0, fermati; altrimenti, passamelo nel controllo del metodo
			
			if(bigliettiDesiderati == 0)
			{
				break;
			}
			
			if(mioCinema.controllaBiglietti(bigliettiDesiderati))
			{
				mioCinema.stampaRiepilogo();
			}
		}
		
		System.out.println("Vendita terminata: stampa del riepilogo finale: ");
		mioCinema.stampaRiepilogo();
		
		inputNumero.close();
		System.exit(0);
		

	}

}
