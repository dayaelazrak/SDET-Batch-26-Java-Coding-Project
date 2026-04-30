package ZooEcosystemSimulation;

public class Registration {

    private String email;
    private String userName;
    private String password;


        public void setEmail(String email){
           if (email != null && email.endsWith("yahoo.com")){
                this.email=email;}
           else {
               System.out.println("Email must be a yahoo.com email");
           }}
    public String getEmail(){
            return email;
    }

    public void setUserName(String userName){
            if (userName !=null && userName.length()>6){
                this.userName=userName;
            }else {
                System.out.println("userName should be more than 6 characters");
            }}
public String getUserName(){
            return userName;
}
    public void setPassword(String password){
            if (password == null || password.length()<=6 ){
                System.out.println("Password must be more than 6 characters");
                return;
            } if (userName!= null && password.contains(userName)) {
                System.out.println("password should not contain userName");
                return;

            } else {
                this.password=password;
            }



    }



    }








