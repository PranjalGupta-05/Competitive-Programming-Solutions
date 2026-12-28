import java.util.*;

public class CaseoftheZerosandOnes_556A {
    public static int helper(String s){
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)!=s.charAt(i+1)){
                s=s.substring(0,i)+s.substring(i+2);
                return helper(s);
            }
        }
        return s.length();
    }
    public static void main(String[] args) {
        //TLE
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // String s=sc.next();
        // boolean flag=true;
        // while(flag){
        //     flag=false;
        //     for(int i=0;i<s.length()-1;i++){
        //         if(s.charAt(i)!=s.charAt(i+1)){
        //             s=s.substring(0,i)+s.substring(i+2);
        //             flag=true;
        //         }
        //     }
        // } 
        // System.out.println(s.length());

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=sc.next();
        System.out.println(helper(s));
    }
}