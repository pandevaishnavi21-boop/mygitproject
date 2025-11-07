package arithmaticpackage;

public class returntype {
	static int num1=200;
	static int num2=2;
	static int sum,sub,multi,div;
	
	public static int Addition() {
		return sum=num1+num2;
	}
	
	public static int substraction() {
		return sub=num2-num1;
	}
	
	public static int multiplication(){ 
		return multi=num1*num2;
	}
	
	public static int division() {
		return div=num1/num2;
	}
	
	
	public static void main(String[] args) {
		Addition();
		System.out.println("addition is;"+sum);
		
		substraction();
		System.out.println("substraction is:"+sub);
		
		multiplication();
		System.out.println("multiplication is:"+multi);
		
		division();
		System.out.println("division is:"+div);		}

}
