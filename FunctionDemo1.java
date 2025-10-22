
public class FunctionDemo1 {
	
	
	static float countryCurrency(String country){
		
		if(country.contentEquals( "India")) return 1;
		else if(country.contentEquals( "USA")) return 85.45f;
		else if(country.contentEquals( "UK")) return 110.45f;
		
		return 0;
		
	}
	
	static String countryCapital(String country){
		
		if(country.contentEquals( "India")) return "Delhi";
		else if(country.contentEquals( "USA")) return "W D.C";
		else if(country.contentEquals( "UK")) return "London";
		
		return "";
		
	}
	

	static String usaCapital(){
		
		return "Washington .D.C";
		
	}
	static String ukCapital(){
		
		return "London";
		
	}

		static String indiaCapital(){
			
			return "Delhi";
			
		}

	static void addParams(int a,int b){
		
		
		
		int res = a+b;
		
		System.out.println("sum--->"+res);

	}

	
	static void addSum(){
		
		int a=100,b=200;
		
		int res = a+b;
		
		System.out.println("sum--->"+res);

	}
	

	public static void main(String[] args) {
		
		String capital = countryCapital("USA");
		
		System.out.println(capital);
		
		
	}

	
	
}
