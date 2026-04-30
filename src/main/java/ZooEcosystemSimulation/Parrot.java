package ZooEcosystemSimulation;

public class Parrot extends Bird{

    public Parrot(String name, int age){
        super(name, age);
    }
    public void eat(){
        System.out.println(name + " eats worms");
    }
    public void makeSound(){
        System.out.println(name + " sounds similar to birds");
    }

    public void displayInfo(){
        System.out.println("My name is: " +  name + " and i am "  + age);
    }

    }

