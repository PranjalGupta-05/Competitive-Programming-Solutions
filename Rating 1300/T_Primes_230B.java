import java.util.Scanner;

public class T_Primes_230B {
    public static boolean isPrime(long n){
        if(n<2) return false;
        for(long i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        StringBuilder sb=new StringBuilder();
        while(n-- >0){
            long num=scanner.nextLong();
            long root=Math.round(Math.sqrt(num));
            if(root*root==num && isPrime(root)){
                sb.append("YES ");
            }
            else{
                sb.append("NO ");
            }
        }
        System.out.print(sb);
    }
}