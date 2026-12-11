// Experiment 9: Iterator and ListIterator interfaces
import java.util.*;

class IteratorListIterator {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Ravi");
        names.add("Kiran");

        System.out.println("Using Iterator (forward):");
        Iterator<String> it = names.iterator();
        while (it.hasNext())
            System.out.println(it.next());

        System.out.println("Using ListIterator (forward):");
        ListIterator<String> lit = names.listIterator();
        while (lit.hasNext())
            System.out.println(lit.next());

        System.out.println("Using ListIterator (backward):");
        while (lit.hasPrevious())
            System.out.println(lit.previous());
    }
}
