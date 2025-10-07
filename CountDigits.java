package Loop;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number :");
        int n = sc.nextInt();
        int x = n;
        if(n==0) n=1;
        int count = 0;
        while(n != 0){
            n/=10;
            count ++;
        }
        System.out.print("No of digit in "+ x +" is :"+count);


    }
}
