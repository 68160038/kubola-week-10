public class ShowInfo10_1 {

    public static void main(String[] args) {
        Person10_1 p1;
        Person10_1 p2;
        Person10_1 p3;

        p1 = new Person10_1("nid", "kubola", 25);
        p2 = new Person10_1("john", "peterson", 37);
        p3 = new Person10_1("bob", "smith", 18);

        p1.show();
        p2.show();
        p3.show();
    }
}