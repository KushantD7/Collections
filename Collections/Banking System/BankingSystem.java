import java.util.*;

class WithdrawalRequest {
    String accountNumber;
    int amount;

    WithdrawalRequest(String accountNumber, int amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
    }
}

public class BankingSystem {
    public static void main(String[] args) {

        // 1. Store customer accounts using HashMap
        Map<String, Integer> accounts = new HashMap<>();
        accounts.put("ACC101", 5000);
        accounts.put("ACC102", 3000);
        accounts.put("ACC103", 7000);

        System.out.println("Accounts (HashMap): " + accounts);

        // 2. Sort customers by balance using TreeMap
        TreeMap<Integer, List<String>> sortedByBalance = new TreeMap<>();
        for (Map.Entry<String, Integer> entry : accounts.entrySet()) {
            sortedByBalance.computeIfAbsent(entry.getValue(), k -> new ArrayList<>()).add(entry.getKey());
        }
        System.out.println("Accounts Sorted by Balance (TreeMap): " + sortedByBalance);

        // 3. Process withdrawal requests using Queue
        Queue<WithdrawalRequest> queue = new LinkedList<>();
        queue.add(new WithdrawalRequest("ACC101", 1000));
        queue.add(new WithdrawalRequest("ACC102", 500));
        queue.add(new WithdrawalRequest("ACC103", 2000));

        System.out.println("Processing Withdrawals:");
        while (!queue.isEmpty()) {
            WithdrawalRequest req = queue.remove();
            int currentBalance = accounts.get(req.accountNumber);
            if (req.amount <= currentBalance) {
                accounts.put(req.accountNumber, currentBalance - req.amount);
                System.out.println("Processed " + req.accountNumber + ": Withdraw " + req.amount + ", New Balance " + accounts.get(req.accountNumber));
            } else {
                System.out.println("Failed " + req.accountNumber + ": Insufficient Balance");
            }
        }
    }
}
