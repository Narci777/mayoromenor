

       import java.util.Scanner;

public class EncontrarelnumMayor {
    public static void main(String[] args) {
        //Definir las variables
        int num1, num2;

        //Definimos el scanner
        Scanner carlos = new Scanner(System.in);
        do {
            //Pedimos los valores y los leo
            System.out.println(" Dame el num1 ");
            num1 = carlos.nextInt();

            System.out.println(" Dame el num2 ");
            num2 = carlos.nextInt();


            //Hacemos que por ej. (num1<num2)
            //Hacemos al reves (num2<num1)
        } while (num1 == num2);
        System.out.println("ambos numeros son iguales");

        if (num1 > num2) {
            System.out.println("El numero  " + num1 + "  es:  mayor que num2 ");

        } else {
            System.out.println("El numero  " + num2 + "  es: mayor que num1 ");

            }
        }
    }
