class Product {
    int productId;
    String name;
    double price;
    static double taxPercentage;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory system loaded. Initial tax: " + taxPercentage + "%");
    }

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return calculateFinalPrice(price);
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void display() {
        System.out.println("ID: " + productId + ", Name: " + name + ", Price: Rs." + price
                + ", Final price: Rs." + finalPrice());
    }
}

public class Q10_ProductInventory {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Laptop", 50000);
        Product p2 = new Product(2, "Mouse", 500);

        System.out.println("\\nBefore tax revision:");
        p1.display();
        p2.display();

        Product.taxPercentage = 12.0;
        System.out.println("\\nAfter tax revision (" + Product.taxPercentage + "%):");
        p1.display();
        p2.display();
        System.out.println("Final price for Rs.1000: Rs." + Product.calculateFinalPrice(1000));
    }
}
