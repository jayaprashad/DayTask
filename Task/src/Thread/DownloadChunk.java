class DownloadChunk extends Thread {
    String chunk;

    DownloadChunk(String c) { chunk = c; }

    public void run() {
        try {
            System.out.println(chunk + " downloading...");
            Thread.sleep(2000);
            System.out.println(chunk + " done.");
        } catch (Exception e) {}
    }
}
