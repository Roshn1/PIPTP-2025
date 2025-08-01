import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //23
        System.out.println(sumofdig(n)); //5
    }

    public static int sumofdig(int n){
        if(n==0){
            return 0;
        }
        return (n%10) + sumofdig(n/10);
    
    }
}
