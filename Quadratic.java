import java.util.Scanner;
public class Quadratic {
    
    public static void Calculation(double a, double b, double c){
        double x1 = (-b + Math.sqrt(b*b - 4*a*c)) / 2;
        double x2 = (-b - Math.sqrt(b*b - 4*a*c)) / 2;
        System.out.println(x1);
        System.out.println(x2);
        
        
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a: ");
        int a = scanner.nextInt();
        
        System.out.print("Enter b: ");
        int b = scanner.nextInt();
        
        System.out.print("Enter c: ");
        int c = scanner.nextInt();
        
        if (b*b - 4*a*c < 0){
            System.err.println(a + " and "+ b +" and " + c + " Are invalid numbers");
        }
        else {
            Calculation(a, b, c);
        }
        
          
        
        
        
        
        
                
    
 
    }
}