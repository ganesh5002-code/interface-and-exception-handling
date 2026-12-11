import java.util.Scanner;
class main2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try {
            System.out.print("Enter two whole numbers: ");
            int x = s.nextInt();
            int y = s.nextInt();
            int z = (x/y);
            System.out.println(x + " / " + y + " = " + z);
        } 
        catch (ArithmeticException ex) {
            System.out.println("Error");
            System.out.println(ex.toString());
        }
        finally {
            System.out.println("End of session, bye!");
        }
    }
}