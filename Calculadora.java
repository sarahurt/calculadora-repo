import java.util.Scanner;

public class Calculadora {
    
     public static void main(String[] args) {

        Scanner escaner = new Scanner(System.in);

        System.out.println("ingrasa tu primer numero: ");
        double numero1 = escaner.nextDouble();
        escaner.nextLine(); //simpre tengo que ponerlo despues de pedir un numero
        System.out.println("ingrasa tu segundo numero: ");
        double numero2 = escaner.nextDouble();
        escaner.nextLine(); 
        //System.out.println("ingresaste: " + numero1);

        Double suma, resta, multiplicacion, modulo, division;
        //declaor ls varibles pafra podr unvocarlas despues
        suma = sumar (numero1,numero2);
        resta = restar  (numero1,numero2);
        multiplicacion = producto (numero1,numero2);
        ResModulo = modulo (numero1, numero2);
        division = dividir (numero1,numero2);
        System.out.println("es resultado de la suma es: " + suma);
        System.out.println("es resultado de la resta es: " + resta);
        System.out.println("es resultado de la multi es: " +  multiplicacion);
        System.out.println("es resultado de el modulo  es: " +  modulo);
        System.out.println("es resultado de la division es: " +  division);
     }
     //declaro un metodo  osea un def
     public static Double sumar (Double a , Double b) {
          return a +b; 
     }

     public static Double restar (Double a , Double b) {
          return a-b;
     }
     public static Double multiplicar (Double a , Double b) {
          return a*b;
     }
     public static Double dividir (Double a, Double b){
          return a/b;
     }
     public static Double modulo (Double a, Double b) {
          return a%b;
     }


}
