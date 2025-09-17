package shopmanager.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int orderCount = 0;   
    private Customer customer;
    private List<Product> products;

    public Order(Customer customer) {
        this.customer = customer;
        this.products = new ArrayList<>();
        orderCount++; 
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    
    public double calculateTotal() {
        double sum = 0;
        for (Product p : products) {
            sum += p.getPrice();
        }
        return sum;
    }

    
    public Customer getCustomer() { return customer; }
    public List<Product> getProducts() { return products; }
    public static int getOrderCount() { return orderCount; }
}
