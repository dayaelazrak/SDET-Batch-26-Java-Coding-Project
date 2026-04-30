package ZooEcosystemSimulation;

public class Elephant extends Mammal{

    public Elephant(String name, int age){
        super(name, age);
    }
    public void eat(){
        System.out.println(name + " eats grass");
    }
    public void makeSound(){
        System.out.println(name + " uses it's trunk");
    }

    public void displayInfo(){
        System.out.println("My name is: " + name + " and I am: " + age);
    }
    }

