public class PrintingService {

    public static final double DEFAULT_BW_RATE = 0.10;
    public static final double DEFAULT_COLOR_RATE = 0.50;

    private final PrintQueue printQueue;
    private PrintPricingStrategy pricingStrategy;

    // Current rates. New pricing objects are always built from these.
    private double bwRate;
    private double colorRate;

    // true  = a custom strategy was set with setPricingStrategy()
    // false = service picks B&W / Colour automatically using current rates
    private boolean manualStrategy = false;

    // Payment has no orderId, so we keep separate maps for lookup
    private final Map<String, Payment> paymentsById = new HashMap<>();
    private final Map<String, Payment> paymentsByOrderId = new HashMap<>();

    public PrintingService(PrintQueue printQueue) {
        this(printQueue, DEFAULT_BW_RATE, DEFAULT_COLOR_RATE);
    }

    public PrintingService(PrintQueue printQueue, double bwRate, double colorRate) {
        if (printQueue == null) {
            throw new IllegalArgumentException("Print queue cannot be null.");
        }
        validateRate(bwRate);
        validateRate(colorRate);

        this.printQueue = printQueue;
        this.bwRate = bwRate;
        this.colorRate = colorRate;
        this.pricingStrategy = new BlackWhitePricing(bwRate); // default strategy
    }

    // ---------- Order handling ----------

    /**
     * Submits a student's order: calculates the cost, sets the order
     * status and adds the order to the queue.
     */
    public PrintOrder submitOrder(Student student, PrintOrder order) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (order == null || order.getSettings() == null) {
            throw new IllegalArgumentException("Order and its print settings are required.");
        }

        double cost = calculateCost(order.getSettings());

        order.setTotalAmount(cost);
        order.updateStatus(OrderStatus.SUBMITTED);
        printQueue.enqueue(order);   // PrintQueue uses enqueue()

        return order;
    }

    /**
     * Calculates cost. In automatic mode the strategy is rebuilt from the
     * current rates every time, so updated rates are always used.
     */
    public double calculateCost(PrintSettings settings) {
        if (settings == null) {
            throw new IllegalArgumentException("Print settings cannot be null.");
        }
        if (!manualStrategy) {
            selectStrategyFor(settings);
        }
        return pricingStrategy.calculateCost(settings);
    }

    /** Uses a custom pricing strategy until useAutomaticPricing() is called. */
    public void setPricingStrategy(PrintPricingStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Pricing strategy cannot be null.");
        }
        this.pricingStrategy = strategy;
        this.manualStrategy = true;
    }

    /** Goes back to automatic B&W / Colour selection using the current rates. */
    public void useAutomaticPricing() {
        this.manualStrategy = false;
        this.pricingStrategy = new BlackWhitePricing(bwRate);
    }

    /** Picks BlackWhitePricing or ColorPricing using the current rates. */
    private void selectStrategyFor(PrintSettings settings) {
        if (settings.getColorMode() == ColorMode.COLOR) {
            pricingStrategy = new ColorPricing(colorRate);
        } else {
            pricingStrategy = new BlackWhitePricing(bwRate);
        }
    }

    // ---------- Payment management ----------

    /** Records a payment for an order and stores it for later lookup. */
    public void recordPaymentRecord(PrintOrder order, Payment payment) {
        if (order == null || payment == null) {
            throw new IllegalArgumentException("Order and payment cannot be null.");
        }
        payment.recordPayment();
        paymentsById.put(payment.getPaymentId(), payment);
        paymentsByOrderId.put(order.getOrderId(), payment);
    }

    /** Finds a payment using its payment ID. Returns null if not found. */
    public Payment getPaymentById(String paymentId) {
        return paymentsById.get(paymentId);
    }

    /** Finds the payment that belongs to an order. Returns null if not found. */
    public Payment getPaymentByOrder(String orderId) {
        return paymentsByOrderId.get(orderId);
    }

    public List<Payment> getPaymentRecords() {
        return Collections.unmodifiableList(new ArrayList<>(paymentsById.values()));
    }

    // ---------- Rates & getters ----------

    public double getBwRate() {
        return bwRate;
    }

    public void setBwRate(double bwRate) {
        validateRate(bwRate);
        this.bwRate = bwRate;
        refreshAutomaticStrategy();
    }

    public double getColorRate() {
        return colorRate;
    }

    public void setColorRate(double colorRate) {
        validateRate(colorRate);
        this.colorRate = colorRate;
        refreshAutomaticStrategy();
    }

    /** Keeps getPricingStrategy() in sync with new rates (automatic mode only). */
    private void refreshAutomaticStrategy() {
        if (manualStrategy) {
            return;
        }
        if (pricingStrategy instanceof ColorPricing) {
            pricingStrategy = new ColorPricing(colorRate);
        } else {
            pricingStrategy = new BlackWhitePricing(bwRate);
        }
    }

    public PrintQueue getPrintQueue() {
        return printQueue;
    }

    public PrintPricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }

    private void validateRate(double rate) {
        if (rate < 0) {
            throw new IllegalArgumentException("Rate cannot be negative.");
        }
    }
}