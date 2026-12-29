import java.util.*;

public class CaseoftheZerosandOnes_556A {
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
        int zeros=0, ones=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='0') zeros++;
            else ones++;
        }
        System.out.println(Math.abs(zeros-ones));
    }
}