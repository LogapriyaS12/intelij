import java.util.*;
public class PrimePairs {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=2;i<=n;i++){
            int f=0;
            for(int j=2;j<=Math.sqrt(i);j++){
                if(i%j==0){
                    f=1;
                    break;
                }
            }
            if(f==0) {
                res.add(i);
            }
        }
        int count=0;
        for(int i=0;i<res.size();i++){
            int c=res.get(i);
            if(res.contains(c+6)){
                count++;
            }
        }
        if(count==0){
            System.out.print("not a prime pairs");
            return;
        }
        else{
            System.out.print(count);
        }

    }

}
