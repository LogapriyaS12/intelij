import java.util.*;
public class PrimeOrNot {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int f=0;
    for(int i=2;i<=Math.sqrt(n);i++){
        if(n%i==0){
            f=1;
            break;
        }
    }
    if(f==1){
        System.out.print("np");
    }
    else{
        System.out.print("prime");
    }

}
}