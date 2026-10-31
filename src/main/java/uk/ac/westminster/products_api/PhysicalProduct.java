package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product implements Discountable {
    private double weight;
    private String dimensions;
    private double discountedPrice;
    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | Weight: " + weight + " kg";

}
    //(a) no-arg constructor
    public PhysicalProduct(){
        super();
    }

    //(b) full constructor.
    public PhysicalProduct(Long id, String name, double price,
                           double weight, String dimensions) {
        super(id, name, price);
        this.weight = weight;
        this.dimensions = dimensions;
    }

    //(c)  getWeightKg() and getDimensions()
    public double getWeightKg() {
        return weight;
    }

    public String getDimensions() {
        return dimensions;
    }
    // Activity 04: Apply discount
    @Override
    public void applyDiscount(double rate) {
        double allowedRate = Math.min(rate, 0.20);

        discountedPrice = getPrice() * (1 - allowedRate);
    }

    // Return discounted price
    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

}
