package arithmaticpackage;

public class ParametrizedMethodclass {
    static int sum, sub, mul, div;

    public static void additionOfNumbers(int num1, int num2, int num3) {
        sum = num1 + num2 + num3;
        System.out.println("Addition of numbers: " + sum);
    }
    
    public static void substrctionofnumbers(int num1,int num2)
    {   
    	sub= num1-num2;
    System.out.println("substraction of numbers:"+sub);
    	
    }
    
    public static void multiplicationofnumbers(int num1,int num2)
    {
    	mul= num1*num2;
    	System.out.println("multiplicationofnumbers:"+mul);
    }
    
    public static void divisionofnumbers (int num1,int num2)
    {
    	div=num1/num2;
    	System.out.println("divisionofnumbers:"+div);
    }

    public static void main(String[] args) {
        additionOfNumbers(10, 20, 30);
        substrctionofnumbers(50,30);
        multiplicationofnumbers(10,5);
        divisionofnumbers(100,2);
    }
}