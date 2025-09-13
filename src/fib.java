
import java.util.Scanner;

class fib{

    public static void main(String[]args){

        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        if(n<0){
            n=-n;
        }
        if(n==0){
            System.out.print("Invalid InPut");
            return;
        }
        int a[]=new int[n];
        a[0]=0;
        a[1]=1;
        for(int i=0;i<n-2;i++){
            a[i+2]=a[i]+a[i+1];
        }
        for(int i=0;i<n;i++){
            System.out.print(a[i]);
            if(i!=n-1){
                System.out.print(",");
            }else{
                System.out.print(".");
            }

        }

    }

}