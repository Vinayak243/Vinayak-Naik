import java.util.Scanner;

public class Problem1 {
	  public double calculate(double a, double b, String operation) {
		  switch(operation) {
		  case "add":
			  return a+b;
		  case "sub":
			  return a-b;
		  case "mul":
			  return a*b;
		  case "div":
			  if(b!=0) {
				return a/b;  
			  }
			  else {
				  System.err.println("Error: divided by zero");
				  	return 0;
			  }
			  default :
				  System.err.println("Invalid Input");
				  return 0;
	  }
		
		
	  }
	  public static void main(String[] args) {
			Scanner sc =new  Scanner(System.in);
			System.out.println("enter the value a");
			double a=sc.nextDouble();
			
			System.out.println("enter the value b");
			double b=sc.nextDouble();
			
			System.out.println("enter the operation(add,sub,mul,div)");
			String op=sc.next();
			
			Problem1 pm= new Problem1();
			double result=pm.calculate(a, b, op);
			System.out.println("Result: " +result);
			sc.close();
		}
	  
	}


