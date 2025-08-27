import java.util.*;

// Abstract Class (Abstraction)
abstract class Appliance {
    private String brand;        // Encapsulation
    private int warrantyMonths;
    private int stock;

    public Appliance(String brand, int warrantyMonths) {
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        this.stock = 0;
    }

    // Getters
    public String getBrand() { return brand; }
    public int getWarrantyMonths() { return warrantyMonths; }
    public int getStock() { return stock; }

    // Add stock
    public void addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            System.out.println(quantity + " units of " + brand + " added. Current stock: " + stock);
        } else {
            System.out.println("Invalid quantity!");
        }
    }

    // Reduce stock
    public void reduceStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
        } else {
            System.out.println("Not enough stock!");
        }
    }

    // Abstract method for selling (Polymorphism)
    public abstract void sell(int quantity, boolean extendedWarranty);

    // Display stock info
    public void displayStock() {
        System.out.println(brand + " | Warranty: " + warrantyMonths + " months | Stock: " + stock);
    }
}

// Mobile Class
class Mobile extends Appliance {
    public Mobile(String brand, int warrantyMonths) {
        super(brand, warrantyMonths);
    }

    @Override
    public void sell(int quantity, boolean extendedWarranty) {
        if (getStock() >= quantity) {
            reduceStock(quantity);
            int totalWarranty = getWarrantyMonths() + (extendedWarranty ? 12 : 0);
            System.out.println(quantity + " Mobile(s) [" + getBrand() + "] sold with warranty: " + totalWarranty + " months.");
        } else {
            System.out.println("Not enough stock for Mobile: " + getBrand());
        }
    }
}

// Laptop Class
class Laptop extends Appliance {
    public Laptop(String brand, int warrantyMonths) {
        super(brand, warrantyMonths);
    }

    @Override
    public void sell(int quantity, boolean extendedWarranty) {
        if (getStock() >= quantity) {
            reduceStock(quantity);
            int totalWarranty = getWarrantyMonths() + (extendedWarranty ? 24 : 0);
            System.out.println(quantity + " Laptop(s) [" + getBrand() + "] sold with warranty: " + totalWarranty + " months.");
        } else {
            System.out.println("Not enough stock for Laptop: " + getBrand());
        }
    }
}

// TV Class
class TV extends Appliance {
    public TV(String brand, int warrantyMonths) {
        super(brand, warrantyMonths);
    }

    @Override
    public void sell(int quantity, boolean extendedWarranty) {
        if (getStock() >= quantity) {
            reduceStock(quantity);
            int totalWarranty = getWarrantyMonths() + (extendedWarranty ? 6 : 0);
            System.out.println(quantity + " TV(s) [" + getBrand() + "] sold with warranty: " + totalWarranty + " months.");
        } else {
            System.out.println("Not enough stock for TV: " + getBrand());
        }
    }
}

// Main Program
public class InventoryTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create Appliance objects
        Mobile samsung = new Mobile("Samsung Mobile", 12);
        Laptop dell = new Laptop("Dell Laptop", 24);
        TV sony = new TV("Sony TV", 18);

        boolean running = true;
        while (running) {
            System.out.println("\n===== Electronics Appliance Inventory Tracker =====");
            System.out.println("1. Add Stock");
            System.out.println("2. Sell Item");
            System.out.println("3. View Inventory");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Select Item: 1.Mobile  2.Laptop  3.TV");
                    int itemAdd = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qtyAdd = sc.nextInt();
                    if (itemAdd == 1) samsung.addStock(qtyAdd);
                    else if (itemAdd == 2) dell.addStock(qtyAdd);
                    else if (itemAdd == 3) sony.addStock(qtyAdd);
                    else System.out.println("Invalid item!");
                    break;

                case 2:
                    System.out.println("Select Item to Sell: 1.Mobile  2.Laptop  3.TV");
                    int itemSell = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qtySell = sc.nextInt();
                    System.out.print("Extended warranty? (true/false): ");
                    boolean extWarranty = sc.nextBoolean();

                    if (itemSell == 1) samsung.sell(qtySell, extWarranty);
                    else if (itemSell == 2) dell.sell(qtySell, extWarranty);
                    else if (itemSell == 3) sony.sell(qtySell, extWarranty);
                    else System.out.println("Invalid item!");
                    break;

                case 3:
                    System.out.println("\n--- Current Inventory ---");
                    samsung.displayStock();
                    dell.displayStock();
                    sony.displayStock();
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting Inventory Tracker. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }

        sc.close();
    }
}
