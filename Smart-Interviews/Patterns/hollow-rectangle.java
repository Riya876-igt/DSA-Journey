import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
        Scanner sc=new Scanner(System.in);
        int c=sc.nextInt();
        int r=sc.nextInt();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(i==0||i==r-1||j==0||j==c-1){
                    System.out.print("*");
                
                }else{
                    System.out.print(" ");

                }
            }System.out.println();
        }
    }
}

Link: https://hive.smartinterviews.in/submission/6ac76090e44f956dcaf82be7
