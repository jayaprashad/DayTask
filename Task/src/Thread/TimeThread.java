class TimeThread extends Thread {
    public void run() {
        try {
            while (true) {
                System.out.println("Estimated delivery: 15 mins");
                Thread.sleep(5000);
            }
        } catch (Exception e) {}
    }
}
