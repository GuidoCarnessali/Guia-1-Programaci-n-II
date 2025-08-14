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
                System.out.println("Ingrese un numero de 5 digitos: ");
                int numero6 = scan.nextInt();
                scan.nextLine();
                int diezMiles = numero6 / 10000;
                int centenas2 = numero6 / 100 % 10;
                int unidades2 = numero6 % 10;
                System.out.println(diezMiles);
                System.out.println(centenas2);
                System.out.println(unidades2);

            //Ejercicio 10
        System.out.println("Ingrese una hora: ");;
        int hora = scan.nextInt();
        scan.nextLine();
        System.out.println("Ingrese unos minutos: ");;
        int minutos = scan.nextInt();
        scan.nextLine();
        System.out.println("Ingrese unos segundos: ");
        int segundos = scan.nextInt();
        scan.nextLine();

        if (hora < 24 && minutos < 60 && segundos < 60)
        {
            System.out.println("Son las: " + hora + ":" + minutos + ":" + segundos);
        }
        else{

            System.out.println("La hora que ingresaste no es existente. ");
        }

        //Ejercicio 11
        System.out.println("Ingrese su nombre: ");
        String nombre = new String(scan.nextLine());
        System.out.println("Ingrese su edad: ");
        int edad = scan.nextInt();
        scan.nextLine();
        System.out.println("Ingrese su salario: ");
        float salario = scan.nextFloat();
        if (edad < 16){
            System.out.println("No tienes la edad suficiente para trabajar");
        }else if (edad >= 19 && edad <= 50){
            salario = (float) (salario + salario * 0.05);
            System.out.println("Su salario es de: " + salario);
        }else if(edad > 50 && edad <= 60){
            salario = (float) (salario + salario * 0.1);
            System.out.println("Su salario es de: " + salario);
        }else if (edad > 60){
            salario = (float) (salario + salario * 0.15);
            System.out.println("Su salario es de: " + salario);
        }else if (edad > 16 && edad < 19){
            System.out.println("Su salario es de: " + salario);
        }

        //Ejercicio 12
            int [] arreglo = new int[10];
            int length = arreglo.length;

            int i=0;
            while (i < length)
            {
                    System.out.println("Ingrese un numero: ");
                    arreglo[i] = scan.nextInt();
                    scan.nextLine();
                    i++;
            }
            int j=0;
            int sumatoria = 0;
            while (j < length)
            {
                sumatoria = sumatoria + arreglo[j];
                j++;

            }
                System.out.println("Sumatoria: " + sumatoria);
                float promedio = sumatoria/length;
                System.out.println("Promedio: " + promedio);


        //Ejercicio 13
        System.out.println("Ingrese un numero mayor a 0: ");
        int numeroMayorAcero = scan.nextInt();
        scan.nextLine();
        int sumatoria2 = 0;

        while (numeroMayorAcero != 0){

            sumatoria2 = sumatoria2 + numeroMayorAcero;
            numeroMayorAcero--;

        }

        System.out.println(sumatoria2);


        //Ejercicio 14
        int d=0;
        double [] arregloDias = new double[10];
        while (d < 10)
        {
            System.out.println("Ingrese una temperatura: ");
            arregloDias[d] = scan.nextInt();
            scan.nextLine();
            d++;
        }
        int maxTemp = 0;
        int minTemp = (int) arregloDias[0];
        for (int i=0; i<d; i++){

            if (maxTemp < arregloDias[i]){
                maxTemp = (int) arregloDias[i];
            }
        }

        for (int i=0; i<d; i++){

            if (minTemp > arregloDias[i]){
                minTemp = (int) arregloDias[i];
            }
        }

        int sumatoriaTemp = 0;
        int p=0;
        float promedio = 0;
        while (p < 10){

            sumatoriaTemp = sumatoriaTemp + (int) arregloDias[p];
            p++;
        }

        promedio = (float) sumatoriaTemp /10;

        System.out.println("Temperatura maxima: " + maxTemp);
        System.out.println("Temperatura minima: " + minTemp);
        System.out.println("Temperatura promedio: " + promedio);

    }
}