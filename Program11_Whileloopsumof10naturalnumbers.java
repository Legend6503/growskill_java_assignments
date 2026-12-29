package day1;

public class Program11_Whileloopsumof10naturalnumbers {

	 public static void main(String[] args) {

	        int num = 1;
	        int result = 0;

	        while (num <= 10) {

	            result = result + num;
	            num++;
	        }
	        
	        System.out.println(result);
	    }
	}