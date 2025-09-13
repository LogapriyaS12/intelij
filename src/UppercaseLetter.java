import java.util.*;
public class UppercaseLetter {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char ch[]=s.toCharArray();
        int n = s.length();
        for(int i =0;i<n;i++){
            if(ch[i]>='A' && ch[i]<='Z'){
                System.out.print(ch[i]);
            }
        }

    }
}
