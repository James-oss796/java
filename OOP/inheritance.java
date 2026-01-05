package Java.OOP;

class Animal{
    protected String name;
    protected int age;
    public Animal(){
    }


}

class Cat extends Animal{
    Boolean isMeowing;
   public Cat(String name, int age, Boolean isMeowing){
       super.name=name;
       super.age=age;
        this.isMeowing=isMeowing;
    }

    void display(){
        if(isMeowing){
            System.out.println("My name is: " + name + "\nMy age is: " + age + "\nI am a cat.");
        }
    }
}

class Dog extends Animal{
    Boolean isBarking;
    Dog(String name, int age, Boolean isBarking){
       super.name=name;
       super.age=age;
        this.isBarking=isBarking;
    }

    void display(){
        if(isBarking){
            System.out.println("My name is: " + name + "\nMy age is: " + age + "\nI am a dog.");
        }
    }
}


public class inheritance{
    public static void main(String[] args){
        Cat bob = new Cat("Bob", 13, true);
        bob.display();
        System.out.println();
        Dog lucky = new Dog("Lucky", 20, true);
        lucky.display();
    }
}