package banking_system;

import javax.swing.*;
import java.awt.event.*;
import java.util.LinkedList;

public class GUI extends JFrame {

    private Transaction transferObject;
    private StringBuilder sbAllData;
    private LinkedList<Account> globalAccounts;
    private JLabel showAllData;
    private JButton showAllButton;
    private JButton depositButton;
    private JButton withdrawButton;
    private JButton transferButton;
    private JTextField accDeposit;
    private JTextField accWithdraw;
    private JTextField acc1Transfer;
    private JTextField acc2Transfer;
    private JTextField depositInput;
    private JTextField withdrawInput;
    private JTextField transferAmount;

    public GUI(LinkedList<Account> accounts) {
        super("Banking System");
        getContentPane().setLayout(null);

        transferObject = new Transaction();
        globalAccounts = accounts;

        // 16d. Populate sbAllData using a for loop
        sbAllData = new StringBuilder();
        for (Account a : globalAccounts) {
            sbAllData.append("Account No: ").append(a.getAccountNum())
                     .append("  |  Name: ").append(a.getFirstName()).append(" ").append(a.getLastName())
                     .append("  |  Balance: £").append(a.getBalance())
                     .append("\n");
        }

        // ── Labels ──
        JLabel depositLabel  = new JLabel("Deposit ");
        JLabel withdrawLabel = new JLabel("Withdraw ");
        JLabel transferLabel = new JLabel("Transfer ");
        JLabel accNumLabel1  = new JLabel("Account No.");
        JLabel amountLabel1  = new JLabel("Amount");
        JLabel accNumLabel2  = new JLabel("Account No.");
        JLabel amountLabel2  = new JLabel("Amount");
        JLabel accNumLabel3  = new JLabel("From Account");
        JLabel accNumLabel4  = new JLabel("To Account");
        JLabel amountLabel3  = new JLabel("Amount");

        depositLabel.setBounds(20, 20, 150, 25);
        withdrawLabel.setBounds(20, 110, 150, 25);
        transferLabel.setBounds(20, 200, 150, 25);
        accNumLabel1.setBounds(20, 50, 100, 25);
        amountLabel1.setBounds(200, 50, 100, 25);
        accNumLabel2.setBounds(20, 140, 100, 25);
        amountLabel2.setBounds(200, 140, 100, 25);
        accNumLabel3.setBounds(20, 230, 120, 25);
        accNumLabel4.setBounds(200, 230, 100, 25);
        amountLabel3.setBounds(380, 230, 100, 25);

        getContentPane().add(depositLabel);  getContentPane().add(withdrawLabel); getContentPane().add(transferLabel);
        getContentPane().add(accNumLabel1);  getContentPane().add(amountLabel1);
        getContentPane().add(accNumLabel2);  getContentPane().add(amountLabel2);
        getContentPane().add(accNumLabel3);  getContentPane().add(accNumLabel4);  getContentPane().add(amountLabel3);

        // ── Text fields ──
        accDeposit     = new JTextField();
        depositInput   = new JTextField();
        accWithdraw    = new JTextField();
        withdrawInput  = new JTextField();
        acc1Transfer   = new JTextField();
        acc2Transfer   = new JTextField();
        transferAmount = new JTextField();

        accDeposit.setBounds(20, 75, 150, 25);
        depositInput.setBounds(200, 75, 150, 25);
        accWithdraw.setBounds(20, 165, 150, 25);
        withdrawInput.setBounds(200, 165, 150, 25);
        acc1Transfer.setBounds(20, 255, 150, 25);
        acc2Transfer.setBounds(200, 255, 150, 25);
        transferAmount.setBounds(380, 255, 150, 25);

        getContentPane().add(accDeposit);    getContentPane().add(depositInput);
        getContentPane().add(accWithdraw);   getContentPane().add(withdrawInput);
        getContentPane().add(acc1Transfer);  getContentPane().add(acc2Transfer);  getContentPane().add(transferAmount);

        // ── Buttons ──
        showAllButton  = new JButton("Show All Accounts");
        depositButton  = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        transferButton = new JButton("Transfer");

        showAllButton.setBounds(20, 295, 180, 30);
        depositButton.setBounds(380, 75, 100, 25);
        withdrawButton.setBounds(380, 165, 100, 25);
        transferButton.setBounds(560, 255, 100, 25);

        getContentPane().add(showAllButton); getContentPane().add(depositButton);
        getContentPane().add(withdrawButton); getContentPane().add(transferButton);

        // ── showAllData label inside a scroll pane ──
        showAllData = new JLabel("Click 'Show All Accounts' to view account data.");
        showAllData.setVerticalAlignment(JLabel.TOP);

        JScrollPane scrollPane = new JScrollPane(showAllData);
        scrollPane.setBounds(20, 340, 940, 200);
        getContentPane().add(scrollPane);

        // ── Wire up handler ──
        HandlerClass handler = new HandlerClass();
        showAllButton.addActionListener(handler);
        depositButton.addActionListener(handler);
        withdrawButton.addActionListener(handler);
        transferButton.addActionListener(handler);
    }

    private Account findAccount(int accountNum) {
        for (Account a : globalAccounts) {
            if (a.getAccountNum() == accountNum) {
                return a;
            }
        }
        return null;
    }

    private void refreshSbAllData() {
        sbAllData = new StringBuilder();
        for (Account a : globalAccounts) {
            sbAllData.append("Account No: ").append(a.getAccountNum())
                     .append("  |  Name: ").append(a.getFirstName()).append(" ").append(a.getLastName())
                     .append("  |  Balance: £").append(a.getBalance())
                     .append("\n");
        }
    }

    private class HandlerClass implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource() == showAllButton) {
                showAllData.setText("<html>" + sbAllData.toString().replace("\n", "<br>") + "</html>");
            }

            else if (e.getSource() == depositButton) {
                try {
                    int accNum     = Integer.parseInt(accDeposit.getText().trim());
                    int amount     = Integer.parseInt(depositInput.getText().trim());
                    Account target = findAccount(accNum);
                    if (target != null) {
                        target.deposit(amount);
                        refreshSbAllData();
                        showAllData.setText("<html>Deposited £" + amount + " into account " + accNum
                            + ". New balance: £" + target.getBalance()
                            + "<br><br>" + sbAllData.toString().replace("\n", "<br>") + "</html>");
                    } else {
                        showAllData.setText("Account " + accNum + " not found.");
                    }
                } catch (NumberFormatException ex) {
                    showAllData.setText("Please enter valid numbers for account number and amount.");
                }
            }

            else if (e.getSource() == withdrawButton) {
                try {
                    int accNum     = Integer.parseInt(accWithdraw.getText().trim());
                    int amount     = Integer.parseInt(withdrawInput.getText().trim());
                    Account target = findAccount(accNum);
                    if (target != null) {
                        if (amount > target.getBalance()) {
                            showAllData.setText("Insufficient funds in account " + accNum + ".");
                        } else {
                            target.withdraw(amount);
                            refreshSbAllData();
                            showAllData.setText("<html>Withdrew £" + amount + " from account " + accNum
                                + ". New balance: £" + target.getBalance()
                                + "<br><br>" + sbAllData.toString().replace("\n", "<br>") + "</html>");
                        }
                    } else {
                        showAllData.setText("Account " + accNum + " not found.");
                    }
                } catch (NumberFormatException ex) {
                    showAllData.setText("Please enter valid numbers for account number and amount.");
                }
            }

            else if (e.getSource() == transferButton) {
                try {
                    int accNum1  = Integer.parseInt(acc1Transfer.getText().trim());
                    int accNum2  = Integer.parseInt(acc2Transfer.getText().trim());
                    int amount   = Integer.parseInt(transferAmount.getText().trim());
                    Account src  = findAccount(accNum1);
                    Account dst  = findAccount(accNum2);
                    if (src == null) {
                        showAllData.setText("Source account " + accNum1 + " not found.");
                    } else if (dst == null) {
                        showAllData.setText("Destination account " + accNum2 + " not found.");
                    } else if (amount > src.getBalance()) {
                        showAllData.setText("Insufficient funds in account " + accNum1 + ".");
                    } else {
                        transferObject.transfer(src, dst, amount);
                        refreshSbAllData();
                        showAllData.setText("<html>Transferred £" + amount + " from account " + accNum1
                            + " to account " + accNum2 + "."
                            + "<br><br>" + sbAllData.toString().replace("\n", "<br>") + "</html>");
                    }
                } catch (NumberFormatException ex) {
                    showAllData.setText("Please enter valid numbers for all fields.");
                }
            }
        }
    }
}
