import java.util.Scanner;
public class E {
public static void main(String[]args){
    Scanner ss = new Scanner(System.in);
    int n = ss. nextInt();
    String word="codeforces";
    for(int i=1; i<=n; i++){
        char c = ss.next().charAt(0);
        if(word.contains(String.valueOf(c))){
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}}
