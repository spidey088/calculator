
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        

        Scanner input = new Scanner(System.in);
int continueChoice = 1;

while (continueChoice == 1) {
    

            System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

       

       System.out.println("1. Addition");
       System.out.println("2. Subtraction");
       System.out.println("3. Multiplication");
       System.out.println("4. Division");
     

    System.out.println("Enter your choice:  ");
            int choice = input.nextInt();

            double result = 0;
            boolean valid= true;
    switch (choice) {
       
        case 1 :
             result = num1 + num2;
           
            
             break;
        case 2 :
              result = num1 - num2;

             break;
        case 3 :
             result = num1  * num2;
            
             break;
        case 4 :
              if (num2 !=0){
              result = num1 / num2;
              }else {
        System.out.println ("invalid! cannot divide by Zero ");
                        valid= false;
            
    }break;
        default:
        System.out.println("invalid choice");
        valid = false;
        break;
       } 
       if(valid)
       {
        System.out.println("Result ="+ result);
        }
        System.out.println("Do you want to continue?");
System.out.println("1. Yes");
System.out.println("0. No");



continueChoice = input.nextInt();
   
   }
   System.out.println("calculator closed!");
   input.close();
}
}