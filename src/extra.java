import java.util.Scanner;

public class extra {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        double A = sc.nextDouble();
        double B = sc.nextDouble();
        double C = sc.nextDouble();
        double x1, x2;
        double delta;

        if ( A == 0){
            System.out.printf("Impossível calcular");
        } else {
            delta = Math.pow(B , 2) - 4 * A * C;

            if ( delta < 0) {
                System.out.printf("Impossível calcular");
            }
            else {
                x1 = (- B + Math.sqrt(delta) / (2 * A));
                x2 = (- B - Math.sqrt(delta) / ( 2 * A));

                System.out.printf("X1 = %.5f%n", x1);
                System.out.printf("X2 = %.5f%n", x2);
            }

        }


        sc.close();
    }
}
