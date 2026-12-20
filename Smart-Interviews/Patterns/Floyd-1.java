import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int num=1;
        for ( int i=1;i<=n;i++){
            for (int j=1;j<=i;j++ ){
                System.out.print(num+" ");
                num=num+1;
            
            }
            System.out.println();
        }
    }
}

Link: https://hive.smartinterviews.in/submission/6b2758b98554faa73fc44735
