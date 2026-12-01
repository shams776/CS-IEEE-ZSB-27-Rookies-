import java.util.Scanner;

public class A{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int t = input.nextInt();

        while (t-- > 0) {
            int n = input.nextInt();
            String s = input.next();

            boolean[] visited = new boolean[26];
            int count = 0;

            for (int i = 0; i < n; i++) {
                int index = s.charAt(i) - 'A';

                if (visited[index] == false) {
                    count += 2;
                    visited[index] = true;
                } else {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}