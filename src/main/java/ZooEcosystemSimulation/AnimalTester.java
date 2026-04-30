package ZooEcosystemSimulation;

public class AnimalTester {
    public static void main(String[] args) {

        Animal[] arr = {new Lion("Alex", 10 ), new Elephant("Skipper", 5),
                new Eagle("Kowalski", 5), new Parrot("Rico", 3)};

        for (Animal an: arr){
            an.eat();
            an.sleep();
            an.displayInfo();
        }


    }
}
