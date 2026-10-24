package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product {
    private double weight;
    private String dimensions;


    //(a) no-arg constructor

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
}
