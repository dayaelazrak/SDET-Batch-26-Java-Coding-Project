package ZooEcosystemSimulation;

public class Mammal extends Animal{

    public Mammal(String name, int age){
        super(name, age);
    }

    public void eat(){
        System.out.println(name + "eat what mammals eat");
    }
    public void makeSound(){
        System.out.println( name + " makes big sounds");
    }

    public void displayInfo(){
        System.out.println(name + " " + age);
    }
}


