package cellulare;

import java.util.Scanner;

	public class CellulareTest {

	    public static void main(String[] args) {

	        Scanner input = new Scanner(System.in);
	        Cellulare c = new Cellulare();
	        int scelta;
	        
	        
	        
 
	        do {
	        	 c.display(); //menu cellulare
	        	 
	        	scelta = input.nextInt();
	            
	            switch (scelta) {

	                case 1:

	                    System.out.println("Scegli importo (5, 10, 25): ");
	                    int imp = input.nextInt();

	                    if (imp == 5 || imp == 10 || imp == 25) {
	                        c.ricarica(imp);
	                    } else {
	                        System.out.println("Importo non valido.");
	                    }

	                    break;

	                case 2:

	                    System.out.println("Inserisci tariffa (cent/min): ");
	                    double tariffa = input.nextDouble();
	                    
	                    if (tariffa>=0) {
	                    c.impostaTariffa(tariffa);
	                    } else {
	                    	System.out.println("Tariffa non valida.");
	                    }

	                    break;

	                case 3:

	                    input.nextLine();
	                    System.out.println("Numero da chiamare: ");
	                    String numero = input.nextLine();

	                    System.out.println("Durata (minuti): ");
	                    int minuti = input.nextInt();
	                    c.chiama(numero, minuti);

	                    break;

	                case 4:
	                    c.mostraCredito();
	                    break;

	                case 5:
	                    c.contatoreChiamate();
	                    break;

	                case 6:
	                    c.azzeraChiamate();
	                    break;

	                case 7:
	                    System.out.println("Il cellulare è spento.");
	                    break;

	                default:
	                    System.out.println("Scelta non valida.");
	                    
	                    
	            }

	        } while (scelta != 7);
	        
	      
	       
	        input.close();
	        System.exit(0);
	    }
	}