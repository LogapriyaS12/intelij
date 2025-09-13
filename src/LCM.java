import java.util.*;
public class LCM {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        if(n<=0 || n>=10){
            System.out.print("Invalid Array Size");
        }
        int arr[]=new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int lcm = arr[0];
        for(int i =0;i<n;i++){
            int a = lcm;
            int b = arr[i];
            int max =Math.max(a,b);
            while(true) {
                if (max % a == 0 && max % b == 0) {
                    lcm = max;
                    break;
                }
                max++;
            }
        }
        System.out.print(lcm);
    }
}
