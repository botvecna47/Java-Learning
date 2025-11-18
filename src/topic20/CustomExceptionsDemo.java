class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String msg) { super(msg); }
}

class BankAccount {
    private int balance;
    public void deposit(int amt) {
        if (amt <= 0) throw new InvalidAmountException("amount <= 0");
        balance += amt;
    }
    public int getBalance(){ return balance; }
}

public class CustomExceptionsDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        try {
            acc.deposit(-5);
        } catch (InvalidAmountException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        acc.deposit(100);
        System.out.println("balance=" + acc.getBalance());
    }
}
