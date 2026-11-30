// Create an ArrayList<Integer>.
// Add 5, 10, 15.
// Print the list.
// Print the second element.
// Change 10 to 100.
// Print the list.
// Remove the first element.
// Print the final list.


import java.util.*;
public class ArrayListDemo {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        ArrayList<Integer> list= new ArrayList<>();

        list.add(5);
        list.add(10);
        list.add(15);

        System.out.println(list);

        System.out.println(list.get(1));

        list.set(1,100);

        System.out.println(list);

        list.remove(0);

        System.out.println(list);
    }
}

