import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Member extends User{
    private String name;
    private int points;

    public Member(String username, String password, String name, int points){
        super(username, password);
        this.name = name;
        this.points = points;
    }

    public void addPoint(int amount){
        points += amount;
    }

    public void usePoint(int point){
        points -= point;
    }

    public int getPoint(){
        return points;
    }

    public void updateInfo(String phone, int newPoints) throws IOException {
        Scanner reader = new Scanner(new File("src/user.txt"));
        StringBuilder newData = new StringBuilder();
        boolean found = false;

        while (reader.hasNext()){
            String line = reader.nextLine();
            String[] data = line.split(",");

            if(data.length >= 4 && data[0].trim().equals(phone)){
                line = data[0].trim() + "," + data[1].trim() + "," + data[2].trim() + "," + newPoints;
                found = true;
            }
            newData.append(line).append("\n");
        }

        reader.close();

        if(found){
            PrintWriter writer = new PrintWriter("src/user.txt");
            writer.print(newData);
            writer.close();
        }
    }

    public void setPoints(int points){
        this.points = points;
    }

    @Override
    public String displayInfo() {
        return "Name: " + name + "\n" +
                "Phone number: " + getUsername() + "\n" +
                "Point: " + getPoint();
    }

    public void registerMember(String username, String password, String name) throws IOException{
        name = name.trim().replace(" ", "-");

        PrintWriter writer = new PrintWriter(new FileWriter("src/user.txt", true));
        writer.println(username + "," + password + "," + name + "," + 0);
        writer.close();
    }

    public Member isExistingMember(String username) throws IOException{
        Scanner reader = new Scanner(new File("src/user.txt"));
        while (reader.hasNext()){
            String[] data = reader.nextLine().split(",");
            if (data.length >= 4 && username.equals(data[0].trim())){
                reader.close();
                return new Member(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        Integer.parseInt(data[3].trim())
                );
            }
        }
        reader.close();
        return null;
    }

    public String getName() {
        return name;
    }

    @Override
    public String getUsername() {
        return super.getUsername();
    }
}