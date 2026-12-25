package order;

public abstract class Product {
    private final String id;
    private String name;
    private double basePrice;
    public Product(String id , String name , double basePrice){
        if(id==null||id.isBlank())
            throw new IllegalArgumentException("id must not be null or blank");
        if(name ==null || name.isBlank())
            throw new IllegalArgumentException("name must not be null or blank");
        if(basePrice<=0)
            throw new IllegalArgumentException("basePrice must be greater than zero");
        this.id=id;
        this.name=name;
        this.basePrice=basePrice;
    }
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }
    protected void validateQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
    }

    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();

    @Override
    public String toString() {
        return "product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", basePrice=" + basePrice +
                '}';
    }
}
