package banking_system;

import java.util.LinkedList;

import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {

        String file = "Accounts.csv";

        // Read accounts from CSV file provided
        LinkedList<Account> accounts    = new LinkedList<>();
        ReadAccounts readAccounts       = new ReadAccounts(file);
        LinkedList<String>  firstNames  = readAccounts.getFirstNames();
        LinkedList<String>  lastNames   = readAccounts.getLastNames();
        LinkedList<Integer> accountList = readAccounts.getAccounts();
        LinkedList<Integer> balanceList = readAccounts.getBalances();

        for (int i = 0; i < firstNames.size(); i++) {
            accounts.add(new Account(
                firstNames.get(i),
                lastNames.get(i),
                accountList.get(i),
                balanceList.get(i)
            ));
        }

        // Launching GUI
        GUI gui = new GUI(accounts);
        gui.setSize(1000, 1000);
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gui.setVisible(true);

        // Console tests 
        System.out.println("=== Initial Balances ===");
        for (Account a : accounts) {
            System.out.println(a.getFirstName() + " " + a.getLastName()
                + " (Acc " + a.getAccountNum() + "): £" + a.getBalance());
        }

        accounts.get(0).deposit(250);
        System.out.println("\nAfter depositing £250 into Hiran's account: £"
            + accounts.get(0).getBalance());

        accounts.get(1).withdraw(5);
        System.out.println("After withdrawing £5 from Jeffrey's account: £"
            + accounts.get(1).getBalance());

        Transaction t = new Transaction();
        t.transfer(accounts.get(2), accounts.get(3), 1000);
        System.out.println("\nAfter transferring £1000 from Paul to Adam:");
        System.out.println("Paul:  £" + accounts.get(2).getBalance());
        System.out.println("Adam:  £" + accounts.get(3).getBalance());
    }
}