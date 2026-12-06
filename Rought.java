class Animal{
    void sound(){
        System.out.println("Animals are mc");
    }
}

class Dog extends Animal{

    @Override
    void sound(){
        System.out.println("Dogs barkes");
    }
}

class Main{
    public static void main(String[] args){
        Dog.obj = new Dog();


        obj.sound();
    }
}