import java.util.concurrent.ThreadLocalRandom;

public class Task4 {
    static class BankAccount {
        private int balance = 1000;

        public synchronized void deposit(int amount) {
            balance += amount;
            System.out.println(Thread.currentThread().getName()
                    + " deposited " + amount + " | Balance: " + balance);
        }

        public synchronized void withdraw(int amount) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName()
                        + " withdrew " + amount + " | Balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName()
                        + " withdrawal rejected | Balance: " + balance);
            }
        }

        public synchronized int getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();
        System.out.println("Initial balance: " + account.getBalance());
        Runnable client = () -> {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            for (int i = 0; i < 3; i++) {
                account.deposit(random.nextInt(50, 201));
                account.withdraw(random.nextInt(50, 201));
                try {
                    Thread.sleep(10); // Allow other clients to run.
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Thread[] clients = new Thread[3];
        for (int i = 0; i < clients.length; i++) {
            clients[i] = new Thread(client, "Client " + (i + 1));
            clients[i].start();
        }
        for (Thread thread : clients) {
            thread.join();
        }
        System.out.println("Final balance: " + account.getBalance());
    }
}
