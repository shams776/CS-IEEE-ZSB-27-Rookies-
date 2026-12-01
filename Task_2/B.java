import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String s = input.nextLine();

        boolean check = true;

        for (int i = 1; i < s.length(); i++) {
            if (Character.isLowerCase(s.charAt(i))) {
                check = false;
                break;
            }
        }

        if (check) {
            for (int i = 0; i < s.length(); i++) {
                if (Character.isUpperCase(s.charAt(i))) {
                    s = s.substring(0, i) + Character.toLowerCase(s.charAt(i)) + s.substring(i + 1);
                } else {
                    s = s.substring(0, i) + Character.toUpperCase(s.charAt(i)) + s.substring(i + 1);
                }
            }
        }

        System.out.println(s);
    }
}