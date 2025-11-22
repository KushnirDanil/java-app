public class Dog {
    String name;
    int age;

    Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void run() {
        System.out.println(name + " Біжить");
    }

    void bark() {
        System.out.println(name + " Гавкає!");
    }

}


public class Main{
    public static void main(String[] args) {
        Dog dog1 = new Dog("Рекс", 3);
        Dog dog2 = new Dog("Белла", 5);
        dog1.run();
        dog1.bark();
        dog2.run();
        dog2.bark();
        // TODO: завершити клас
    }
}