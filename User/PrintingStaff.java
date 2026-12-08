import java.util.List;

public class PrintingStaff extends User {
    private String staffId;
    private PrintingService service;      // "uses" / "processes" association

    public PrintingStaff(String staffId, String fullName, String email, PrintingService service) {
        // inherited data set with this.method(...)
        this.setUserId(staffId);
        this.setFullName(fullName);
        this.setEmail(email);
        // PrintingStaff's own fields set with this.field
        this.staffId = staffId;
        this.service = service;
    }

    public String getStaffId() { return this.staffId; }

    /** + viewQueue() : List<PrintOrder>  (diagram writes PrintingOrder; the class is PrintOrder) */
    public List<PrintOrder> viewQueue() {
        return this.service.getPrintQueue().getOrders();
    }

    /** + updateOrderStatus(id: String, status: OrderStatus) : void */
    public void updateOrderStatus(String id, OrderStatus status) {
        PrintOrder order = this.service.getPrintQueue().findOrder(id);
        if (order == null) {
            System.out.println("Order " + id + " not found.");
            return;
        }
        order.updateStatus(status);
    }

    /** + verifyPayment(paymentId: String) : boolean */
    public boolean verifyPayment(String paymentId) {
        Payment p = this.service.getPaymentById(paymentId);
        return p != null && p.verifyPayment();
    }

    @Override
    public void viewProfile() {
        System.out.println("--- Printing Staff Profile ---");
        System.out.println("Staff ID : " + this.staffId);
        System.out.println("Name     : " + this.getFullName());
        System.out.println("Email    : " + this.getEmail());
    }
}
