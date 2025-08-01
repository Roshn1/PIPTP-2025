import java.util.Scanner;

public class exercise5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fn(n);


    }

    public static void fn(int n){
        if(n == 0){
            return;
        }
        fn(n-1);
        System.out.print(n + " ");
        fn(n-1);
       
    }
}
