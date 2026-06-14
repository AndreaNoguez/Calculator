import java.util.Scanner;
public class Calculator {
    public static void main (String[] args){
        Scanner entrada = new Scanner(System.in);
        //Calculadora version 1
        int opc = 1;
        double val1, val2, suma, resta, division, multiplicacion, potencia;
        while (opc != 6) {
            System.out.print("""
                    \n\tMENU CALCULADORA
                    \t1. Suma
                    \t2. Resta
                    \t3. Multiplicacion
                    \t4. Division
                    \t5. Potencia
                    \t6. Salir
                    """);
            System.out.print("\tQue operacion deseas realizar: ");
            opc = entrada.nextInt();
            switch(opc){
                case 1: System.out.print("\n\tIngresa valor: ");
                        val1 = entrada.nextDouble();
                        System.out.print("\tIngresa valor: ");
                        val2 = entrada.nextDouble();
                        suma = val1 + val2;
                        System.out.print("\tEl resultado de la suma es: "+suma+"\n");
                break;
                case 2: System.out.print("\n\tIngresa valor: ");
                        val1 = entrada.nextDouble();
                        System.out.print("\tIngresa valor: ");
                        val2 = entrada.nextDouble();
                        if(val2>val1){
                            System.out.println("\tEl segundo valor debe ser mas pequeño que el primero.");
                        }else{
                            resta = val1 - val2;
                            System.out.print("\tEl resultado de la resta es: "+resta+"\n");
                        }
                break;
                case 3: System.out.print("\n\tIngresa valor: ");
                        val1 = entrada.nextDouble();
                        System.out.print("\tIngresa valor: ");
                        val2 = entrada.nextDouble();
                        multiplicacion = val1 * val2;
                        System.out.print("\tEl resultado de la multiplicacion es: "+multiplicacion+"\n");
                break;
                case 4: System.out.print("\n\tIngresa valor: ");
                        val1 = entrada.nextDouble();
                        System.out.print("\tIngresa valor: ");
                        val2 = entrada.nextDouble();
                        if((val2 <= 0)||(val1 <=0) ){
                            System.out.println("\tLos valores ingresados deben ser positivos y mayores que cero.");
                        }else{
                            division = val1 / val2;
                            System.out.print("\tEl resultado de la division es: "+division+"\n");
                        }
                break;
                case 5: System.out.print("\n\tIngresa valor: ");
                        val1 = entrada.nextDouble();
                        System.out.print("\tIngresa valor: ");
                        val2 = entrada.nextDouble();
                        if((val2 <= 0)||(val1 <=0) ){
                            System.out.println("\tLos valores ingresados deben ser positivos y mayores que cero.");
                        }else{
                            potencia = Math.pow(val1, val2);
                            System.out.print("\tEl resultado de la potencia es: "+potencia+"\n");
                        }
                break;
                case 6: System.out.println("\tAdios.");
                break;
                default: System.out.println("\tEsta opcion no es parte del menu. Intenta otra vez.");
            }
        }
    }
}
