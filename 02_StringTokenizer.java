// Experiment 2: Read integers using StringTokenizer and calculate their sum
import java.util.Scanner;
import java.util.StringTokenizer;

class StringTokenizerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integers separated by spaces:");
        StringTokenizer st = new StringTokenizer(sc.nextLine());

        int sum = 0;
        System.out.println("The integers are:");
        while (st.hasMoreTokens()) {
            int number = Integer.parseInt(st.nextToken());
            System.out.println(number);
            sum += number;
        }

        System.out.println("Sum = " + sum);
        sc.close();
    }
}
