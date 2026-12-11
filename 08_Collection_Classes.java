// Experiment 8: ArrayList, LinkedList, TreeMap and HashMap
import java.util.*;

class CollectionClasses {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Mango");
        System.out.println("ArrayList: " + arrayList);

        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Red");
        linkedList.add("Blue");
        System.out.println("LinkedList: " + linkedList);

        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "Three");
        treeMap.put(1, "One");
        treeMap.put(2, "Two");
        System.out.println("TreeMap (sorted keys): " + treeMap);

        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(101, "Ravi");
        hashMap.put(102, "Priya");
        System.out.println("HashMap: " + hashMap);
    }
}
