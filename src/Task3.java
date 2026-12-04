import java.util.concurrent.CopyOnWriteArrayList;

public class Task3 {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();
        Runnable writer = () -> {
            for (int i = 1; i <= 5; i++) {
                list.add(i);
                System.out.println(Thread.currentThread().getName()
                        + " added: " + i);
            }
        };
        Runnable reader = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Reader snapshot: " + list);
            }
        };

        Thread writer1 = new Thread(writer, "Writer 1");
        Thread writer2 = new Thread(writer, "Writer 2");
        Thread reader1 = new Thread(reader, "Reader");
        writer1.start();
        reader1.start();
        writer2.start();
        writer1.join();
        writer2.join();
        reader1.join();
        System.out.println("Final list: " + list);
        System.out.println("Final size: " + list.size());
    }
}
