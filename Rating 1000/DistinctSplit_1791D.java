import java.util.*;

public class DistinctSplit_1791D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            int[] leftFreq=new int[26];
            int[] rightFreq=new int[26];
            int rightDistinctCount=0;   
            int leftDistinctCount=0;
            for(int i=0;i<n;i++){   
                int idx = s.charAt(i) - 'a';
                if (rightFreq[idx] == 0) {
                    rightDistinctCount++;
                }
                rightFreq[idx]++;
            }
            
            int ans=0;
            for(int i=0;i<=n-2;i++){
                int leftCharIndex=s.charAt(i)-'a';
                leftFreq[leftCharIndex]++;
                if(leftFreq[leftCharIndex]==1){
                    leftDistinctCount++;
                }
                rightFreq[leftCharIndex]--;
                if(rightFreq[leftCharIndex]==0){
                    rightDistinctCount--;
                }
                ans=Math.max(ans, leftDistinctCount+rightDistinctCount);
            }
            System.out.println(ans);
        }
    }
}