import java.util.Scanner;
public class Fermat {
    
    public static boolean isFermatRight(int a, int b, int c, int n){
        return (Math.pow(a, n) + Math.pow(b, n) == Math.pow(c, n));
        
        
        
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a: ");
        int a = scanner.nextInt();
        
        System.out.print("Enter b: ");
        int b = scanner.nextInt();
        
        System.out.print("Enter c: ");
        int c = scanner.nextInt();
        
        System.out.print("Enter n: ");
        int n = scanner.nextInt();
        if (isFermatRight(a, b, c, n)&&n>2) {
            System.out.println("holy smokes , Fermat was wrong!");
        } else{
            System.out.println("No, that doesn’t work.");
        }
        
        
    
 
    }
}