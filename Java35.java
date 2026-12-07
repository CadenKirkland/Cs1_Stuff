//CadenK
//demonstrate creating an arraylist and using its various methods to modify it
import java.util.ArrayList;
import java.util.Collections;

public class Java35 {
    public static void main(String[] args) {
        // create an arraylist of fruit strings
        ArrayList<String> fruits = new ArrayList<>();
        //adding elements
        fruits.add ("'Apple"); fruits. add ("'Banana"); fruits. add ("Orange"); fruits.add ("Kiwi");
        System.out.println("Initial ArrayList: " + fruits);
        //adding element at a specific index fruits.add (1, "Mango");
        System.out.println("after adding mango at index 1: " + fruits);
        //accessing elements
        String element = fruits.get(2);
        System.out.println("element at index 2: " + element);
        System.out.println("element at index 2: " + fruits.get(2));
        //modifying an element value at an given index fruits.set(3, "Grapes");
        System.out.println("changing an element value: " + fruits);
        //removing an element fruits. remove (o: "Banana");
        System.out.println("after removing banana: " + fruits);
        //checking if an element exists
        boolean status = fruits.contains ("Mango");
        if (status) {
            System.out.println("mango is present: " + fruits); }
        else {
            System.out.println("mango is not present: " + fruits); }
// getting the size of the arraylist
        System.out.println("the size of the arraylist: " + fruits.size() );
// iterating through the arraylist
        System.out.println("iterating thru the arraylist: "); for (String f: fruits)
        System.out.println("fruit: " + f);
//sorting the Arraylist Collections.sort(fruits);
        System.out.println("sorted arraylist: " + fruits);
//clearing the arraylist fruits.clear();
        System.out.println("empty list: " + fruits);
//checking if arraylist is empty
        boolean result = fruits.isEmpty();
        System.out.println("is arraylist empty: " + result );
        System.out.println("is arraylist empty: " + fruits.isEmpty());

         }
}
