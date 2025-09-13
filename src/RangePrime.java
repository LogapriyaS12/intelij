import java.util.*;
public class RangePrime {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    //int f=0;
    for(int i=n;i<m;i++){
        int f=0;
        for(int j =2;j*j<=i;j++){
            if(i%j==0){
                f=1;
                break;
            }
        }
        if(f==0){
            System.out.print(i+" ");
        }
    }

}
}
