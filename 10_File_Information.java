// Experiment 10: Display file information
import java.io.File;
import java.util.Scanner;

class FileInformation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name: ");
        File file = new File(sc.nextLine());

        System.out.println("Exists: " + file.exists());
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
        System.out.println("Type: " + (file.isDirectory() ? "Directory" :
                           file.isFile() ? "Regular file" : "Unknown"));
        System.out.println("Length: " + file.length() + " bytes");
        sc.close();
    }
}
