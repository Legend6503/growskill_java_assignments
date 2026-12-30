package Day3;

public class Program1_break {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("hello");
		int num=1;
		while(num<=10)
		{
			System.out.print(num+"");
			if(num==5)
				break;
			num++;
		}
		System.out.println("\nbye");
	}

}
