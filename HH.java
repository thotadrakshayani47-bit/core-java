package HH;

public class HH {
	public static void main(String[] args) {
		String name=null;
		try {
			System.out.println("Outer try");
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());	
		}
		
	}
	}

