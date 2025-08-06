/*
 **Clase dentro del proyecto
 * Isaac Haro, Daniel Arcos, Martin Guerra, Mateo Lincango y Rubens Alarcon*
 */
package ecuación.cuadráticav4;

import java.util.Scanner;

/**
 *
 * @author Scrappy Doo Coco
 */
public class EcuaciónCuadráticav4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        while(true){
            int a,b,c;
            Scanner sc= new Scanner(System.in);
            System.out.println("Ingrese su Ecuación Cuadrática ax^2+bx+c");
            System.out.println("Ingrese a");
            a=sc.nextInt();
            System.out.println("Ingrese b");
            b=sc.nextInt();
            System.out.println("Ingrese c");
            c=sc.nextInt();
            EcuaciónCuad ec = new EcuaciónCuad(a,b,c);
            System.out.println("X1= "+ec.x1(ec.Raiz(a, b, c), a, b));
            System.out.println("X2= " +ec.x2(ec.Raiz(a, b, c), a, b));
            if(Math.pow(b, 2)-(4*a*c)<0){
            System.out.println("Su raíz es imaginaria, FIN DEL PROGRAMA, compile nuevamente para hacer");
            break;
            }
        }
    }
}
    class EcuaciónCuad{
        private int a;
        private int b;
        private int c;
        EcuaciónCuad(int a, int b, int c) {
            this.a=a;
            this.b=b;
            this.c=c;
        }
        public double Raiz(int a, int b, int c){
            double raiz1;
            raiz1=Math.sqrt(Math.pow(b, 2)-(4*a*c));
            return raiz1;
        }
        public double x1(double raiz1, int a, int b){
            double x1;
            x1=((-b+raiz1)/(2*a));
            return x1;
        }
        public double x2(double raiz1, int a, int b){
            double x2;
            x2=((-b+raiz1)/(2*a));
            return x2;
        }
    
    }
    

