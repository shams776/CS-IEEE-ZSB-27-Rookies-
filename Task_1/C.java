import java.util.Scanner;
public class C {
    public static void main(String[] args){
        Scanner ss= new Scanner(System.in);
           int n = ss.nextInt();
           for(int i=1; i<=n; i++){
               int rate =ss.nextInt();
               if(rate >= 1900){
                   System.out.println("Division 1");
               }
               else if(rate >= 1600){
                   System.out.println("Division 2");
               }
               else if(rate >= 1400){
                   System.out.println("Division 3");
               }
               else{
                   System.out.println("Division 4");
               }
           }

    }
}
