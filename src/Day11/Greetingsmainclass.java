package Day11;

public class Greetingsmainclass {

	public static void main(String[] args) {
		
		Greetings gr =new Greetings();
		gr.m1();      //1
		
		String s=gr.m2(); //2
		System.out.println(s);
		
		
		gr.m3("john"); //3
		
		String var= gr.m4("sunny");
		System.out.println(var);   //4
		
	}

}
