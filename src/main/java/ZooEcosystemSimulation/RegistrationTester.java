package ZooEcosystemSimulation;

public class RegistrationTester {
    public static void main(String[] args) {

Registration reg = new Registration();
reg.setEmail("myemail@yahoo.com");
reg.setUserName("MyuserName");
reg.setPassword("pass123");
        System.out.println(reg.getUserName());
        System.out.println(reg.getEmail());
    }
}
