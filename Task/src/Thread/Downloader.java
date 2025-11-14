public class Downloader {
    public static void main(String[] args) throws Exception {
        DownloadChunk c1 = new DownloadChunk("Chunk 1");
        DownloadChunk c2 = new DownloadChunk("Chunk 2");

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("Download complete!");
    }
}
