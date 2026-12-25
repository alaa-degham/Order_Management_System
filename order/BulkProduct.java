package order;

public class BulkProduct extends Product {
    private double bulkThreshold;
    private double discountPercent;


    public BulkProduct(String id, String name, double basePrice, double bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        if(bulkThreshold<2)
            throw new IllegalArgumentException("bulkThreshold must be ast least 2");
        if(discountPercent<=0||discountPercent>50)
            throw new IllegalArgumentException("discountPercent must be greater than 0 and at most 50");
        this.bulkThreshold = bulkThreshold;
        this.discountPercent = discountPercent;
    }

    public double getBulkThreshold() {
        return bulkThreshold;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity( quantity);
        double total= getBasePrice()*quantity;
        if(quantity >=bulkThreshold)
            total-=total*(discountPercent/100.0);
        return total;
    }

    @Override
    public String getPricingNote() {
        return (int) discountPercent + "% off when buying " + (int) bulkThreshold + " or more";
    }
}
