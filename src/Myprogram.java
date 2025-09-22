import java.util.Scanner;

public class Myprogram {

  public static void main(String [] args ) {

    Scanner scanner = new Scanner (System.in);

   System.out.println(" Enter number1 ");

   int num1 = scanner.nextInt();

   System.out.println(" Enter number2 ");

    int num2 = scanner.nextInt();

   int num3 = num1+num2 ;

    System.out.println("Sum : " + num3 );

    if ( num3 >= 18 )

    System.out.println("youre eligible for vote");

    else

    System.out.println("youre not eligible");

   scanner.close();

  }

    

    
}
