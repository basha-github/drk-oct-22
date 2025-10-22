
public class University {
	
	
	void showResults(StuMarks stu) {
		
		if(stu.getMaths() > 35 && stu.getSci() > 35 &&
			stu.getEng() > 35	
		   ) 
		   { 
			System.out.println(
					stu.getName() 
					+"  student passed");
		    }
		else {
			System.out.println(
					stu.getName() 
					+"   student failed");
		    
		}
		
	}

}
