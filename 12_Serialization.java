// Experiment 12: Serialization and deserialization
import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Serialization {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Anu");

        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            out.writeObject(s1);
            System.out.println("Object serialized");
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
            return;
        }

        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student s2 = (Student) in.readObject();
            System.out.println("Object deserialized");
            System.out.println("ID: " + s2.id);
            System.out.println("Name: " + s2.name);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
    }
}
