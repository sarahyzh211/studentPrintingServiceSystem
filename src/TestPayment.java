public class TestPayment {

    public static void main(String[] args){

        Payment payment = new Payment(
            "PAY001",
            15.50,
            "Cash"
        );

        payment.displayPaymentDetails();

        payment.recordPayment();

        if (payment.verifyPayment()){
            System.out.println("Payment verification: Successful");
        } else{
            System.out.println("Payment verification: Failed");
        }

        payment.displayPaymentDetails();
    }
    
}
