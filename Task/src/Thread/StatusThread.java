class StatusThread extends Thread {
    public void run() {
        try {
            while (true) {
                System.out.println("Status: Order is on the way...");
                Thread.sleep(5000);
            }
        } catch (Exception e) {}
    }
}
