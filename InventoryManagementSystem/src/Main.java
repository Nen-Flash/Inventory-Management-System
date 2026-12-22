import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryItem[] items = new InventoryItem[3];
        items[0] = new InventoryItem();
        items[0].setItemName("Sample A");
        items[0].setMaxStockCapacity(150);
        items[1] = new InventoryItem("Sample B", 40, 100);
        items[2] = new InventoryItem("Sample C", 40, 100);

        displayAll(items);

        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            printMenu();
            choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1:
                    displayAll(items);
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    InventoryItem selected = findById(items, readInt(scanner, "Enter ID: "));
                    if (selected == null) {
                        System.out.println("Object not found.");
                    } else {
                        performOperation(scanner, choice, selected);
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Display all objects");
        System.out.println("2. restock");
        System.out.println("3. sell");
        System.out.println("4. Check stockQuantity");
        System.out.println("5. Change maxStockCapacity");
        System.out.println("0. Exit");
    }

    private static void displayAll(InventoryItem[] items) {
        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }
    }

    private static InventoryItem findById(InventoryItem[] items, int searchId) {
        for (InventoryItem item : items) {
            if (item.getItemId() == searchId) {
                return item;
            }
        }
        return null;
    }

    private static void performOperation(Scanner scanner, int choice, InventoryItem item) {
        if (choice == 2) {
            printResult(item.restock(readInt(scanner, "Enter amount: ")), item);
        } else if (choice == 3) {
            printResult(item.sell(readInt(scanner, "Enter amount: ")), item);
        } else if (choice == 4) {
            System.out.println("Current stockQuantity: " + item.getStockQuantity());
        } else if (choice == 5) {
            int newLimit = readInt(scanner, "Enter new limit: ");
            item.setMaxStockCapacity(newLimit);
            // The setter returns nothing, so check whether the value was applied.
            printResult(item.getMaxStockCapacity() == newLimit, item);
        }
    }

    private static void printResult(boolean success, InventoryItem item) {
        System.out.println(success ? "Operation accepted." : "Operation rejected.");
        System.out.println(item);
    }

    // Keeps asking until the user enters a whole number.
    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Invalid input. Please enter a whole number.");
            System.out.print(prompt);
        }
        return scanner.nextInt();
    }
}
