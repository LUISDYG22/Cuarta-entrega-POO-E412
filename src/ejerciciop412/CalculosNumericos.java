package ejerciciop412;

import java.util.InputMismatchException;

/**
 *
 * @author Luis Daniel Yepez G
 */
public class CalculosNumericos {
    public static double calcularLogaritmoNeperiano(double valor) {
        double resultado = 0;
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo");
                }
                return Math.log(valor);
        } 
        catch (ArithmeticException e) {
            System.out.println("El valor debe ser un número positivo para calcular el logaritmo");
            return resultado;
        } 
        catch (InputMismatchException e) {
            System.out.println("El valor debe ser numérico para calcular el logaritmo");
            return resultado;
        }
    }        
    public static double calcularRaízCuadrada(double valor) {
        double resultado = 0 ;
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo");
            }
            return Math.sqrt(valor);
        } 
        catch (ArithmeticException e) {
            System.out.println("El valor debe ser un número positivo para calcular la raíz cuadrada");
            return resultado;
        } 
        catch (InputMismatchException e) {
            System.out.println("El valor debe ser numérico para calcular la raíz cuadrada");
            return resultado;
        }
    }
}
