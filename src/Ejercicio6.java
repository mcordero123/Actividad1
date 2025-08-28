public class Ejercicio6 {
    public static void main(String[] args) {

        int nota = 7;
        switch (nota){ //Bucle que evalua la variable nota
            case 1, 2, 3: // Si la nota es 1, 2 o 3, entonces la nota es insuficiente
                System.out.println("Insuficiente");
                break;
            case 4: // Si la nota es 4 , entonces la nota es Suficiente
                System.out.println("Suficiente");
                break;
            case 5: // Si la nota es 5, entonces la nota está bien
                System.out.println("Bien");
                break;
            case 6: // Si la nota es 6, entonces la nota está Muy bien
                System.out.println("Muy bien");
                break;
            case 7: // Si la nota es 7, entonces la nota está Excelente
                System.out.println("Excelente");
                break;
            default: // Si la nota no está dentro del rango (1 a 7), entonces la nota no es valida
                System.out.println("La nota no es valida.");
        }
    }
}
