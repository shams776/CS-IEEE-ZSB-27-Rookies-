import java.util.Scanner;
public class G{
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            int h = input.nextInt();
            int  w= input.nextInt();

            int r1 = 0, c1 = 0;
            int r2 = 0, c2 = 0;
            int count = 0;

            for (int i = 0; i < h; i++) {
                String s = input.next();

                for (int j = 0; j < w; j++) {
                    if (s.charAt(j) == 'o') {
                        if (count == 0) {
                            r1 = i;
                            c1 = j;
                        } else {
                            r2 = i;
                            c2 = j;
                        }

                        count++;
                    }
                }
            }

            int result = Math.abs(r1 - r2) + Math.abs(c1 - c2);

            System.out.println(result);
        }
    }

