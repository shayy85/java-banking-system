package banking_system;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class ReadAccounts {
    private LinkedList<String> firstNames  = new LinkedList<>();
    private LinkedList<String> lastNames   = new LinkedList<>();
    private LinkedList<Integer> accountNums = new LinkedList<>();
    private LinkedList<Integer> balances   = new LinkedList<>();

    public ReadAccounts(String URL) {
        try (BufferedReader br = new BufferedReader(new FileReader(URL))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                firstNames.add(parts[0]);
                lastNames.add(parts[1]);
                accountNums.add(Integer.parseInt(parts[2]));
                balances.add(Integer.parseInt(parts[3]));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public LinkedList<String> getFirstNames() {
        return firstNames;
    }

    public LinkedList<String> getLastNames() {
        return lastNames;
    }

    public LinkedList<Integer> getAccounts() {
        return accountNums;
    }

    public LinkedList<Integer> getBalances() {
        return balances;
    }
}
