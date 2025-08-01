import java.util.Scanner;

public class exercise4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //2
        int m = sc.nextInt(); //7
        System.out.println(g(n ,m)); //139
    }
    public static int g(int x , int y){
        if(x == y){
            return x * y;
        }
        return g(x , (x+y)/2) + g((x+y)/2+1 , y);
    }
}
