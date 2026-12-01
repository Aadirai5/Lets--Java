class Main {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {

        Main obj = new Main();

        obj.add(10, 20);
        obj.add(10, 20, 30);
    }
}