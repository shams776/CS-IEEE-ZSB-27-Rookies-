import java.net.SocketTimeoutException;
import java.sql.SQLOutput;
import java.util.Scanner;
public class A {
    public static void main(String[] args){

        Scanner ss = new Scanner(System.in);
        int weight=ss.nextInt();

        if (weight>2 && weight%2==0){
            System.out.println(" Yes");
        }
        else {
            System.out.println("No");}
    }}
