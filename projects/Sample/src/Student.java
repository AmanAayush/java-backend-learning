/*WAP to demonstrate the CONSTRUCTOR(Default and Paramatorized Constructor) */
public class Student {
	String name;
	int rollNo;
	Student()
	{
	name="Aman Aayush";
	rollNo=102283049;
	
	}
	Student(String str,int n)
	{
		name=str;
		rollNo=n;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		System.out.println(s1.name);
		System.out.println(s1.rollNo);
		Student s2=new Student("Hemant Praksh",102297019);
		System.out.println(s2.name);
		System.out.println(s2.rollNo);
		

	}

}
