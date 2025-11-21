package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 299;
		int digits = 0;
		int[] a = new int[9];
		
		
		if (n == 0) {
			digits = 1;
		} else {
			int temp = n;
			while (temp > 0) {
				digits++;
				temp /= 10;
				
				
			}
		}
		
		
		int index = 8;
		int number = n;
		
		while (index >= 0) {
			
			if (number > 0) {
				a[index] = number % 10;
				number /= 10;
			} else {
				a[index] = 0;
			}
			
			index--;
			
		}
		
		
		System.out.println("digits: " + digits);
		
		for (int value : a) {
			System.out.print(value + " ");
		}
	}

}
