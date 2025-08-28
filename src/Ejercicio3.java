public class Ejercicio3 {
    public static void main(String[] args) {

        int a = 7;
        int b = 5;
        int c = 4;

        if (a>b & a>c){ // Verificando si a es mayor que b y c
            System.out.println("El número mayor es: " + a);
        }else if (b>a & b>c) { // Verificando si b es mayor que a y c
            System.out.println("El número mayor es: " + b);
        }else if (c>a & c>b) { // Verificando si c es mayor que a y b
            System.out.println("El número mayor es: " + c);
        }else if (b==a & b==c) { // Verificando si todos los números (a, b y c) son iguales
            System.out.println("Los números (a, b y c) son iguales");
        }else if (b==a) {
            System.out.println("a y b son iguales"); // Verificando si a y b son iguales
        }else if (c==a) {
            System.out.println("a y c son iguales"); // Verificando si a y c son iguales
        }else if (b==c) {
            System.out.println("b y c son iguales"); // Verificando si b y c son iguales
        }
    }
}
