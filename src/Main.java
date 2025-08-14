import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {            Scanner scan = new Scanner(System.in);

        //Ejercicio 1
            System.out.println("Ingrese un numero entero: ");
            Scanner scan = new Scanner(System.in);
            int numero = scan.nextInt();
            scan.nextLine();
            numero = numero + 77;
            System.out.println(numero);
            numero = 3;
            System.out.println(numero);
            numero = numero * 2;
            System.out.println(numero);

        //Ejercicio 2
            System.out.println("Ingrese un numero entero: ");
            int numero2 = scan.nextInt();
            scan.nextLine();
            if (numero2 % 2 == 0)
            {
                System.out.println("El numero es par");
            }
            else
            {
                System.out.println("El numero es impar");
            }

        //Ejercicio 3
            System.out.println("Ingrese un numero entero: ");
            int numero3 = scan.nextInt();
            scan.nextLine();
            if (numero3 > 0)
            {
                System.out.println("El numero es positivo");
            }
            else if (numero3 < 0)
            {
                System.out.println("El numero es negativo");
            }
            else
            {
                System.out.println("El numero es cero");
            }

        //Ejercicio 4
            System.out.println("Ingrese un caracter: ");
            char caracter = scan.next().charAt(0);
            int ascii = (int) caracter;
            System.out.println(ascii);

        //Ejercicio 5
            System.out.println("Ingrese un numero entero: ");
            int numero4 = scan.nextInt();
            scan.nextLine();
            if (numero4 > 0)
            {
                System.out.println("El numero es positivo");
            }
            else if (numero4 < 0)
            {
                System.out.println("El numero es negativo");
            }
            else
            {
                System.out.println("El numero es cero");
            }

            if (numero4 % 2 == 0)
            {
                System.out.println("El numero es par");
            }
            else
            {
                System.out.println("El numero es impar");
            }

            if (numero4 % 5 == 0)
            {
                System.out.println("El numero es multiplo de 5");
            }
            else
            {
                System.out.println("El numero no es multiplo de 5");
            }

            if (numero4 % 10 == 0)
            {
                System.out.println("El numero es multiplo de 10");
            }

            if (numero > 100)
            {
                System.out.println("El numero es mayor a 100");
            }
            else if (numero < 100)
            {
                System.out.println("El numero es menor a 100");
            }
            else
            {
                System.out.println("El numero es igual a 100");
            }

            //Ejercicio 6
                System.out.println("Ingrese su nombre: ");
                String nombre = scan.nextLine();
                System.out.println("Buenos dias, " + nombre + "!");

            //Ejercicio 7
                System.out.println("Ingrese una velocidad en km/h: ");
                double velocidad = scan.nextDouble();
                scan.nextLine();
                double metrosPorSegundo = velocidad*1000 / 3600;
                System.out.println("La velocidad en metros por segundo es: " + metrosPorSegundo);

            //Ejercicio  8
                System.out.println("Ingrese un numero entero de 3 digitos: ");
                int numero5 = scan.nextInt();
                scan.nextLine();
                int centenas = numero5 / 100;
                int decenas = (numero5 / 10) % 10;
                int unidades = numero5 % 10;
                System.out.println("Centenas: " + centenas);
                System.out.println("Decenas: " + decenas);
                System.out.println("Unidades: " + unidades);

            //Ejercicio  9




    }
}