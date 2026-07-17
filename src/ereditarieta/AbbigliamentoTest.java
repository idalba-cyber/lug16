package ereditarieta;

import java.util.Scanner;

public class AbbigliamentoTest {

	public static void main(String[] args) {
		Scanner inputTesti = new Scanner(System.in);
		Scanner inputNumeri = new Scanner(System.in);
		boolean ancora = true;
		char scelta;
		double prezzoTotale = 0.0;
		
		do {
			System.out.print("Vuoi acquistare camicie (C) o pantaloni (P)?: ");
			scelta=inputTesti.nextLine().toUpperCase().charAt(0);
			
			switch(scelta) {
			case 'C': Camicia miaCamicia = new Camicia();
			System.out.println("Inserisci l'ID della camicia (4 cifre): ");
			miaCamicia.setID(inputNumeri.nextInt()); 
			
			System.out.println("Inserisci la descrizione (tra 8 e 20 caratteri): ");
			miaCamicia.setDescrizione(inputTesti.nextLine());
			
			System.out.println("Inserisci il codice colore (R=red; G=green, B=blue, W=white): ");
			miaCamicia.setCodiceColore(inputTesti.nextLine().toUpperCase().charAt(0));
			
			System.out.println("Inserisci lo stile (E=elegante o S:sportivo): ");
			miaCamicia.setStile(inputTesti.nextLine().toUpperCase().charAt(0));//chatAt prende solo il primo carattere
			
			System.out.println("Inserisci il prezzo unitario (tra 10,0 e 100,0 euro): ");
			miaCamicia.setPrezzo(inputNumeri.nextDouble());

			System.out.println("Inserisci la quantità di camicie disponibili (almeno 1): ");
			miaCamicia.setDisponibili(inputNumeri.nextInt());
			
			System.out.println("Inserisci la quantità di camicie acquistate (almeno 1 e al max " + miaCamicia.getDisponibili() + " )");
			miaCamicia.setAcquistate(inputNumeri.nextInt());
			
			miaCamicia.display();
			prezzoTotale += miaCamicia.getPrezzo()*miaCamicia.getAcquistate();//aggiungo il costo delle camicie al Totale
			break;
			
			
			case 'P': Pantaloni mieiPantaloni = new Pantaloni();
			System.out.println("Inserisci l'ID dei pantaloni (4 cifre): ");
			mieiPantaloni.setID(inputNumeri.nextInt()); 
			
			System.out.println("Inserisci la descrizione (tra 8 e 20 caratteri): ");
			mieiPantaloni.setDescrizione(inputTesti.nextLine());
			
			System.out.println("Inserisci il codice colore (J=jeans; P=pink, B=black): ");
			mieiPantaloni.setCodiceColore(inputTesti.nextLine().toUpperCase().charAt(0));
			
			System.out.println("Inserisci il genere (U=uomo D=donna): ");
			mieiPantaloni.setGenere(inputTesti.nextLine().toUpperCase().charAt(0));//chatAt prende solo il primo carattere
			
			System.out.println("Inserisci il prezzo unitario (tra 10,0 e 100,0 euro): ");
			mieiPantaloni.setPrezzo(inputNumeri.nextDouble());

			System.out.println("Inserisci la quantità di pantaloni disponibili (almeno 1): ");
			mieiPantaloni.setDisponibili(inputNumeri.nextInt());
			
			System.out.println("Inserisci la quantità di pantaloni acquistati (almeno 1 e al max " + mieiPantaloni.getDisponibili() + " )");
			mieiPantaloni.setAcquistate(inputNumeri.nextInt());
			
			mieiPantaloni.display();
			prezzoTotale += mieiPantaloni.getPrezzo()*mieiPantaloni.getAcquistate();
			break;
			
			default:
				System.out.println("Immissione errata!");
		}
		
				System.out.println("Vuoi effettuare altri acquisti? (S/N)");
				scelta = inputTesti.nextLine().toUpperCase().charAt(0);
				
				if(scelta == 'N') {
					ancora = false; //esco dal do/while
				}
	} while(ancora);
		
		System.out.println("Spesa complessiva: " + prezzoTotale + "euro");
		inputTesti.close();
		inputNumeri.close();
		System.exit(0); 
 }
}
