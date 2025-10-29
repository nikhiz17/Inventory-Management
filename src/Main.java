import java.util.*;
import model.Inventory;
import dao.InventoryDAO;
import service.AuthService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryDAO dao = new InventoryDAO();

        System.out.print("Enter username: ");
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        if (!AuthService.login(user, pass)) {
            System.out.println("Access Denied!");
            return;
        }

        while (true) {
            System.out.println("\n=== Inventory Management ===");
            System.out.println("1. Add Item");
            System.out.println("2. Update Item");
            System.out.println("3. Delete Item");
            System.out.println("4. View All Items");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Product Name: "); String name = sc.nextLine();
                    System.out.print("SKU: "); String sku = sc.nextLine();
                    System.out.print("Category: "); String category = sc.nextLine();
                    System.out.print("Quantity: "); int qty = sc.nextInt(); sc.nextLine();
                    System.out.print("Supplier: "); String supplier = sc.nextLine();
                    System.out.print("Price: "); double price = sc.nextDouble(); sc.nextLine();
                    System.out.print("Location: "); String loc = sc.nextLine();

                    Inventory item = new Inventory(name, sku, category, qty, supplier, price, loc);
                    System.out.println(dao.addInventory(item) ? "Item added!" : "Error adding item.");
                }

                case 2 -> {
                    System.out.print("Enter SKU to update: "); String sku = sc.nextLine();
                    System.out.print("New Product Name: "); String name = sc.nextLine();
                    System.out.print("New Category: "); String cat = sc.nextLine();
                    System.out.print("New Quantity: "); int qty = sc.nextInt(); sc.nextLine();
                    System.out.print("New Supplier: "); String sup = sc.nextLine();
                    System.out.print("New Price: "); double pr = sc.nextDouble(); sc.nextLine();
                    System.out.print("New Location: "); String loc = sc.nextLine();

                    Inventory updated = new Inventory(name, sku, cat, qty, sup, pr, loc);
                    System.out.println(dao.updateInventory(updated) ? "Updated successfully!" : "Error updating item.");
                }

                case 3 -> {
                    System.out.print("Enter SKU to delete: ");
                    String sku = sc.nextLine();
                    System.out.println(dao.deleteInventory(sku) ? "Deleted successfully!" : "Error deleting item.");
                }

                case 4 -> {
                    dao.getAllInventory().forEach(item -> 
                        System.out.println(item.getId() + " | " + item.getProductName() + " | " + item.getQuantity() + " pcs | ₹" + item.getPrice())
                    );
                }

                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}

