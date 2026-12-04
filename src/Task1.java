public class Task1 {
    static class NumberThread extends Thread {
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
            }
        }
    }

    static class SquareTask implements Runnable {
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Square: " + (i * i));
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new NumberThread();
        Thread t2 = new Thread(new SquareTask());
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }
}
