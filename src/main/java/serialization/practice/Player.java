package serialization.practice;

import java.io.*;

public class Player implements Serializable {
    String name;
    int level;

    Player(String name, int level) {
        this.name = name;
        this.level = level;
    }

    public static void main(String[] args) {
        try{
            FileOutputStream fileStream = new FileOutputStream("player.ser");
            ObjectOutputStream os = new ObjectOutputStream(fileStream);
            os.writeObject(new Player("Ana", 7));
            os.close();
        } catch(IOException ex) {
            ex.printStackTrace();
        }

        try{
            ObjectInputStream is = new ObjectInputStream(new FileInputStream("player.ser"));
            Player restored = (Player) is.readObject();
            is.close();
            System.out.println(restored.name + " " + restored.level);
        } catch(IOException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }
}
