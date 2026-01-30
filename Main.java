public class Main {
    public static void main(String[] args) {

        double[] prices = {25.99, 40.50, 19.99, 12.00, 35.75};

        for (int i = 0; i < prices.length; i++) {
            System.out.println("Price: $" + prices[i]);
        }

        double total = 0;
        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }

        if (total > 100) {
            total = total * 0.90;
            System.out.println("10% discount applied!");
        }

        System.out.println("Final total: $" + total);
    }
}
