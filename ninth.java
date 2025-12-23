import java.util.Scanner;
public class ninth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter Numerator");
            int num = sc.nextInt();
            System.out.println("Enter Denomenator");
            int din = sc.nextInt();

          if(din ==0 ){
                throw new RuntimeException("Division By Zero Not possible");
            }
        int result = num/din;
        System.out.println("Result : "+result);

        }
        catch (RuntimeException e){
            System.out.println("Error : "+e.getMessage());
        
        
    }
    finally{
        System.out.println("Finally Block Executed ");
        sc.close();
    }
    
}}
