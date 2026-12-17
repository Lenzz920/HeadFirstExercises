package serialization.practice;

import java.io.*;

public class Session implements Serializable {

    Category category;
    int minutes;
    transient String note;
    static final long serialVersionUID = 1L;
    int breaks;

    Session(Category category, int minutes, String note) {
        this.category = category;
        this.minutes = minutes;
        this.note = note;
        System.out.println("note constructor ran");
    }
    Session(Category category, int minutes) {
        this(category, minutes, null);
    }

    public static void main(String[] args) {
        load();
    }

    public static void save() {
        try{
            FileOutputStream fileStream = new FileOutputStream("session.ser");
            ObjectOutputStream os = new ObjectOutputStream(fileStream);
            os.writeObject(new Session(new Category("Study"), 45));
            os.writeObject(new Session(new Category("Work"), 120, "hey"));
            os.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void load() {
        try{
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("session.ser"));
            Session s1 = (Session) inputStream.readObject();
            Session s2 = (Session) inputStream.readObject();
            inputStream.close();

            System.out.println(s1.category.name + " " + s1.minutes + " " + s1.note);
            System.out.println(s2.category.name + " " + s2.minutes + " " + s2.note);
            //System.out.println(s2.note.length()); null

        } catch (IOException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }

}
