package shopmanager;

import shopmanager.model.*;

public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Nguyen Van A", "a@gmail.com");

        Product p1 = new Product("Laptop", 1500);
        Product p2 = new Product("Phone", 800);

        Order order = new Order(c1);
        order.addProduct(p1);
        order.addProduct(p2);

        System.out.println("Khach hang: " + order.getCustomer().getName());
        System.out.println("Tong tien: " + order.calculateTotal());
        System.out.println("So don hang da tao: " + Order.getOrderCount());
    }
}
