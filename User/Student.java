import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private String studentId;
    private PrintingService service;      // "uses" / "submits request" association
    private List<PrintOrder> orders;      // this student's own orders

    public Student(String studentId, String fullName, String email, PrintingService service) {
        // inherited data set with this.method(...)
        this.setUserId(studentId);
        this.setFullName(fullName);
        this.setEmail(email);
        // Student's own fields set with this.field
        this.studentId = studentId;
        this.service = service;
        this.orders = new ArrayList<>();
    }

    public String getStudentId() { return this.studentId; }

    public List<PrintOrder> getOrders() { return this.orders; }

    /** + submitOrder(settings: PrintSettings) : PrintOrder  (as in the class diagram) */
    public PrintOrder submitOrder(PrintSettings settings) {
        return this.submitOrder(new DocumentPrintingOrder("Untitled Document", "PDF", settings));
    }

    /** Overload: submit an order already built (named document or photocopy). */
    public PrintOrder submitOrder(PrintOrder order) {
        PrintOrder submitted = this.service.submitOrder(this, order);
        this.orders.add(submitted);
        return submitted;
    }

    /** + viewOrderStatus(orderId: String) : OrderStatus */
    public OrderStatus viewOrderStatus(String orderId) {
        for (PrintOrder o : this.orders) {
            if (o.getOrderId().equalsIgnoreCase(orderId)) return o.getStatus();
        }
        return null; // not found
    }

    /** + viewPaymentRecord(orderId: String) : Payment */
    public Payment viewPaymentRecord(String orderId) {
        for (PrintOrder o : this.orders) {
            if (o.getOrderId().equalsIgnoreCase(orderId)) return this.service.getPaymentByOrder(orderId);
        }
        return null;
    }

    @Override
    public void viewProfile() {
        System.out.println("--- Student Profile ---");
        System.out.println("Student ID : " + this.studentId);
        System.out.println("Name       : " + this.getFullName());
        System.out.println("Email      : " + this.getEmail());
    }
}
