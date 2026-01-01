public class Main {
    public static void main(String[] args) {

        Supplier samsung = new Supplier("S1", "Samsung");
        Supplier nestle = new Supplier("S2", "Nestle");

        Product phone = new ElectronicProduct("P1", "Smartphone", 999.99, samsung);
        Product tv = new ElectronicProduct("P2", "TV", 1500.00, samsung);
        Product chocolate = new FoodProduct("P3", "Chocolate", 3.50, nestle);

        Inventory inventory = new Inventory();
        inventory.addProduct(phone);
        inventory.addProduct(tv);
        inventory.addProduct(chocolate);

        System.out.println("=== All Products ===");
        inventory.getAllProducts().forEach(System.out::println);

        System.out.println("\n=== Search by ID (P2) ===");
        System.out.println(inventory.findById("P2"));

        System.out.println("\n=== Filter by Category: Electronics ===");
        inventory.filterByCategory("Electronics").forEach(System.out::println);

        System.out.println("\n=== Sort by Price ===");
        inventory.sortByPrice().forEach(System.out::println);
    }
}
