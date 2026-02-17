public class Main {
    public static void main(String[] args) {
        rectangle rect = new rectangle(5.0, 10.0);
        rect.display();

        Circle circle = new Circle(5.0);
        circle.display();

        BankAccount account = new BankAccount("Иван Иванов", 1000.0);
        account.showBalance();
        account.deposit(500.0);
        account.withdraw(200.0);
        account.showBalance();

    }
}