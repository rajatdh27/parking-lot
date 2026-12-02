package Domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Receipt {
    private UUID id;
    private UUID ticketID;
    private LocalDateTime exitTime;
    private double totalFees;
    private PaymentStatus paymentStatus;

    public Receipt(UUID ticketID, double totalFees){
        this.id=UUID.randomUUID();
        this.ticketID=ticketID;
        this.totalFees=totalFees;
        this.exitTime=LocalDateTime.now();
        this.paymentStatus=PaymentStatus.PENDING;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTicketID() {
        return ticketID;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getTotalFees() {
        return totalFees;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void markAsPaid(){
        this.paymentStatus=PaymentStatus.SUCCESS;
    }

    public void markAsFailed(){
        this.paymentStatus=PaymentStatus.ERROR;
    }

    @Override
    public String toString() {
        return "Receipt{" +
                "id=" + id +
                ", ticketID=" + ticketID +
                ", exitTime=" + exitTime +
                ", totalFees=" + totalFees +
                ", paymentStatus=" + paymentStatus +
                '}';
    }
}
