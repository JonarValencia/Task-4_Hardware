import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Repository repo = new Repository();

        repo.clearTable();

        repo.insertHardware("Dell XPS 13", 16, "Laptop");
        repo.insertHardware("Samsung S24", 50, "Phone");
        repo.insertHardware("MacBook Pro", 32, "Laptop");
        repo.insertHardware("iPhone 15", 48, "Phone");
        repo.insertHardware("ASUS Zenbook 16", 16, "Laptop");
        repo.insertHardware("Google Pixel 8", 50, "Phone");
        repo.insertHardware("Lenovo Legion", 32, "Laptop");
        repo.insertHardware("Huawei P60", 48, "Phone");
        repo.insertHardware("HP Spectre", 16, "Laptop");
        repo.insertHardware("Sony Xperia 16", 16, "Phone");

        ArrayList<Hardware> inventory = repo.getAllHardware();
        
    int count16GB = 0;
    int count32GB = 0;
    int count50MP = 0;

    System.out.println(String.format("%-5s %-20s %-10s %-10s %-20s", "ID", "Brand", "Spec", "Type", "Expected Interpretation"));
    System.out.println("----------------------------------------------------------------------");

    int displayId = 1;
    
    for (Hardware h : inventory) {

    if (h == null) continue;

        String type = (h instanceof Laptop) ? "Laptop" : "Phone";
        System.out.println(String.format("%-5d %-20s %-10d %-10s %-20s", 
                            displayId++, h.brand, h.spec, type, h.getFormattedSpec()));

        if (h instanceof Laptop) {
            if (h.spec == 16) count16GB++;
            if (h.spec == 32) count32GB++;
        } else if (h instanceof Phone) {
            if (h.spec == 50) count50MP++;
        }
    } 

    System.out.println("\n--- Inventory Summary ---");
    System.out.println("Total number of 16GB RAM Laptops: " + count16GB);
    System.out.println("Total number of 32GB RAM Laptops: " + count32GB);
    System.out.println("Total number of 50 Megapixels Phones: " + count50MP);

    }
}