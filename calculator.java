import java.util.Scanner;
public class Main
{
    static {
        System.out.println("Welcome to console based calculator");
    }
    static int multiplication(int a,int b)
    {
        return a*b;
    }
    static int Addition(int a,int b)
    {
        return a+b;
    }
    static int subtraction(int a,int b)
    {
        return a-b;
    }
    static int Division(int a,int b)
    {
        return a/b;
    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    while(true)
	    {
	        System.out.println("Enter number1");
	        int a=sc.nextInt();
	        System.out.println("Enter operator to perform calculation");
	        char ch=sc.next().charAt(0);
	        System.out.println("Enter number2");
	        int b=sc.nextInt();
	        switch(ch)
	        {
	            case '+':
	                System.out.print("Addition of "+a+" and "+b+" is :");
	                System.out.println(Addition(a,b));
	                break;
	            case '-':
	                System.out.print("subtraction of "+a+" and "+b+" is :");
	                System.out.println(subtraction(a,b));
	                break;
	            case '*':
	                System.out.println("multiplication of "+a+" and "+b+" is :");
	                System.out.println(multiplication(a,b));
	                break;
	           case'/':
	               System.out.println("Division of "+a+" and "+b+" is :");
	               System.out.println(Division(a,b));
	               break;
	           case 'x':
	                System.exit(0);
	                break;
	           default:
	                System.out.println("please enter the valid operator to perform calculation");
	        }
	    }
	}
}
