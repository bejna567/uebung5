package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] einheiten = {
				{50000, 20000, 10000, 5000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
				new int[15]
		};
		
		int input = 6279;
		
		int rest = input;
		
		for (int i = 0; i < einheiten[0].length;i++) {
			
			
			if (rest >= einheiten[0][i]) {
				einheiten[1][i] = rest / einheiten[0][i];
				rest = rest % einheiten[0][i];
			}
		}
		
		
		System.out.println("Betrag in Cent: " + input);
		System.out.println("Zerlegung:");
		
		for (int i = 0; i < einheiten[0].length; i++) {
			if (einheiten[1][i] > 0) {
				System.out.println(einheiten[1][i] + " x " + einheiten[0][i]);
			}
				
		}
	}
}
		
		
	


