import java.util.*;

public class ChewbaccaandNumber_514A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            int digit=c-'0';
            if(digit>4 && !(i==0 && digit==9)){
                sb.append(9-digit);
            }
            else{
                sb.append(digit);
            }
        }
        if(sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        System.out.println(sb.toString());
    }
}
