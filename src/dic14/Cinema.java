package dic14;

import java.util.ArrayList;

public class Cinema 
{
	private ArrayList<Integer> sinistra = new ArrayList<>();
	private ArrayList<Integer> centro = new ArrayList<>();
	private ArrayList<Integer> destra = new ArrayList<>();
	
	private int postiTotali;
	private int postiResidui;
	private int prossimoBiglietto = 1;
	private int prossimaZona = 0; // 0 è il centro, 1 è sinistra e 2 è destra;
	
	// ho dichiarato quello che mi serve, ora passiamo ai metodi.
	
	//------------------------------------------------------------------------
	
	// inizio ad impostarmi i motodi di ripresa che so che mi serviranno sicuramente. Dopo, per facilitarmi la lettura, mi creero setter e getter in successione
	public ArrayList<Integer> getSinistra()
	{
		return sinistra; // con questo metodo mi riprendo l'arraylist di sinistra. NON LA CREO, MA FACCIO IN MODO DI RENDERLA RICHIAMABILE
	}
	public ArrayList<Integer> getCentro()
	{
		return centro; // con questo metodo mi riprendo l'arraylist del centro. NON LA CREO, MA FACCIO IN MODO DI RENDERLA RICHIAMABILE
	}
	public ArrayList<Integer> getDestra()
	{
		return destra; // con questo metodo mi riprendo l'arraylist di destra. NON LA CREO, MA FACCIO IN MODO DI RENDERLA RICHIAMABILE
	}
	
	//---------------------------------------------------------------------
	//ora setter e getter
	
	public boolean setPostiTotali(int capienza)
	{
		if (capienza <= 0 || capienza > 1000) //imposto l'assurdo. Il record IMAX al momento è di 600 posti, stiamo sui 1000 per assurdità
		{
			System.out.println("Posti totali inseriti non validi! Si prega di inserire una capienza nei limiti indicati.");
			return false;
		}else
		{
			this.postiTotali = capienza;
			setPostiResidui(capienza); //ora che ho impostato la capienza totale, il contatore di posti residui è chiaramente lo stesso di postiTotali, dato che in questo metodo non ho ancora venduto biglietti
			return true;
		}
	}
	
	public int getPostiTotali()
	{
		return postiTotali; //vado a riprendermi quanti sono i posti. Non ha senso impostarmelo fisso a 300 altrimenti faccio più lavoro per la traccia avanzata
	}
	
	public boolean setPostiResidui(int residui)
	{
		//regola base: mai sotto lo 0 e mai maggiore di postiTotali
		if (residui < 0 || residui > getPostiTotali())//E NON SOLAMENTE "postiTotali"!!!!!!! E' UN CAMPO PRIVATE!!!! TI SERVE IL GETTER PER ACCEDERVICI!!!!!!!!
		{
			return false;
		}else // se è falso bocciamelo, altrimenti cambia il valore di postiResidui in quello che ti viene passato da int residui
		{
			this.postiResidui = residui;
			return true;
		}
	}
	
	public int getPostiResidui()
	{
		return postiResidui;
	}
	
	public void setProssimoBiglietto(int prossimoBiglietto)
	{
		if (prossimoBiglietto >= 1)
		{
			this.prossimoBiglietto = prossimoBiglietto;
		}
	}
	
	public int getProssimoBiglietto()
	{
		return prossimoBiglietto;
	}
	
	public void setProssimaZona(int prossimaZona)
	{
		if (prossimaZona >= 0 && prossimaZona <= 2) //deve essere compreso tra 0 e 2: 0 centro, 1 sinistra, 2 destra
		{
			this.prossimaZona = prossimaZona;
		}
	}
	
	public int getProssimaZona()
	{
		return prossimaZona;
	}
	
	

	
	public boolean controllaPosti(int numeroBiglietti)
	{
		System.out.println("");
		System.out.println("La richiesta d'acquisto di " + numeroBiglietti + " è stata registrata! Controllo in corso...");
		System.out.println(""); 
		//Messaggino eyecandy mentra il programma lavora

		int residuiDisponibili = getPostiResidui(); //valuta contenitore momentanea per capire quanti posti ho al momento
		
		//------------------------------ECCEZIONI----------------------------
		
		if (residuiDisponibili <= 0) //se non ho più posti residui, boccia
		{
		System.out.println("Siamo spiacenti, la sala è al completo!");
		System.out.println("");
		return false;
		}
		
		if (numeroBiglietti <= 0 || numeroBiglietti > residuiDisponibili)
			//se si vuole acquistare 0 o negativi biglietti o più biglietti di quanti posti io abbia al momento, boccia
		{
			System.out.println("");
			System.out.println("Si prega di inserire un valore tra 1 e " + residuiDisponibili + "!");
			return false;
		}
		
		// Dato che gli if non sono obbligati a nessun avvio, l'input, finchè non rientra in quelle regole, non li guarda neanchè
		
		//--------------------CORPO METODO---------------------------------
		
		System.out.println("Richiesta accettata: sono stati acquistati " + numeroBiglietti + " biglietti!");
		System.out.println("");
		return true;
	}
	
	
	
	public boolean controllaBiglietti(int numeroBiglietti)
	{
		if (!controllaPosti(numeroBiglietti)) //controlla subito!!! Se controllaPosti ti è tornato falso, NON INIZIARE NEMMENO, non ha senso!
		{
			return false;
		}
		
		//ora, per la traccia avanzata, mi viene chiesto di lavorare su una sala a capienza "infinita" (restando nel limite dell'assurdo.) e so di avere 3 zone su cui assegnare i posti. INOLTRE ho un metodo che mi calcola quanti posti ha la mia sala... Quindi prendo il risultato di quel metodo e lo divido per 3, sapendo che Java, come gli ho chiesto, mi restituisce un int "getPostiTotali()"
		
		int limitiPerZona = (int)Math.ceil(getPostiTotali()/3.0);
		System.out.println("Assegnazione posti in corso...");
		System.out.println(""); 
		//sempre l'eye candy mentre lavora il programma
		
		//ora entriamo nell'arraylist, dicendogli di fare un tick in avanti per ogni unità di numeroBiglietti che mi arriva
		
		for(int i = 0; i < numeroBiglietti; i++)
		{
			boolean bigliettoAssegnato = false;
// potrei anche farlo con un true questo booleano, ma logicamente non ha molto senso, in quanto io il biglietto non l'ho ancora assegnato. Appena lo assegno lo faccio diventare true			
			while(!bigliettoAssegnato)
			{
				int zona = getProssimaZona();
				int biglietto = getProssimoBiglietto();
				
				if (zona == 0 && getCentro().size() < limitiPerZona)
				{
					getCentro().add(biglietto);
					bigliettoAssegnato = true;
				} else if (zona == 1 && getSinistra().size() < limitiPerZona)
				{
					getSinistra().add(biglietto);
					bigliettoAssegnato = true;
				}else if (zona == 2 && getDestra().size() < limitiPerZona)
				{
					getDestra().add(biglietto);
					bigliettoAssegnato = true;
				}
//COSA STA SUCCEDENDO QUI?! Allora, *DOPO* aver assegnato il biglietto, devo dire al for di reiniziare l'assegnazione da 0, perchè le mie zone nell'arraylist hanno indice 0,1 e 2. Quindi se arrivo a due, DOPO aver già fatto l'assegnazione del biglietto, 2 mi deve diventare 0, così reinizio. ALTRIMENTI se il valore che incontro è 0 o 1, passa avanti e incrementa di 1				
				if (zona == 2)
				{
					setProssimaZona(0);
				}else
				{
					setProssimaZona(zona + 1);
				}
			}
			
			setProssimoBiglietto(getProssimoBiglietto() + 1);
			setPostiResidui(getPostiResidui() - 1);
		}
		return true;
	}
		
	
	public void stampaRiepilogo()
	{
		System.out.println("");
		System.out.println("Stampa della situazione attuale della sala: ");
		System.out.println("");
		
		
		System.out.println("Zona sinistra: ");
		for (Integer biglietto : getSinistra()) //PER OGNI (FOR EACH) ELEMENTO (BIGLIETTO) DELLA ZONA SINISTRA (GETSINISTRA): STAMPA L'ELEMENTO (BIGLIETTO)...Lo spazio dopo sennò viene tutto ammassato
		{
			System.out.print(biglietto + " ");
		}
		System.out.println("");
		
		System.out.println("Zona centrale: ");
		for (Integer biglietto : getCentro()) 
		{
			System.out.print(biglietto + " ");
		}
		System.out.println("");
		System.out.println("Zona destra: ");
		for (Integer biglietto : getDestra()) 
		{
			System.out.print(biglietto + " ");
		}
		System.out.println("");
		
		
		System.out.println("Sono stati assegnati: " + getSinistra().size() + " posti a sinistra, " + getCentro().size() + " posti al centro e " + getDestra().size() + " posti a destra;");
		System.out.println("");
		System.out.println("Totale spettatori: " + (getPostiTotali() - getPostiResidui()) + " spettatori.");
		System.out.println("");
		System.out.println("-------------------------------------------------------------------------------------------------------");
	}
}
