package ZooEcosystemSimulation;

public abstract class Animal implements AnimalBehavior{

     String name;
     int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void sleep(){
        System.out.println(name + " do sleep");
    }
    abstract void displayInfo(); ;






}
