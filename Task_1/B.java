import java.util.Scanner;
public class B {
    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        int count = 0;
        for (int i = 1; i <= n; i++) {
            int a = ss.nextInt();
            int b = ss.nextInt();
            int c = ss.nextInt();
            if (a + b + c >= 2) {
                count++;
            }
        }
        System.out.println( count );
    }
}
