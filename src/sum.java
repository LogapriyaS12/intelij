import java.util.*;
public class sum {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        while(n>=10){
            int sum =0;
            while(n>0){
                //n=n%10;
                sum+=n%10;
                n=n/10;
            }
            n=sum;
        }
        System.out.print(n);
    }
}
