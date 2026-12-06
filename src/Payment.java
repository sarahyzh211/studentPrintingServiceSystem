import java.time.LocalDateTime;

public class Payment {
    private String paymentId;
    private double amount;
    private LocalDateTime paymentDate;
    private String paymentMethod;
    private PaymentStatus paymentStatus;

    public Payment(String paymentId, double amount, String paymentMethod){
        this.paymentId=paymentId;
        this.amount=amount;
        this.paymentMethod=paymentMethod;
        this.paymentDate=LocalDateTime.now();
        this.paymentStatus = PaymentStatus.PENDING;
    }
    

    //Getters
    public String getPaymentId(){
        return paymentId;
    }
    public double getAmount(){
        return amount;
    }
    public LocalDateTime getPaymentDate(){
        return paymentDate;
    }
    public String getPaymentMethod(){
        return paymentMethod;
    }
    public PaymentStatus getPaymentStatus(){
        return paymentStatus;
    }

    //Setters
    public void setAmount(double amount){
        if (amount>=0){
            this.amount=amount;
        }
    }
    public void setPaymentMethod(String paymentMethod){
        if (paymentMethod != null && !paymentMethod.trim().isEmpty()){
            this.paymentMethod=paymentMethod;
        }
    }

    public void recordPayment(){
        if (amount>0){
            paymentStatus=PaymentStatus.PAID;
            paymentDate=LocalDateTime.now();
            System.out.println("Payment recorded successfully.");
        } else{
            System.out.println("Invalid payment amount.");
        }
    }

    public boolean verifyPayment(){
        return paymentStatus==PaymentStatus.PAID;
    }

    public void updatePaymentStatus(PaymentStatus paymentStatus){
        if (paymentStatus != null){
            this.paymentStatus = paymentStatus;
        }
    }

    public void displayPaymentDetails(){
        System.out.println("\n---- PAYMENT DETAILS ----");
        System.out.println("Payment ID:" + paymentId);
        System.out.println("Amount: RM"+ amount);
        System.out.println("Payment Date:" + paymentDate);
        System.out.println("Payment Method:" + paymentMethod);
        System.out.println("Payment Status:" + paymentStatus);
    }
}
