class FactorialNumber{
/*
	//using - loops
	public static int factorial(int n){
		int fact = 1;
		
		for(int i = 1; i<=n; i++){
			fact = fact * i; //factorial of n number
		}
		return fact;
	}
	*/
	
	//recursion
	public static int factorial(int n ){
		if(n == 0){
			return 1;
		}
		int fnm1 = factorial(n - 1);
		int fn = n * fnm1;
		return fn;
	}
	
	public static void main(String args[]){
	System.out.println(factorial(1));
	}
}