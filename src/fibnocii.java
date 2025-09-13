//import java.util.*;
//public class fibnocii {
//    public static void main(String[]args){
//        Scanner sc = new Scanner(System.in);
//        String s[] = sc.nextLine().split(" ");
//        int a[]= new int[s.length];
//        int max=0;
//        for(int i =0;i<s.length;i++){
//            a[i]=Integer.parseInt(s[i]);
//            if(a[i]>max){
//                max=a[i];
//            }
//        }
//
//
//
//
//
//    }

//}
import java.lang.Math;
import java.util.Scanner;
public class fibnocii {

    static boolean isPerfectSquare(int x) {
        int s = (int) Math.sqrt(x);
        return s * s == x;
    }

    static boolean isFibonacci(int n) {
        return isPerfectSquare(5 * n * n + 4) || isPerfectSquare(5 * n * n - 4);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers (press Ctrl+D or Ctrl+Z to end):");
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (isFibonacci(n)) {
                System.out.print(n + " ");
            }
        }
        sc.close();
        System.out.println();
    }
}
