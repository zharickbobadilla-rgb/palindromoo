/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package palindromoofuncion;

/**
 *
 * @author ZHARICK
 */
public class PalindromooFuncion {

    public static boolean esPalindromo(String palabra, int inicio, int fin) {
        // Caso base: si se cruzan los índices, es palíndromo
        if (inicio >= fin) {
            return true;
        }
        // Comparar caracteres (ignorando mayúsculas/minúsculas)
        if (Character.toLowerCase(palabra.charAt(inicio)) != Character.toLowerCase(palabra.charAt(fin))) {
            return false;
        }
        // Llamada recursiva
        return esPalindromo(palabra, inicio + 1, fin - 1);
    }
    
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = sc.nextLine();
        
        boolean resultado = esPalindromo(palabra, 0, palabra.length() - 1);
        System.out.println("¿Es palíndromo?: " + resultado);
    }
}
    
    

