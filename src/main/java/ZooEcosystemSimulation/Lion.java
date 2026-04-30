package ZooEcosystemSimulation;

public class Lion extends Mammal{

    public Lion(String name, int age){
        super(name, age);
    }
    public void eat(){
        System.out.println(name + " eats meet");
    }
    public void makeSound(){
        System.out.println(name + " roars");
    }

    public void displayInfo(){
        System.out.println("My name is: " + name + " and I am : " + age);
    }
}
