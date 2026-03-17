package ui;
import service.AccountService;
import service.BankService;
import model.Customer;
import java.util.Scanner;

public class CLIMenu {
    Scanner sc = new Scanner(System.in);
    BankService bankService = new BankService();
    AccountService accountService = new AccountService();
    public void start() {
        System.out.println("1 - Register");
        System.out.println("2 - Login");
        System.out.print("Choose: ");
        int sel = sc.nextInt();
        sc.nextLine();

        if (sel == 1) {
            register();
        } else if (sel == 2) {
            login();
        }
    }
    private void register() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your email: ");
        String email = sc.nextLine();
        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        boolean success = bankService.register(name, email, password);
        if (success) {
            System.out.println("Welcome " + name + "!");
            Customer customer = bankService.login(email, password);
            System.out.print("Account type (savings/checking): ");
            String type = sc.nextLine();
            accountService.createAccount(customer.getId(), 0.0, type);

            accountMenu(customer);
        } else {
            System.out.println("Registration failed, try again.");
        }
    }
    private void login() {
        System.out.print("Enter your email: ");
        String email = sc.nextLine();
        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        Customer customer = bankService.login(email, password);
        if (customer != null) {
            System.out.println("Welcome back " + customer.getName() + "!");
            accountMenu(customer);
        }
    }
    private void accountMenu(Customer customer){
        int choice = -1;
        if(choice != 0){
            System.out.println("\n=== Account Menu ===");
            System.out.println("1 - Deposit");
            System.out.println("2 - Withdraw");
            System.out.println("3 - Check Balance");
            System.out.println("4 - Transaction History");
            System.out.println("0 - Logout");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> deposit(customer);
                case 2 -> withdraw(customer);
                case 3 -> checkBalance(customer);
                case 4 -> showHistory(customer);
                case 0 -> System.out.println("Goodbye " + customer.getName() + "!");
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    private void deposit(Customer customer){
        System.out.println("Amount for Deposit");
        double amount = sc.nextDouble();
        sc.nextLine();
        accountService.deposit(customer.getId(),amount);
    }
    private void withdraw(Customer customer){
        System.out.println("Amount for Withdraw");
        double amount = sc.nextDouble();
        sc.nextLine();
        accountService.withdraw(customer.getId(),amount);
    }
    private void checkBalance(Customer customer){
        accountService.checkBalance(customer.getId());
    }
    private void showHistory(Customer customer){
        accountService.getTransaction(customer.getId());
    }

}
