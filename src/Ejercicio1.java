public class Ejercicio1 {
    public static void main(String[] args) {
        //FizzBuzz

        //Bucle for para iterar el i desde el 1 al 20
        for (int i = 1; i < 21; i++ ){
            // Verificando si i es multiplo de 3 y 5
            if((i % 3 == 0) & (i % 5 == 0)){
                System.out.println(i + " FizzBuzz");
            }else if (i % 5 == 0){ // Verificando si i es multiplo de 5
                System.out.println(i + " Buzz");
            }else if(i % 3 == 0){ // Verificando si i es multiplo de 3
                System.out.println( i + " Fizz");
            }else{ // i no es un multiplo de 3 y/o 5
                System.out.println(i);
            }
        }

    }
}
