package il.ac.tau.cs.software1.riddle.c;

/**
 * Question 9: change only the signatures of the methods and the declarations of the fields.
 * Do not change the code inside the methods, the names of the methods, or the value of k.
 */
public class A {
	
	private int k = 1;
	//added static
	private static int l;
	
	public A(int l) {
		this.l=l;
	}
	
	public int getK() {
		return k;
	}
	
	public int getL() {
		return l;
	}
// added static
	public static int getFirst() {
		System.out.println("001");
		return 1;
	}
	
	private static int getFirst(int i) {
		System.out.println("002");
		return -10;
	}
//changed private to public
	public static double getSecond() {
		System.out.println("003");
		return 1;
	}
	
	public static int getSecond(int i) {
		System.out.println("004");
		return l+i;
	}
//added static (and made l static)
	static public int getThird() {
		System.out.println("005");
		return l;
	}
//replaced short with int
	public int getThird(int i) {
		System.out.println("006");
		return k;
	}
//removed static and replaced private with public	
	public int getForth() {
		System.out.println("007");
		return getForth(0);
	}
//replaced public with private	
	private static int getForth(int i) {
		System.out.println("008");
		return l+i;
	}

}
