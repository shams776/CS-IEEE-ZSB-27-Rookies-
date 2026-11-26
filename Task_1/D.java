import java.util.Scanner;
public class D {
    public static void main(String[]args) {
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        for (int i = 1; i <= n; i++) {
            int a = ss.nextInt();
            int b = ss.nextInt();
            int c = ss.nextInt();

            if (b + c == a || c + a == b || a + b == c) {
                System.out.println("Yes");
            } else {
                System.out.println("no");
            }
        }


    }}


