
public class College {

	public static void main(String[] args) {

		StuMarks ramu = new StuMarks(123,"Ramu",78,90,65);
		StuMarks  john = new StuMarks(124,"John",28,90,65);
		StuMarks abdul = new StuMarks(125,"Abdul",68,77,60);
		
		
		University uni = new University();
		
		uni.showResults(ramu);
		uni.showResults(john);
		uni.showResults(abdul);
		
		
		
	}

}
