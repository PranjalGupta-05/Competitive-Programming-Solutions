import java.util.*;

public class MagicNumbers_320A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=s.length();
        boolean flag=true;
        for(int i=0;i<n;i++){
            if(s.charAt(i)!='1' && s.charAt(i)!='4'){
                flag=false;
                break;
            }
            else if(s.charAt(i)=='1' && i<n-1 && s.charAt(i+1)=='4'){
                if(i<n-2 && s.charAt(i+2)=='4'){
                    i+=2;
                }
                else{
                    i++;
                }
            }
            else if(s.charAt(i)=='4' && (i==0 || s.charAt(i-1)!='1')){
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