import java.util.*;
public class SumUntilSingleDigit {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int sum=0;
        int t=n;
        while(n>9){
            while(t>0){
                int ld=t%10;
                sum+=ld;
                t=t/10;
            }
            t = sum;
        }
        System.out.print(t);

    }
}
