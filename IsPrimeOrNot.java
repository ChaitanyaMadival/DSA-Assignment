class IsPrimeOrNot{
	/*
	public static boolean isPrime(int n){
		//corner-case
		//2
		if(n == 2){
			return true;
		}
		for(int i=2; i<=n-1; i++){
			if(n % i == 0){
			return false;
			}
		}
		return true;
	}
	*/
	
	//Optimized-solution
	public static boolean isPrime(int n){
		
		if(n == 2){
			return true;
		}
		//1 and negative numbers
		if(n < 2){
			return false;
		}
		
		for(int i=2; i<=Math.sqrt(n); i++){
			if(n % i == 0){
				return false;
			}
		}
		return true;
	}
	
	public static void main(String prime[]){
	System.out.println(isPrime(-10));
	}
}