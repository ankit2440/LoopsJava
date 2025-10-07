package Loop;

import java.util.Scanner;
import java.util.stream.IntStream;

public class OddNoDivisibleBy_3ANDtable {
//    public static void main(String[] args) {
//        for (int i = 1; i <=100 ; i=i+2) {
//           if(i%3==0) System.out.print(i+" ");
//    }
//}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int x = sc.nextInt();
        for(int j=1 ; j<=10 ; j++){
            System.out.println(j*x+" ");
        }
    }
}
