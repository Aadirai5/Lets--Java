interface Animal {

    void sound();
}

class Dog implements Animal {

    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat implements Animal {

    public void sound() {
        System.out.println("Cat meows");
    }
}

class Main {

    public static void main(String[] args) {

        Animal a = new Dog();
        a.sound();

        Animal b = new Cat();
        b.sound();
    }
}