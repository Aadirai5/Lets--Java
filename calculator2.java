
public class calculator2 {

    void add(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Addition: " + (a + b + c));
    }

    void add(int a, int b, int c, int d) {
        System.out.println("Addition: " + (a + b + c + d));
    }

    void add(double a, double b, double c, double d) {
        System.out.println("Addition: " + (a + b + c + d));
    }

    public static void main(String[] args) {
        calculator2 obj = new calculator2();

        obj.add(10, 20);
        obj.add(10, 20, 30);
        obj.add(10, 20, 30, 40);
        obj.add(10.3, 20.5, 30.6, 40.9);
    }
}



