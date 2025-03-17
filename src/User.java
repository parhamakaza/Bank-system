import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class User {
    public String username;
    public String password;
    public int wealth;


    private static void userWriter(File myfile, User user){
        try {
            FileWriter writer = new FileWriter(myfile);
            writer.write("{\"username\":"+"\""+user.username+"\""+",\"password\":"+"\""+user.password+"\""+",\"wealth\":"+user.wealth+"}");
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    

    public User (){

    }
     public  User(String a , String b, String c){
        this.username = a;
        this.password = b;
        int inte = Integer.valueOf(c);
        this.wealth = inte; 
        
    } 
    public  User(String a , String b){
        this.username = a;
        this.password = b;
        this.wealth = 0;
        File tempFile = new File("Bank\\usersfiles\\"+ a +".txt");
        try{
             if(tempFile.createNewFile()){
                userWriter(tempFile, this);
                System.out.println("Your account was made successfully \nLogin to your account to use it");
             }else{
                System.out.println("This user name already exsit please pick another one");
             }
             
        }catch(IOException e){
            System.out.println(e);
            System.out.println("Coudnt creat your account");
        }
    }
}

