package japan;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		ArrayList<Integer>num =new  ArrayList<Integer>();
		
		num.add(2);
		num.add(1);
		num.add(4);
		num.add(5);
		
		num.remove(0);
		num.remove(Integer.valueOf(1));
		System.out.println(num.size());
		System.out.println(num);
	}
}
