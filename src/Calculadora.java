import java.security.spec.ECField;
import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);


        while(true) {
            try {
                mostrarMenu();
                var operacion = Integer.parseInt(consola.nextLine());

                if (operacion >= 1 && operacion <= 4) {
                    ejecutarOperacion(operacion, consola);
                } else if (operacion == 5) {
                    System.out.println("Hasta luego");
                    break;
                } else {
                    System.out.println("opcion erronea" + operacion);
                }
            } // end try
            catch (Exception e){
                System.out.println("ocurrio un error " + e.getMessage());
            }
        }
    }


    private static void mostrarMenu() {
        System.out.println(" \n *** Calculadora *** ");
        System.out.println("""
                        \n
                        1. Suma
                        2. Resta
                        3. Multiplicacion
                        4. Division
                        5. Salir
                        """);
        System.out.println(" selecciona una opcion:");
    }

    private static void ejecutarOperacion(int operacion, Scanner consola){

        System.out.println("Introduce el operador 1:");
        var operador1 = Double.parseDouble(consola.nextLine());
        System.out.println("Introduce el operador 2:");
        var operador2 = Double.parseDouble(consola.nextLine());

        Double resultado;

        switch (operacion) {
            case 1 -> {
                resultado = operador1 + operador2;
                System.out.println("resultado de suma: " + resultado);
            }

            case 2 -> {
                resultado = operador1 - operador2;
                System.out.println("resultado de resta: " + resultado);
            }

            case 3 -> {
                resultado = operador1 * operador2;
                System.out.println("resultado de multiplicacion: " + resultado);
            }

            case 4 -> {
                resultado = operador1 / operador2;
                System.out.println("resultado de division: " + resultado);
            }
            default -> System.out.println("opcion no correcta " + operacion);
        }


    }



}