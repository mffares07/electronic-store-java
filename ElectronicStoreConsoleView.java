import java.util.Scanner;

public class ElectronicStoreConsoleView implements ElectronicStoreView {

    private Scanner scanner;

    public ElectronicStoreConsoleView() {
        scanner = new Scanner(System.in);
    }

    @Override
    public void update(ElectronicStore store, Cart cart, int selectedStockIndex) {
        System.out.println(store.getName());
        System.out.println("----------------------------------");
        System.out.printf("Sales: %d%n", store.getSalesCount());
        System.out.printf("Revenue: $%.2f%n", store.getRevenue());
        System.out.printf("$ / Sale: $%.2f%n", store.getAverageDollarsPerSale());

        System.out.println("Store Stock:");
        Product[] visibleProducts = store.getVisibleProducts();

        if (visibleProducts.length == 0) {
            System.out.println("(empty)");
        } else {
            for (int i = 0; i < visibleProducts.length; i++) {
                String marker = (i == selectedStockIndex) ? "-> " : "";
                System.out.println(marker + (i + 1) + ". " + visibleProducts[i]);
                System.out.println("(" + visibleProducts[i].getStockQuantity() + " in stock)");
            }
        }

        System.out.printf("Current Cart ($%.2f):%n", cart.getTotalValue());
        if (cart.isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (int i = 0; i < cart.getItemCount(); i++) {
                System.out.println((i + 1) + ". " + cart.getQuantity(i) + " x " + cart.getProduct(i));
            }
        }

        System.out.println("Most Popular Items:");
        Product[] popularProducts = store.getMostPopularProducts();
        for (int i = 0; i < popularProducts.length; i++) {
            System.out.println((i + 1) + ". " + popularProducts[i] + " (" + popularProducts[i].getSoldQuantity() + " sold)");
        }
    }

    @Override
    public void displayMenu() {
        System.out.println("Menu:");
        System.out.println("1. View Store Stock");
        System.out.println("2. Select Product");
        System.out.println("3. Add Selected Product to Cart");
        System.out.println("4. Remove Product from Cart");
        System.out.println("5. Complete Sale");
        System.out.println("6. Reset Store");
        System.out.println("7. Quit");
    }

    @Override
    public int promptMenuChoice() {
        return promptInt("Enter choice: ", 1, 7);
    }

    @Override
    public String promptString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    @Override
    public int promptInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
}