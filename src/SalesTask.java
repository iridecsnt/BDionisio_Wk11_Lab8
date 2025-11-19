public class SalesTask implements Runnable {

    private final InventoryMgmt system;

    public SalesTask(InventoryMgmt system) {
        this.system = system;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            system.removeStock("P001", 10);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("SalesTask interrupted.");
            }
        }
    }
}
