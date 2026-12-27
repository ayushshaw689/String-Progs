public class RevSen {
    	public static void main(String[] args) {
		String s = "java is easy";
		String[] str = s.split(" ");
//		System.out.print(str[0]);
		for (int i = str.length - 1; i >= 0; i--) {
			System.out.print(str[i] + " " );
		}
	}
    
}
