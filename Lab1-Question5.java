import java.util.Scanner;
public class Lab1-Question5{
	
	public static void main(String[]args){
		
		int q1 = square(add(multiply(3,4),multiply(5,7)));
		int q2 = add(square(add(4,7)),square(add(8,3)));
		System.out.println("(3*4 + 5*7)\u00B2      :" + q1);
		System.out.println("(4+7)\u00B2+(8+3)\u00B2     :" + q2);
	}
	
	public static int add(int int1,int int2){
		return int1+int2;
	}
	
	public static int multiply(int int1,int int2){
		return int1*int2;
	}
	
	public static int square(int int2){
		return int2*int2;
	}

}