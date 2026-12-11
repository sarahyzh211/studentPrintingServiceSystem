public class ColorPricing {

    private double ratePerPage;

    public ColorPricing(double ratePerPage) {
        if (ratePerPage < 0) {
            throw new IllegalArgumentException("Rate cannot be negative.");
        }

        this.ratePerPage = ratePerPage;
    }

    public double getRatePerPage() {
        return ratePerPage;
    }

    public double calculateCost(int numberOfPages) {
    if (numberOfPages <= 0) {
        throw new IllegalArgumentException(
            "Number of pages must be greater than zero."
        );
    }

    return numberOfPages * ratePerPage;
}
}