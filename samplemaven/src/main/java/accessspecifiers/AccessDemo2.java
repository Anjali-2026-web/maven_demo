package accessspecifiers;

public class AccessDemo2 {

	public static void main(String[] args) {
		AccessDemo1 obj1 = new AccessDemo1(); //both comes in same package
		obj1.publicMethod();
		obj1.protectedMethod();
		obj1.defaultMethod();
	}

}
//within the class, within the package(classes )-public, protected, default