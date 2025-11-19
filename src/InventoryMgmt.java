import java.util.HashMap;
import java.util.Map;

public class InventoryMgmt {

    private final Map<String, Integer> inventory = new HashMap<>();

    // synchronized method
    public synchronized void addStock(String productId, int quantity) {
        int current = inventory.getOrDefault(productId, 0);

        inventory.put(productId, current + quantity);

        System.out.printf("%s added %d units to %s. New Stock: %d%n",
                Thread.currentThread().getName(), quantity, productId, inventory.get(productId));
    }

    public synchronized boolean removeStock(String productId, int quantity) {
        int current = inventory.getOrDefault(productId, 0);

        if (current < quantity) {
            System.out.printf("%s FAILED to remove %d units from %s. Current Stock: %d%n",
                    Thread.currentThread().getName(), quantity, productId, current);
            return false;  // prevents negative inventory
        }

        inventory.put(productId, current - quantity);

        System.out.printf("%s removed %d units from %s. New Stock: %d%n",
                Thread.currentThread().getName(), quantity, productId, inventory.get(productId));

        return true;
    }
}

