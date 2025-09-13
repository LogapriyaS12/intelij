import java.util.*;
public class rearrangePosNeg {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int res[]=new int[n];
        int pos=0;
        int neg=1;

        for(int i=0;i<n;i++){
            if(a[i]<0){
                res[pos]=a[i];
                pos+=2;
            }
            else{
                res[neg]=a[i];
                neg+=2;
            }
        }
        for(int num:res){
            System.out.print(num+" ");
        }
    }
}
