
import java.util.Scanner;

public class main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        double nota1 = sc.nextDouble();
        double nota2 = sc.nextDouble();
        double notafinal;

        notafinal = nota1 + nota2;

        if ( notafinal >= 60.00 ){
            System.out.printf("NOTA FINAL = %.2f", notafinal);

        } else {
            System.out.printf("NOTA FINAL = %.2f%n",notafinal );
            System.out.println("REPROVADO");
        }

        sc.close();
    }
}