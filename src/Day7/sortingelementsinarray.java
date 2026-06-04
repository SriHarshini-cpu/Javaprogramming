package Day7;


import java.util.Arrays;

public class sortingelementsinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {10,20,40,30,70};
		
		System.out.println("before sorting");
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("after sorting");
		System.out.println(Arrays.toString(a));
	
		
		
		/*for(int x:a) {
			System.out.println(x);
		}
		*/
		
		
	}

}
