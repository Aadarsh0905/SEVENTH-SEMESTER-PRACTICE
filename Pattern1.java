package SeventhSemPractice.Pattern;

import java.util.*;

public class Pattern2 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n=in.nextInt();
        System.out.println("The applied pattern is: ");
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
