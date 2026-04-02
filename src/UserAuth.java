import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;


public class UserAuth{
    public static final String data = "Userpart1.txt";
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("1. Register\n2. Login\n3. Exit");
            System.out.println("Choose an option:");
            String choice = sc.nextLine().trim();
            switch(choice){
                case "1" -> register();
                case "2" -> login();
                case "3" -> System.out.println("Goodbye");
            }
        }
    }
    public static void writeData(String user, String pass){
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(data, true));
            bw.write(user+","+pass);
            bw.newLine();
            bw.flush();
        } catch (IOException ex) {
            System.getLogger(UserAuth.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public static HashMap<String, String> readData(){
        HashMap<String, String> users = new HashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(data));
            String line;
            try {
                while((line = br.readLine()) !=null){
                    String[] parts = line.split(",", 2);
                    users.put(parts[0], parts[1]);
                }
            } catch (IOException ex) {
                System.getLogger(UserAuth.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } catch (FileNotFoundException ex) {
            System.getLogger(UserAuth.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return users;
    }
    private static void register() {
        HashMap<String, String> users = readData();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the username");
        String user = sc.nextLine().trim();
        if(user.isEmpty()){
            System.out.println("Username cannot be empty");
        }
        System.out.println("Enter the password");
        String pass = sc.nextLine().trim();
        if(pass.isEmpty()){
            System.out.println("Password cannot be empty");
        }
        if(users.containsKey(user) && users.containsValue(pass)){
            System.out.println("The username already exist, login");
        }
        users.put(user, pass);
        writeData(user, pass);
        System.out.println("User added sucessfully");
    }

    private static void login() {
        HashMap<String, String> users = readData();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your username:");
        String user = sc.nextLine().trim();
        System.out.println("Enter your password:");
        String pass = sc.nextLine().trim();
        if(users.containsKey(user) && users.containsValue(pass)){
            System.out.println("User successfully logged in!!");
            
        }else{
            System.out.println("No such record in our storage!");
        }
    }
}