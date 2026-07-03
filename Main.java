public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("John");

        SavingsAccount s =
                new SavingsAccount("SA001", 1000, 5);

        CurrentAccount c =
                new CurrentAccount("CA001", 500, 300);

        s.addInterest();
        s.withdraw(200);

        c.withdraw(700);

        customer.addAccount(s);
        customer.addAccount(c);

        System.out.println(s.generateStatement());
        System.out.println();

        System.out.println(c.generateStatement());
        System.out.println();

        System.out.println(
                "Total Worth = " +
                customer.totalWorth());
    }
}