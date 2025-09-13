//import java.util.*;
//public class uniqueElement {
//    public static void main(String[]args) {
//
//        int a[] = {2, 3, 4, 5, 5, 4};
//        int un = 0;
//        for (int i : a) {
//            un ^= i;
//        }
//        System.out.print(un);
//    }
//}
import java.util.*;
public class uniqueElement {
    public static void main(String[] args) {
        int[] arr = {1, 4, 5, 5, 3, 4, 3};  // only 3 is unique
        int unique = 0;

        for (int num : arr) {
            unique ^= num;
        }

        System.out.println("Unique element: " + unique);
    }
}
