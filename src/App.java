import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    static User loggedinUser;
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("type help to get guide");
        File maindic= new File("Bank");
        maindic.mkdir();
        File usersdic = new File("Bank\\usersfiles");
        usersdic.mkdir();

        while(sc.hasNextLine()){
            

            String s = sc.next();
            s = (s.toLowerCase()).trim();
            switch (s) {
                
                case "signup":
                    {
                        if(loggedinUser != null){
                            System.out.println("please log out first");
                            break;
                        }
                        System.out.print("Select your user name:");
                        String a = sc.next();
                        System.out.print("Select your user password:");
                        String b1 = sc.next();
                        String b = Password.hashpassword(b1);
                        new User(a , b);
                    }
                    break;

                case "login":
                    if(loggedinUser != null){
                        System.out.println("please log out first");
                        break;
                    }
                        System.out.print("Enter your user name:");
                        String a = sc.next();
                        System.out.print("Enter your user password:");
                        String b1 = sc.next();
                        String b = Password.hashpassword(b1);
                        if (!Bank.checkUsername(a)) {
                        System.out.println("Username dosent exist");
                        break;
                        }
                        
                        loggedinUser = Bank.userInfoReader(a);
                        if(!(b.equals(loggedinUser.password)) ){
                            System.out.println("Wrong password");
                            loggedinUser = null;
                            break;
                        }
                        System.out.println("Logged in successfully");
                    break;
                

                case "balance":
                        if(loggedinUser == null){
                            System.out.println("please login first");
                            break;
                        }
                        //Bank.balanceHistory(loggedinUser);
                        System.out.println("Your current asset is : " + loggedinUser.wealth);
                    break;
                case "deposit":
                        if(loggedinUser == null){
                            System.out.println("please login first");
                            break;
                        }
                        try {
                            System.out.println("Enter amount of money that you want to deposit");
                            int m = sc.nextInt();
                            int prevwealth = loggedinUser.wealth;
                            int currentwealth = loggedinUser.wealth + m;
                            Bank.depositHistory(loggedinUser , m);
                            System.out.println("deposit completed: your prevealth: " +prevwealth+ " ,you current wealth: " +currentwealth);

                        } catch (Exception e) {
                           String s3 = sc.next();
                            if(s3.equals("cancel")){
                                System.out.println("Operation cancled");
                                break;
                            }else{
                                System.out.println("Invalid input");
                            }
                        }
                    
                    

                    break;

                case "history":
                        //System.out.println(Bank.history(loggedinUser));
                        ArrayList<String> history = Bank.historywriter(Bank.history(loggedinUser));
                        for(String hs : history){
                            System.out.println(hs);
                        }

                
            
                break;

                case "withdraw":
                    if(loggedinUser == null){
                        System.out.println("please login first");
                        break;
                    }
                    try {
                        int m = sc.nextInt();
                        if(m > loggedinUser.wealth){
                            System.out.println("not enough cash to withdraw");
                            break;
                        }
                        int prevwealth = loggedinUser.wealth;
                        int currentwealth = loggedinUser.wealth - m;
                        Bank.withdrawtHistory(loggedinUser , m);
                        System.out.println("withdarw completed, your prevealth: " +prevwealth+ " you current wealth: " +currentwealth);

                    } catch (Exception e) {
                    String s3 = sc.next();
                        if(s3.equals("cancel")){
                            System.out.println("Operation cancled");
                            break;
                        }else{
                            System.out.println("Invalid input");
                        }
                    }

                    break;

                case "transfer":
                    System.out.println("Type the account username that you want to transfer money to:");
                    String s2 = sc.next();
                    if(!(Bank.checkUsername(s2))){
                        System.out.println("Username not found");
                        break;
                    }
                    User user2 = Bank.userInfoReader(s2);
                    System.out.println("Eneter amount of money you want to transfer:");
                    int m = 0;
                    try{
                         m = sc.nextInt();
                    }catch(Exception e){
                        System.out.println("invalid input");
                        break;
                    }
                    
                    if(m > loggedinUser.wealth){
                        System.out.println("not enought asset");
                        break;
                    }
                    //loggedinUser.wealth = loggedinUser.wealth - m;
                    Bank.transferHistory(loggedinUser,user2,m);

                    

                    
                    System.out.println("transfer completed");
                break;
                case "deleteuser":
                    File userfile = new File(loggedinUser.username+".txt");
                    userfile.delete();
                    System.out.println("User deleted");
                    loggedinUser = null;
                
                    break;
                case "logout":
                    loggedinUser = null;
                    System.out.println("logged out");
                    break;
                    
                



                case "help":
                System.out.println("to close program type \"closeprogram\"\nto logout type \"logout\"\nto cancel an opration type \"cancel\"\nto delete account type \"deleteuser\"");
                    break;
                case "closeprogram":
                    return;
    

                default:
                System.out.println("This command isnt defined");
                    break;
            }
        }
        sc.close();
    }
}
