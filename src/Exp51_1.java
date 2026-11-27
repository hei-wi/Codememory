
public class Exp51_1 {
	public static void main(String[] args) {
		int num = 10;
		System.out.println("num:" + num);
		
		Integer obj = new Integer(10);
		System.out.println("obj:" + obj);
		
		Integer objNum = new Integer(num);
		System.out.println("objNum:" + objNum);
		
		Integer intNuml = Integer.valueOf(15);
		System.out.println("intNum:" + intNuml);
		
		Integer intNum2 = Integer.valueOf("15"); 
		System.out.println("intNum2" + intNum2); 
		
		int intNum3 = intNum2.intValue(); 
		System.out.println("intNum3:" + intNum3); 
		
		Integer intNum4 = 18; //オートボクシング 
		System.out.println("intNum4:" + intNum4); 
		
		int intNum5 = intNum4; 
		System.out.println("intNum5:" + intNum5); 
	}
}
