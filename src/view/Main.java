package view;

import model.Invoice;
import model.InvoiceFormatter;
import model.Item;
import model.SendInvoiceEmail;

public class Main {
    public static void main(String[] args) {
        
        Invoice invoice = new Invoice("Emerson Carvalho");
        invoice.addItem(new Item("Produto A", 2, 50));
        invoice.addItem(new Item("Produto B", 3, 30));
        
        InvoiceFormatter invoiceFormatter = new InvoiceFormatter();
        invoiceFormatter.setInvoice(invoice);
        SendInvoiceEmail notification = new SendInvoiceEmail();
        notification.sendByEmail("emerson@email.com");
    }
}
