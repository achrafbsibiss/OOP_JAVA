package xtn.exercice.order.Exercice2.EmployesTypes;
import java.util.Date;
import java.util.UUID
/**
 * @author macbook
 **/
public class Invoice {
    private UUID id;
    private Date dateInvoicee;
    private double amount;
    private double bonuce;

    public Invoice(Date dateInvoicee, double amount, double bonuce) {
        this.id = UUID.randomUUID();
        this.dateInvoicee = dateInvoicee;
        this.amount = amount;
        this.bonuce = bonuce;
    }

    public Date getDateInvoicee() {
        return dateInvoicee;
    }

    public void setDateInvoicee(Date dateInvoicee) {
        this.dateInvoicee = dateInvoicee;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getBonuce() {
        return bonuce;
    }

    public void setBonuce(double bonuce) {
        this.bonuce = bonuce;
    }


    public String toString(){
        return "Invoice ID: " + id
                            + "    this the date for thee invoice: "
                            + dateInvoicee
                            + "\n this salary  : " + amount
                            + "     this the prime " +  bonuce;
    }


}
