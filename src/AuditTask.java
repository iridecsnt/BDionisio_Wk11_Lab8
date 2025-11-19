public class AuditTask implements Runnable {

    public void run() {
        for (int i = 0; i < 5; i++) {

            System.out.printf("%s checking inventory...%n",
                    Thread.currentThread().getName());

            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                System.out.println("AuditTask interrupted.");
            }
        }
    }
}
