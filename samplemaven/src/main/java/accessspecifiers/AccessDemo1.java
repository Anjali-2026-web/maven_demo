package accessspecifiers;

public class AccessDemo1 {

	public void publicMethod()
	{
		System.out.println("public method");
	}
	private void privateMethod()
	{
		System.out.println("private method");
	}
	protected void protectedMethod()
	{
		System.out.println("protected method");
	}
	void defaultMethod()
	{
		System.out.println("default method");
	}
	
	
	public static void main(String[] args) {
		AccessDemo1 obj = new AccessDemo1();
		obj.publicMethod();
		obj.privateMethod();
		obj.protectedMethod();
		obj.defaultMethod();
		

	}

}
