// Experiment 11: Demonstrate byte and character I/O streams
import java.io.*;

class IOStreams {
    public static void main(String[] args) {
        String data = "Welcome to Java I/O Streams";

        // Byte streams
        try (FileOutputStream out = new FileOutputStream("bytefile.txt")) {
            out.write(data.getBytes());
        } catch (IOException e) {
            System.out.println("Byte write error: " + e.getMessage());
        }

        try (FileInputStream in = new FileInputStream("bytefile.txt")) {
            int ch;
            System.out.print("Byte stream output: ");
            while ((ch = in.read()) != -1)
                System.out.print((char) ch);
            System.out.println();
        } catch (IOException e) {
            System.out.println("Byte read error: " + e.getMessage());
        }

        // Character streams
        try (FileWriter writer = new FileWriter("charfile.txt")) {
            writer.write(data);
        } catch (IOException e) {
            System.out.println("Character write error: " + e.getMessage());
        }

        try (FileReader reader = new FileReader("charfile.txt")) {
            int ch;
            System.out.print("Character stream output: ");
            while ((ch = reader.read()) != -1)
                System.out.print((char) ch);
            System.out.println();
        } catch (IOException e) {
            System.out.println("Character read error: " + e.getMessage());
        }
    }
}
