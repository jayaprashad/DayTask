class Stock extends Thread {
    String name;

    Stock(String n) { name = n; }

    public void run() {
        try {
            while (true) {
                int price = (int)(Math.random() * 100);
                System.out.println(name + " Price: " + price);
                Thread.sleep(3000);
            }
        } catch (Exception e) {}
    }
}
