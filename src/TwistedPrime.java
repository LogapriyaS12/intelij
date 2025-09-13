import java.util.*;
public class TwistedPrime {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int f =0;
        for(int i =2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                f =1;
                break;
            }
        }
        int res=0;
        int t =n;
        //rev
        if(f ==0){
            while(n!=0){
                int ld=n%10;
                res = res * 10+ld;
                n=n/10;

            }
            //check prime or not
            boolean found= false;
            for(int i =2;i<Math.sqrt(res);i++) {
                if(res%i==0){
                  found=true;
                  break;
                }
            }
            //check it
            if(!found && res>1){
                System.out.print("Twisted Prime");
            }
            else{
                System.out.print("Not Twisted Prime");
            }
        }
        else{
            System.out.print("Not Prime");
        }
    }
}
