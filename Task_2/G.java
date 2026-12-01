import java.util.Scanner;

public class G {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int q = input.nextInt();

        while (q-- > 0) {
            int n = input.nextInt();

            String s = input.next();
            String t = input.next();

            int[] freq = new int[26];

            for (int i = 0; i < n; i++) {
                freq[s.charAt(i) - 'a']++;
                freq[t.charAt(i) - 'a']--;
            }

            boolean check = true;

            for (int i = 0; i < 26; i++) {
                if (freq[i] != 0) {
                    check = false;
                    break;
                }
            }

            if (check) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}