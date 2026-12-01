import java.util.Scanner;

public class UglyNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<=0){
            System.out.print("False");
        } 
        while(n % 2 ==0){
            n /= 2;
        }
        while(n % 3 == 0){
            n /=3;
        }
        while(n % 5 ==0){
            n /= 5;
        }
        System.out.print(n == 1);
    }
}