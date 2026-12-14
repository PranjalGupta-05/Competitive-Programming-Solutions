import java.util.*;

public class Colourblindness_1722B {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            String s1=sc.next();
            String s2=sc.next();
            boolean flag=true;
            for(int i=0;i<n;i++){
                if(s1.charAt(i)=='R' && s2.charAt(i)=='G' || s1.charAt(i)=='G' && s2.charAt(i)=='R' || s1.charAt(i)=='R' && s2.charAt(i)=='B' || s1.charAt(i)=='B' && s2.charAt(i)=='R'){
                    flag=false;
                    break;
                }
            }
            if(flag){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}