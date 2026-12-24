import java.util.*;

public class NoTrace_2305E {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int sign=1;
            long sum=0;
            long ans=0;
            HashMap<String, Long> map=new HashMap<>();
            map.put("1 0", 1L);
            while(n-- >0){
                 char c=sc.next().charAt(0);
                if(c=='T'){
                    long x=sc.nextInt();
                    sum+=x;
                }
                else if(c=='S'){
                    sign=-sign;
                    sum=-sum;
                }
                String key=sign+" "+sum;
                ans+=map.getOrDefault(key, 0L);
                map.put(key, map.getOrDefault(key, 0L)+1);
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
