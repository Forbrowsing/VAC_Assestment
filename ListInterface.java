import java.util.ArrayList;
import java.util.List;

public class ListInterface {
    public static void main(String args[]) { // Fixed typo: Sting -> String

        List<String> li = new ArrayList<>();

        li.add("Java");
        li.add("Python");
        li.add("DSA");
        li.add("C++");

        System.out.println("Elements of List are:");

        for (String s : li) {
            System.out.println(s);
        }
    }
}