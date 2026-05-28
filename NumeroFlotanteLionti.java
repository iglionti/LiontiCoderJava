// Desafío Entregable: Manejo de tipo de datos float
// Autor: Lionti
// Objetivo: mostrar por consola la parte entera y la parte decimal
// de una variable de tipo float, por separado.

public class NumeroFlotanteLionti {

    public static void main(String[] args) {

        // Declaramos un número de tipo float. La 'f' al final es obligatoria
        // para indicarle a Java que el literal es un float y no un double.
        float numero = 123.456f;

        // Para obtener la parte entera hacemos un casteo explícito a int.
        // El casteo trunca los decimales (no redondea), quedando solo la
        // parte entera del número original.
        int parteEntera = (int) numero;

        // Para obtener la parte decimal restamos la parte entera al número
        // original. Lo que queda es únicamente la fracción decimal.
        float parteDecimal = numero - parteEntera;

        // Mostramos por consola el número original y sus partes por separado.
        System.out.println("Numero original: " + numero);
        System.out.println("Parte entera: " + parteEntera);
        System.out.println("Parte decimal: " + parteDecimal);
    }
}
