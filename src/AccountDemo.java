public class AccountDemo {
    public static void main(String[] args) {
        Account account = new Account("Tadiwa Masiiwa", 10000, "EN74990");

        try {
            System.out.println("Initial balance: " + account.getBalance());
            System.out.println("Attempting to transfer 1529...");
            account.transfer(1529);
        } catch (NotEnoughMoneyException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            System.out.println("Current account balance: " + account.getBalance());
        }
    }
}
