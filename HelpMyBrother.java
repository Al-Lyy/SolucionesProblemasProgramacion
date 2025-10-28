import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class HelpMyBrother { // Enlace al Problema: https://vjudge.net/problem/UVA-11161
    public static void main(String[] args) {
        Scanner escan = new Scanner(System.in);
        int input;
        BigInteger[] valsFib;
        
        BigInteger ONE = new BigInteger("1"); 
        BigInteger TWO = new BigInteger("2"); 
        //  Estas dos variables solo existen porque vjudge usa una version de java antigua en la que BigInteger.ONE y .TWO son privados
        
        for(int contador = 0; contador != 100;) {
            input = escan.nextInt();
            if(input >= 1 && input <= 1500) {
                
                valsFib = calcularFib(input);
                System.out.println("Set "+(contador+1)+":");
                System.out.println(
                    /*  Esto es basicamente  ((SigFib-2)+(ActualFib-1))/2. Ej: Entrada 3: ((5-12+(3-1)) = 5/2 = 2
                     Esto funciona ya que el siguiente numero de fibonacci -2 da el ultimo numero de la sucesion actual
                     Y al ser el fib actual -1 el numero minimo, se suma y se hace la media facilmente*/
                    (valsFib[1].subtract(TWO).add(valsFib[0].subtract(ONE))).divide(TWO)
                );
                contador++;
            }
            else if(input == 0) {
                break;
            }
        }
        
    }

    public static BigInteger[] calcularFib(int max) {
        BigInteger[] fib = new BigInteger[max+3];
        fib[0] = new BigInteger("0"); fib[1] = new BigInteger("1");
        for (int contador = 2; contador < fib.length; contador++) {
            fib[contador] = fib[contador-1].add(fib[contador-2]);
        }
        return Arrays.copyOfRange(fib, fib.length-2, fib.length);
    }
}
