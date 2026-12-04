class Student {

    int id;
    String name;

    // Default constructor
    Student() {
        id = 101;
        name = "Aadi";
    }

    // Parameterized constructor
    Student(int i, String n) {
        id = i;
        name = n;
    }

    // Copy constructor
    Student(Student s) {
        id = s.id;
        name = s.name;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student(102, "Rahul");

        Student s3 = new Student(s2);

        s1.display();
        s2.display();
        s3.display();
    }
}