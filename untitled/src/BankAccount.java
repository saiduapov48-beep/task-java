public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println(this.owner + " пополнил счет на: " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println(this.owner + " снял со счета: " + amount);
        } else {
            System.out.println("Недостаточно средств или некорректная сумма.");
        }
    }

    public void showBalance() {
        System.out.println("Владелец: " + this.owner + " | Текущий баланс: " + this.balance);
    }
}