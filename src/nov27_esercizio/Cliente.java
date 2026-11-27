package nov27_esercizio;

public class Cliente {
	
	int idCliente;
	boolean nuovoCliente;
	double totaleAcq;
	
	public void displayInfoCliente() {
		
		System.out.println("ID cliente: "+idCliente);
		System.out.println("Nuovo cliente: "+nuovoCliente);
		System.out.println("Totale acquisti del cliente "+idCliente+" è: "+totaleAcq+"€");
		
	}

}
