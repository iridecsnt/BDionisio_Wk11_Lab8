public class DriverClass {

    public static void main(String[] args) {

        System.out.println("Creating shared Inventory object...");

        InventoryMgmt system = new InventoryMgmt();

        // preload inventory
        system.addStock("P001", 50);

        // create tasks
        SalesTask sales = new SalesTask(system);
        SupplierTask supplier = new SupplierTask(system);
        AuditTask audit = new AuditTask();

        System.out.println("Creating threads...");

        Thread t1 = new Thread(sales, "Sales-Thread");
        Thread t2 = new Thread(supplier, "Supplier-Thread");
        Thread t3 = new Thread(audit, "Audit-Thread");

        System.out.println("Starting tasks...");

        t1.start();
        t2.start();
        t3.start();

        System.out.println("Main thread ends.");
    }
}

