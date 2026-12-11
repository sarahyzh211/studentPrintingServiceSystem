public class BlackWhitePricing implements PrintPricingStrategy {

    private static final double DEFAULT_RATE_PER_PAGE = 0.10;

    private double ratePerPage;

    public BlackWhitePricing() {
        this(DEFAULT_RATE_PER_PAGE);
    }

    public BlackWhitePricing(double ratePerPage) {
        setRatePerPage(ratePerPage);
    }

    public double getRatePerPage() {
        return ratePerPage;
    }

    public void setRatePerPage(double ratePerPage) {
        if (ratePerPage < 0) {
            throw new IllegalArgumentException("Rate per page cannot be negative.");
        }
        this.ratePerPage = ratePerPage;
    }

    /** Required by PrintPricingStrategy (Phase 1 class diagram). */
    @Override
    public double calculateCost(PrintSettings settings) {
        if (settings == null) {
            throw new IllegalArgumentException("Print settings cannot be null.");
        }

        int pages = settings.getPageCount();
        int copies = settings.getCopies();

        double baseCost = ratePerPage * pages * copies;
        baseCost *= getPaperSizeMultiplier(settings.getPaperSize());

        double discount = baseCost * getBulkDiscountRate(copies);
        return roundToTwoDecimals(baseCost - discount);
    }

    /** Simple overload kept for older code: plain cost for N pages (A4, 1 copy). */
    public double calculateCost(int numberOfPages) {
        if (numberOfPages < 0) {
            throw new IllegalArgumentException("Number of pages cannot be negative.");
        }
        return roundToTwoDecimals(ratePerPage * numberOfPages);
    }
}