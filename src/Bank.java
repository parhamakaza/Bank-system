import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Bank {

    public static boolean checkUsername(String name){
        File user = new File("Bank\\usersfiles\\"+ name +".txt");
        if(user.exists()){
            return true;
        }else{
            return false;
        }
    }
    
    public static ArrayList<String> holeFileReader(String username){
        ArrayList<String> file = new ArrayList<>();
        //File userFile = new File(user.username+".txt");
        try(BufferedReader reader = new BufferedReader(new FileReader("Bank\\usersfiles\\"+ username+".txt"))){
            String line;
            while((line = reader.readLine() )!= null){
                file.add(line);
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        return file;
    }
    
    public static void userInfoEditor(User user)throws Exception{
        ArrayList<String> prevfile = holeFileReader(user.username);
        String newInfo = "{\"username\":"+"\""+user.username+"\""+",\"password\":"+"\""+user.password+"\""+",\"wealth\":"+user.wealth+"}";
        prevfile.set(0, newInfo);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Bank\\usersfiles\\"+user.username+".txt"))) {
            for (String line : prevfile) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace(); 
        }
    }
    
    public static User userInfoReader(String userName)throws Exception{
        HashMap<String, String> myHashMap = new HashMap<>();
        Scanner infoRedaer;
        File user = new File("Bank\\usersfiles\\"+userName+".txt");
        infoRedaer = new Scanner(user);
        String info = infoRedaer.nextLine();
        infoRedaer.close();
        myHashMap = JsonParser.jsonReader(info);
        User user23 = new User(myHashMap.get("username") , myHashMap.get("password"),myHashMap.get("wealth"));
        return user23;
    }
    
    /* public static void balanceHistory(User user) throws IOException{ 
        File userFile = new File(user.username+".txt");
        FileWriter writer = new FileWriter(userFile ,true);
        String date = Dategiver.date();
        writer.write("{\"actionT\":balance,\"wealth\":"+user.wealth+","+"date:"+"\""+date+"\""+"}\n");
        
        writer.close(); 
    } */
    
    public static void depositHistory(User user, int money) throws Exception{
        File userFile = new File("Bank\\usersfiles\\"+ user.username +".txt");
        FileWriter writer = new FileWriter(userFile ,true);
        String date = Dategiver.date();
        writer.write("{\"actionT\":\"deposit\"," + "\"amount\":" + money + ",\"date\":" + "\""+date+"\"" + "}\n");
        user.wealth = user.wealth + money;
        userInfoEditor(user);
        writer.close();
    }
    
    public static void withdrawtHistory(User user, int money) throws Exception{
        File userFile = new File("Bank\\usersfiles\\" + user.username + ".txt");
        FileWriter writer = new FileWriter(userFile ,true);
        String date = Dategiver.date();
        writer.write("{\"actionT\":\"withdarw\"," + "\"amount\":" + money + ",\"date\":" + "\"" + date + "\"" + "}\n");
        user.wealth = user.wealth - money;
        userInfoEditor(user);
        writer.close();
    }
   
    public static void transferHistory(User user,User user2 ,int money) throws Exception{
        File userFile = new File("Bank\\usersfiles\\" + user.username+".txt");
        FileWriter writer = new FileWriter(userFile ,true);
        String date = Dategiver.date();
        File user2File = new File("Bank\\usersfiles\\" + user2.username + ".txt");
        FileWriter writer2 = new FileWriter(user2File ,true);
        user.wealth = user.wealth - money;
        user2.wealth = user2.wealth + money;
        writer.write("{\"actionT\":\"sent\"," + "\"amount\":" + money + ",\"user\":" + "\"" + user2.username + "\"" + ",\"date\":" + "\"" + date + "\"" + "}\n");
        writer2.write("{\"actionT\":\"recived\"," + "\"amount\":" + money + ",\"user\":" + "\"" + user.username + "\"" + ",\"date\":" + "\"" + date + "\"" + "}\n");
        userInfoEditor(user);
        userInfoEditor(user2);
        writer.close();
        writer2.close();
    }

    
    public static ArrayList<HashMap<String,String>> history(User user){
        ArrayList<String> history = new ArrayList<>(holeFileReader(user.username)); 
        ArrayList<HashMap<String,String>> history2 = new ArrayList<>(); 
        HashMap <String,String> mymap = new HashMap<>();
        //ArrayList<String> history2 = holeFileReader(user.username);
        history.remove(0);
        for(String s : history){
            mymap = JsonParser.jsonReader(s);
            history2.add(mymap);
        }
        return history2;
    }
    
    
    private static String depositH(HashMap<String , String> map){
        String money = map.get("amount");
        String date = map.get("date");
        String m = "The amount of "+ money +" was deposited into the account at " + date;
        return m;
    }
    
    
    private static String withdrawH(HashMap<String , String> map){
        String money = map.get("amount");
        String date = map.get("date");
        String m = "The amount of "+ money +" was withdrawn from the account at " + date;
        return m;
    }
    
    private static String sentH(HashMap<String , String> map){
        String money = map.get("amount");
        String date = map.get("date");
        String user2 = map.get("user");
        String s = "the amount of " + money + " was sent to " + user2 + " at " + date;
        return s;
    }

    private static String reciveH(HashMap<String , String> map){
        String money = map.get("amount");
        String date = map.get("date");
        String user2 = map.get("user");
        String s = "the amount of " + money + " was recived from " + user2 + " at " + date;
        return s;
    }
    public static ArrayList<String> historywriter(ArrayList<HashMap<String,String>> history){
        ArrayList<String> historyshow = new ArrayList<>();
        for(HashMap<String,String> map : history ){
           String action = map.get("actionT");
            switch (action) {
                case "deposit":
                    String s = depositH(map);
                    historyshow.add(s);
                    break;
                case "withdraw":
                    s= withdrawH(map);
                    historyshow.add(s);
                    break;
                case "sent":
                    s = sentH(map);
                    historyshow.add(s);
                    break;
                case "recived":
                    s = reciveH(map);
                    historyshow.add(s);
                    break;
                default:
                    break;
            }
        





        }
        return historyshow;
    }


    




}



