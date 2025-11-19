public class SupplierTask implements Runnable {

        private final InventoryMgmt system;

        public SupplierTask(InventoryMgmt system) {
            this.system = system;
        }

        public void run() {
            for (int i = 0; i < 5; i++) {
                system.addStock("P001", 5);

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("SupplierTask interrupted.");
                }
            }
        }
    }
