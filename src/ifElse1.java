import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d;

        if (a >= b) {
            if (a >= c){
                System.out.println( a + " eh maior");

            } else {
                System.out.println( c + " eh maior");
            }
        } else {
            if ( b >= c) {
                System.out.println(b + " eh maior");
            } else {
                System.out.println( c + " eh maior");
            }
        }


        sc.close();
    }
}