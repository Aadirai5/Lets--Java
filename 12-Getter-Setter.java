class Student {

    private String name;
    private int age;

    // Setter method
    public void setName(String n) {
        name = n;
    }

    public void setAge(int a) {
        if (a > 0) {
            age = a;
        }
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {

        Student s = new Student();

        s.setName("Aadi");
        s.setAge(20);

        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}