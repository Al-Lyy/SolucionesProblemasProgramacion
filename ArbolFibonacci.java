import java.util.Scanner;

public class ArbolFibonacci { // Enlace al Problema: https://aceptaelreto.com/problem/statement.php?id=200
    public static void main(String[] args) {
        Scanner escan = new Scanner(System.in);
        int valor = 0; 
        String valorString;
        int[] fib;
        
        do {
            valorString = escan.nextLine();
            if (!valorString.equals("")) {
                valor = Integer.parseInt(valorString);
                if(valor >= 0) {
                    if (valor >= 2) {
                        fib = calcularFib(valor);
                        System.out.println(fib[fib.length-1]);
                        mostrarFib(fib, valor-1, "");
                    }
                    else {
                        System.out.println(valor);
                    }
                    System.out.println("====");
                }
            }
            else if(valorString.equals("")) {
                System.out.println("vacio");
                System.out.println("====");
            }
        }while(valor >= 0);
    }

    public static void mostrarFib(int[] fib, int contador, String tab) {
        if (contador > 0) {
            tab = tab+"   ";
            System.out.println(tab+fib[contador-1]);
            if (contador-1 > 1) {
                mostrarFib(fib, contador-2, tab);
            }
            System.out.println(tab+fib[contador]);

            mostrarFib(fib, contador-1, tab);
        }
    }

    public static int[] calcularFib(int mayor) {
        int[] fib = new int[mayor+1];
        fib[0] = 0; fib[1] = 1;
        for (int contador = 2; contador < fib.length; contador++) {
            fib[contador] = fib[contador-1]+fib[contador-2];
        }
        return fib;
    }
}