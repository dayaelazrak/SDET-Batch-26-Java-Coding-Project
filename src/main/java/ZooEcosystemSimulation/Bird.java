package ZooEcosystemSimulation;

public class Bird extends Animal{

    public Bird(String name, int age){
        super(name, age);
            }

    public void eat(){
        System.out.println(name+ " eats seeds");
    }
    public void makeSound(){
        System.out.println(name + " tweets");
    }

    public void displayInfo(){
        System.out.println("My name is: " + name + " and age is: " + age);
    }
}
