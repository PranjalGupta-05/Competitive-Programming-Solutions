import java.util.*;

public class PrimaryTask_2000A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            String a=sc.next();
            if(a.length()<3){
                System.out.println("No");
            }
            else{
                int num = Integer.parseInt(a.substring(2));
                if(a.charAt(0)=='1' && a.charAt(1)=='0' && (num>2)){
                    System.out.println("Yes");
                }
                else{
                    System.out.println("No");
                }
            }
        }
    }
}
