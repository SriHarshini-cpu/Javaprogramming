package Day7;

public class searchingelementsinarray {

	public static void main(String[] args) {
		
		int a[]= {10,20,40,30,40,50};
		int search_element=40;
		
		boolean status=false;
		
		for(int i=0;i<a.length;i++)  // for(int x:a) {enhanced for loop}
		{
			if(a[i]==search_element)  //if(x==search_element)
			{
				System.out.println("element found");
				status=true;
				break;
			}
		}
		if(status==false)
		{
		System.out.println("element not found");
		}
	}
		

}
