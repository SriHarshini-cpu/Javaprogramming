package Day12;

public class AccountMain {

	public static void main(String[] args) {
		
		Account acc=new Account();
		
		acc.setAccno(1020);
		System.out.println(acc.getAccno());
		
		
		acc.setAmount(1009.8);
		System.out.println(acc.getAmount());
		
		acc.setName("Satya");
		System.out.println(acc.getName());
	}

}
