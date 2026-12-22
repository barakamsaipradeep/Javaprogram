package global;

public class global {
	String name;
	int age;
	String college;
global(int maha,String college){
		this.age=maha;
		this.college=college;
	}
	void display() {
		System.out.println(age);
		System.out.println(college);
	}
	public static void main(String[] args) {
		global e=new global(89 ,"svpp");
		e.display();
	}

}
