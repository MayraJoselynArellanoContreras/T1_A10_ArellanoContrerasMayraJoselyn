import java.util.Scanner;

public class T1_A10 {

    // Complejidad general del main: O(n²) or los bucles anidados
    
    public static void main(String[] args) {
        
        // VIDEO 1
        System.out.println("Ejemplo/Video 1");
        Scanner scanner = new Scanner(System.in);
        String palabra =scanner.nextLine();
        byte x=5;
        if(palabra=="holiwis") {
            System.out.println("Saludo"+x);
        }
        
        // Donde "n" es la entrada 
        int n = 0;
        int c = 0;
        
        // O(n/c) = O(n) - bucle lineal (incremento constante)
        for (int i =1; i <= n; i +=c) {
        }
        
        // O(n/c) = O(n) - bucle lineal (decremento constante)
        for (int i =n; i > 0; i -=c) {
        }
            
        // O(c) - bucle que depende de constante c
        for (int i =1; i <= c; i ++) {  
        }
        
        // O(n) - bucle externo O(n/c) y bucle interno O(c) = O(n)
        for (int i =1; i <= n; i +=c) {
            // O(c) - bucle interno con incremento constante
            for (int j =1; j <= c; j +=c) { 
            }
        } 
        
        // O(n²) - bucle externo O(n/c) y bucle interno O(n) = O(n²)
        for (int i =1; i > 0; i -=c) {
            // O(n) - bucle interno que depende de n
            for (int j =i+1; j <= n; j +=c) { 
            }
        } 
        
        // O(log_c(n)) - bucle logarítmico con multiplicación
        for (int i =1; i <= n; i *=c) { 
        }
        
        // O(log_c(n)) - bucle logarítmico con división
        for (int i =n; i > 0; i /=c) { 
        }
        
        // O(log_log(n)) - bucle doblemente logarítmico (crecimiento muy lento)
        for (int i =2; i <= n; i = (int) Math.pow(i, c)) { 
        }
        
        // O(log*(n)) - bucle iterado-logarítmico (crecimiento extremadamente lento)
        for (int i =n; i > 1; i = (int) Math.log(i)) { 
        }
        
        
        int []arr = {5,3,4,8,7,5,1,2,3};
        
        // Algoritmo de Insertion Sort - O(n²) en peor caso
        for (int j =1; j < arr.length; j++) { 
            int actual=arr[j];
            
            int i = j-1;
            // Peor caso: O(j) comparaciones por iteración
            while(i>=0 && arr[1]>actual) {
                arr[i+1] = arr[i];
                i--;
            }
            arr[i+1] = actual;
        }
        
        System.out.println("Ejemplo/Video 1");
        
        
        System.out.println("Ejemplo/Video 2");

        
    }
    
    // O(n) - bucle simple que recorre todo el arreglo
    public static int sumaArreglo(int arreglo[], int tam_arreglo) {
            int i = 0;
            int suma = 0;
            for (i =0; i < tam_arreglo; i = i+1) { 
                suma = suma + arreglo[i];
            }
            return suma;
        }

    
    
    // O(n²) - bucles anidados que dependen de n
    public static void miFuncion(int n) {
            int a =0;
            int i = 0;
            int j = 0;
            
            // O(n) - bucle externo
            for (i =1; i <=n; i = i++) { 
                // O(n) - bucle interno
                for (j =1; j <=n; i = j++) { 
                    a = a + i + j;
                }
            }
            
        }

    // O(n) - bucle simple que depende de n
    public static int factorial(int n) {
            int i, factorial;
    
            if( n<=1) {
                factorial = 1;
            } else {
                factorial = 1;
                // O(n) - bucle que va desde 2 hasta n
                for (i =2; i <=n; i = i++) { 
                    factorial = factorial*1;
                }
            }
    return factorial;
        }    
}