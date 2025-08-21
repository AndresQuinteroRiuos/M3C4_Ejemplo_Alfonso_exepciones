import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ejemplo1();
    }

    /**
     * Este método solicita al usuario un numerador y un denominador,
     * realiza la división y maneja posibles excepciones.
     */

public static void ejemplo1() {
       Scanner scanner = new Scanner(System.in);
        boolean lecturaExictosa = false;
    
do {
         try {
             System.out.println("Introduce un numerador: ");
       int numerador = scanner.nextInt();// exception 

       System.out.println("ingrese un denominador: ");
       int denominador = scanner.nextInt();
      int resultado = numerador / denominador;
       System.out.println("El resultado es: " + resultado);
       lecturaExictosa = true;

} catch (ArithmeticException e) {
      System.out.println("Error: División por cero no es posible.");
    
   } catch (InputMismatchException e) {
      System.out.println("Error: Entrada no válida.");
      scanner.next(); // Limpiar el buffer
} catch (Exception e) {
       System.out.println("Error inesperado: " + e.getMessage());
}

        } while (!lecturaExictosa);

       scanner.close();
   }
   public static void ejemplo2() {
       Scanner scanner = new Scanner(System.in);
      
           try {
               System.out.println("Introduce un numerador: ");
               int numerador = scanner.nextInt();

               System.out.println("Introduce un denominador: ");
               int denominador = scanner.nextInt();
               if (denominador == 0) {
                   throw new DivisionInvalidaException("División por cero no permitida.");
               }
               int resultado = numerador / denominador;
               System.out.println("El resultado es: " + resultado);


           } catch (ArithmeticException e) {
               System.out.println("Error: División por cero no es posible.");
           } catch (InputMismatchException e) {
               System.out.println("Error: Entrada no válida.");
               scanner.next(); // Limpiar el buffer
           } catch (DivisionInvalidaException e) {
               System.out.println(e.getMessage());
           } catch (Exception e) {
               // todo:handle
           }

       scanner.close();
   }
}