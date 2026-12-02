package Domain;

import java.util.UUID;

public class Payment {
    private UUID id;
    private UUID ticketID;
    private double amount;
    private PaymentGateway paymentGateway;
    private PaymentStatus paymentStatus;

    public Payment(UUID ticketID, double amount){
        this.id=UUID.randomUUID();
        this.ticketID=ticketID;
        this.amount=amount;
        this.paymentGateway=PaymentGateway.UPI;
        this.paymentStatus=PaymentStatus.PENDING;
    }

    public void markAsPaid(){
        this.paymentStatus=PaymentStatus.SUCCESS;
    }

    public void markAsFailed(){
        this.paymentStatus=PaymentStatus.SUCCESS;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTicketID() {
        return ticketID;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentGateway getPaymentGateway() {
        return paymentGateway;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", ticketID=" + ticketID +
                ", amount=" + amount +
                ", paymentGateway=" + paymentGateway +
                ", paymentStatus=" + paymentStatus +
                '}';
    }
}
