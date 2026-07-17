package cellulare;

public class Cellulare {

    private double creditoDisponibile;
    private int chiamateEffettuate;
    private double tariffa; 

    // ricarica
    public void ricarica(double importo) {
        creditoDisponibile = creditoDisponibile + importo;
        System.out.println("SMS: ricarica di " + importo + "€ effettuata con successo.");
    }

    // imposta tariffa
    public void impostaTariffa(double tariffa) {
        this.tariffa = tariffa;
        System.out.println("SMS: tariffa a " + tariffa + " cent/min.");
    }

    // chiama
    public void chiama(String numero, int minuti) {

        if (creditoDisponibile <= 0 || tariffa <= 0) {
            System.out.println("SMS: impossibile effettuare la chiamata.");
            return;
        }
       
        double costo = (tariffa * minuti) / 100;

        chiamateEffettuate++;

        System.out.println("Chiama numero: " + numero);

      if (creditoDisponibile >= costo) {
            creditoDisponibile = creditoDisponibile - costo;

            System.out.println("Chiamata terminata.");
            System.out.println("Costo: " + costo + "€");
        } else {
            System.out.println("SMS: credito insufficiente. Interrompi chiamata.");
            creditoDisponibile = 0;
        }
    }
    
    //credito
    public void mostraCredito() {
        System.out.println("Credito disponibile: " + creditoDisponibile + "€");
    }
    
    // contatore chiamate
    public void contatoreChiamate() {
        System.out.println("Chiamate effettuate: " + chiamateEffettuate);
    }

    //azzera chiamate
    public void azzeraChiamate() {
        chiamateEffettuate = 0;
        System.out.println("SMS: contatore chiamate azzerato.");
    }
    
    //MENU CELLULARE
    public void display() {
    	System.out.println("\n MENU CELLULARE: ");
        System.out.println("1. Ricarica");
        System.out.println("2. Imposta tariffa");
        System.out.println("3. Chiama");
        System.out.println("4. Credito");
        System.out.println("5. Contatore chiamate");
        System.out.println("6. Azzera chiamate");
        System.out.println("7. Spegni.");
    }
}