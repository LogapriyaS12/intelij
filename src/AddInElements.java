import java.util.*;
public class AddInElements {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        int ele = sc.nextInt();
        int sum=0;
        int t=ele;
        while(t!=0){
            int ld=t%10;
            sum=sum*10+ld;
            sum+=n;
            t=t/10;
        }
        System.out.print(sum);
    }
}
