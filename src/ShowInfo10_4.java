public class ShowInfo10_4 {


    public static void main(String[] args) {
        Person10_4 p1;
        Person10_4 p2;
        Person10_4 p3;

        p1 = new Person10_4("nid", "kubola", 25);
        p2 = new Person10_4("john", "peterson");
        p3 = new Person10_4("bob", "smith", 18);

        p1.show();
        p2.show();
        p3.show();
    }
}
