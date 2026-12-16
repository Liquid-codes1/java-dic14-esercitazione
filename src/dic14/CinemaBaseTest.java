package dic14;

import java.util.Scanner;

public class CinemaBaseTest 
{

	public static void main(String[] args) 
	{
		CinemaBase mioCinema = new CinemaBase();
		Scanner input = new Scanner(System.in);
		
		System.out.println("Benvenuti al Cinema JAVITA156!");
		System.out.println("Si prega di inserire il numero di biglietti che si desidera acquistare: ");
		int biglietti = input.nextInt();
		mioCinema.setSpettatori(biglietti);
		mioCinema.assegnaPosti();
		mioCinema.stampaPosti();
		input.close();
		System.exit(0);
	}

}
