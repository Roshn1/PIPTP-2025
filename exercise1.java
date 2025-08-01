import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fc(n));

    }
    public static int fc(int n){
        if(n <= 1){
            return n;
        }
        else if(n % 2 == 0){
            return n + fc(n/2);
        }
        else{
            
            return fc((n+1)/2) + fc((n-1)/2);
        }
    }
}
