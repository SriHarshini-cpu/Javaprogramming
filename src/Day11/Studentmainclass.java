package Day11;

public class Studentmainclass {

	public static void main(String[] args) {
		

    // Student stu=new Student();
     
     //1. using object reference variables
     
     /*stu.sid=100;
     stu.sname="lilly";
     stu.grad='a';
     
     stu.printstudentdata();
     */
     
     //2.using method
     
    /* stu.setstudentdata(100,"john",'b');
     stu.printstudentdata();
     */
     
     //3.using Constructor
     
     Student stu=new Student(101,"rose",'a');
     stu.printstudentdata();
	}

}
