package Day7;

public class findnumofduplicatesinarray {

	public static void main(String[] args) {
		int a[]= {10,20,30,10,40,10};
		
	int num=20;
	 int count =0;
		
		for(int x:a) {
			
			if(x==num) {
				count++; //1
			}
			
		}
		System.out.println(count);
	}

}
