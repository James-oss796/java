package Java.variables;

class Person{
     String name;
     int age;
     int weight;

     Person(String name, int age, int weight){
        this.name = name;
        this.age=age;
        this.weight=weight;
     }

     boolean isWalking(){
        return true;
     }

     void display(){
        System.out.println("Name: " + name + "\nAge: " + age + "\nWeight: " + weight);
     }
}

public class javacide {
    public static void main(String[] args) {
      Person simon=new Person("Simon", 50, 80);
      simon.display();
      simon.isWalking();
    }
}
