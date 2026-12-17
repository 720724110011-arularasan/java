class Consumer {
    int consumerNumber;
    double units;
    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    void displayBill() {
        System.out.println("Consumer: " + consumerNumber + ", Units: " + units
                + ", Bill: Rs." + calculateBill(units));
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }
}

public class Q6_ElectricityBilling {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(501, 100);
        Consumer c2 = new Consumer(502, 200);

        System.out.println("Initial rate: Rs." + Consumer.pricePerUnit);
        c1.displayBill();
        c2.displayBill();

        Consumer.pricePerUnit = 6.25;
        System.out.println("\\nRevised rate: Rs." + Consumer.pricePerUnit);
        c1.displayBill();
        c2.displayBill();
        System.out.println("Bill for 150 units: Rs." + Consumer.calculateBill(150));
    }
}
