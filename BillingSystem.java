import java.util.Scanner;

public class BillingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Constant value for number of products
        final int PRODUCT_COUNT = 5;

        // Arrays to store product names and prices
        String[] productNames = new String[PRODUCT_COUNT];
        int[] prices = new int[PRODUCT_COUNT];

        int total = 0;
        float discount = 0;
        float finalAmount;

        int maxPriceIndex = 0;
        int minPriceIndex = 0;

        // Welcome Section
        System.out.println("========================================");
        System.out.println("        WELCOME TO BILLING SYSTEM       ");
        System.out.println("========================================");

        System.out.println("\nEnter details of " + PRODUCT_COUNT + " products:");

        // ===== INPUT SECTION =====
        for (int i = 0; i < PRODUCT_COUNT; i++) {

            System.out.println("\nProduct " + (i + 1));

            System.out.print("Enter Product Name: ");
            productNames[i] = sc.next();

            System.out.print("Enter Price of " + productNames[i] + ": ");
            prices[i] = sc.nextInt();

            total += prices[i];
        }

        // ===== FIND MAX & MIN PRICE =====
        for (int i = 0; i < PRODUCT_COUNT; i++) {

            if (prices[i] > prices[maxPriceIndex]) {
                maxPriceIndex = i;
            }

            if (prices[i] < prices[minPriceIndex]) {
                minPriceIndex = i;
            }
        }

        // ===== DISCOUNT CALCULATION =====
        if (total > 5000) {
            discount = total * 0.10f;

        } else if (total > 3000) {
            discount = total * 0.05f;
        }

        finalAmount = total - discount;

        // ===== OUTPUT SECTION =====
        System.out.println("\n============= BILL SUMMARY =============");
        System.out.println("Total Bill: " + total);
        System.out.println("offered Discount: " + (discount > 0 ? (discount / total * 100) + "%" : "No Discount"));
        System.out.println("Discount Given: " + discount);
        System.out.println("Most Expensive Product: "
                + productNames[maxPriceIndex]
                + " (Price: " + prices[maxPriceIndex] + ")");
        System.out.println("Least Expensive Product: "
                + productNames[minPriceIndex]
                + " (Price: " + prices[minPriceIndex] + ")");
        System.out.printf("Final Payable Amount: %.2f\n", finalAmount);
        System.out.println("Number of products purchased: " + PRODUCT_COUNT);
        System.out.println("========================================");
        System.out.println("Thank you for shopping with us!");

        sc.close();
    }
}
