import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //5
        int m = sc.nextInt(); //3
        System.out.println(f(n , m));  //10

    }
    public static int f(int x , int y){
        if(y == 0 || y == x){
            return 1;
        }
        return f(x-1 , y) + f(x-1 , y-1);
    }
}
