class Customer {
    String customerName;
    int cartProducts;
    static int totalProducts = 0;

    Customer(String customerName) {
        this.customerName = customerName;
        this.cartProducts = 0;
    }

    void addProducts(int count) {
        if (count > 0) {
            cartProducts += count;
            totalProducts += count;
        }
    }

    void displayCart() {
        System.out.println(customerName + " - Products in cart: " + cartProducts);
    }

    static void displayTotalProducts() {
        System.out.println("Total products in all carts: " + totalProducts);
    }
}

public class Q5_ShoppingCart {
    public static void main(String[] args) {
        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Charan");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();
        Customer.displayTotalProducts();
    }
}
