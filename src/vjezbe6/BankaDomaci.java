package vjezbe6;

import java.util.Random;

class Client implements Runnable {

    Random randGen = new Random();
    private String name;
    private int accountId;
    private int balance;
    private BankaDomaci bank;

    public Client(String name, int accountId, int balance, BankaDomaci bank) {
        super();
        this.name = name;
        this.accountId = accountId;
        this.balance = balance;
        this.bank = bank;
    }

    @Override
    public void run() {
        int to;
        int amount;
        while (true) {
            to = randGen.nextInt(bank.getClientCount());
            amount = 0;
            if(balance>0)
                amount = randGen.nextInt(balance)+1;
            bank.transfer(accountId, to, amount);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

    public void addToBalance(int amount) {
        balance+=amount;
    }

    public int getBalance() {
        return balance;
    }
}



public class BankaDomaci {


    private Random randGen = new Random();
    private String[] names = new String[] { "Mira", "Pera", "Zika", "Petar",
            "Ana" };
    private Client[] clients;

    public BankaDomaci(int n, int initialBalance) {
        clients = new Client[n];
        for (int i = 0; i < n; i++) {
            clients[i] = new Client(names[i], i,
                    initialBalance, this);
        }
        for (int i = 0; i < n; i++)
            new Thread(clients[i]).start();
    }

    void transfer(int from, int to, int amount) {
        clients[from].addToBalance(-amount);
        clients[to].addToBalance(amount);
        System.out.println(total());
    }

    private int total() {
        int sum = 0;
        for (Client c : clients)
            sum += c.getBalance();
        return sum;
    }

    public int getClientCount() {
        return clients.length;
    }

    public static void main(String[] args) {
        BankaDomaci bank = new BankaDomaci(5, 100);
    }
}