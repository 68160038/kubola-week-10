public class Test10_1 {
    public static void main(String[] args) {

        Account10_1 a1 = new Account10_1(100);
        Account10_1 a2 = new Account10_1();

        a1.display();
        a2.display();

        a2.setBalance(2000);

        a1.display();
        a2.display();

        a1.deposit(500);

        a1.display();
        a2.display();

        a2.withdraw(200);

        a1.display();
        a2.display();

        Account10_1.setCount(20);

        Account10_1 a3 = new Account10_1();
        Account10_1 a4 = new Account10_1(700);

        a1.display();
        a2.display();
        a3.display();
        a4.display();

    }
}
