import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class User {
    private String username;
    private String password;

    public User(String username, String password){
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) throws IOException {
        Scanner reader = new Scanner(new File("src/user.txt"));

        while (reader.hasNext()){
            String[] data = reader.nextLine().split(",");
            if(data.length >= 2){
                if(username.equals(data[0].trim()) &&
                        password.equals(data[1].trim()) &&
                        !data[1].trim().equals("000000")){
                    reader.close();
                    return true;
                }
            }
        }

        reader.close();
        return false;
    }

    public void logout(){
        username = null;
    }

    public String displayInfo(){
        return "Username: " + username;
    }

    public String getUsername(){
        return username;
    }
}