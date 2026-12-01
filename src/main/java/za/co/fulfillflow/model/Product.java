package za.co.fulfillflow.model;

public class Product {
    private String name;
    private double amount;
    private int quantity;

    public Product(String name, double amount, int quantity){
        this.name = name;
        this.amount = amount;
        this.quantity = quantity;

    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public int getQuantity() {
        return quantity;
    }
}
