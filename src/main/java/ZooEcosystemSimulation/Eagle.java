package ZooEcosystemSimulation;

public class Eagle extends Bird {

    public Eagle(String name, int age){
        super(name, age);
    }

    public void eat(){
        System.out.println(name + " eats prays");
    }
    public void makeSound(){
        System.out.println(name  + " have strong voice");
    }

    public void displayInfo(){
        System.out.println("My name is: " + name + " and I am: " + age);
    }


    }

