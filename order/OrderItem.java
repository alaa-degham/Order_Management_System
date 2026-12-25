package order;

public class OrderItem {
    private final Product product;
    private int quantity;
    public OrderItem(Product product, int quantity) {
        if(product ==null )
            throw new IllegalArgumentException("product must not be null");
        if(quantity<1 || quantity>50)
            throw new IllegalArgumentException("must be between 1 and 50");
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }
    public void increaseQuantity(int extra){
        if(extra <1 || quantity+extra>50)
            throw new IllegalArgumentException("extra must be at least 1, and total quality must not be exceed 50");
        quantity+=extra;
    }
}
