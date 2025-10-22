
public class Student {
	
	
	private int rollNo;
	private String name;
	private String college;
	private int fee;
	private String branch;
	private long mobile;
	
	public Student() {
	
	}

	public Student(int rollNo, String name, String college, int fee, String branch, long mobile) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.college = college;
		this.fee = fee;
		this.branch = branch;
		this.mobile = mobile;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public int getFee() {
		return fee;
	}

	public void setFee(int fee) {
		this.fee = fee;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + "\n name=" + name + "\n"
				+ " college=" + college + "\n fee=" + fee + "\n branch="
				+ branch + "\n mobile=" + mobile + "]";
	}
	
	
	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	

}
