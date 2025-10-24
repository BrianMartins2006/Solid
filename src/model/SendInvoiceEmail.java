package model;

public class SendInvoiceEmail {
	private InvoiceFormatter invoice;
	
	public void sendByEmail(String email) {
        String formattedInvoice = invoice.formatInvoice();
        
        System.out.println("Sending invoice to " + email + ":\n" + formattedInvoice);
    }
}
