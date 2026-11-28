import java.util.*;

public class Lecture_499B {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        String[][] a=new String[m][2];
        for(int i=0;i<m;i++){
            for(int j=0;j<2;j++){
                a[i][j]=sc.next();
            }
        }
        String[] b=new String[n];
        for(int i=0;i<n;i++){
            b[i]=sc.next();
        }
        String[] c=new String[n];
        for(int i=0;i<n;i++){
            String s=b[i];
            for(int j=0;j<m;j++){
                if(s.equals(a[j][0]) || s.equals(a[j][1])){
                    if(a[j][0].length()<=a[j][1].length()){
                        c[i]=a[j][0];
                    }
                    else{
                        c[i]=a[j][1];
                    }
                    break;
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(c[i]+" ");
        }
        System.out.println();
    }
}