import com.SubClass;

public class Demo {
	
	public static void main(String[] args) throws ClassNotFoundException {
		
		System.out.println("hello Demo");
		
		D  d = new D();
		
		System.out.println("hello Demo"+d.b);
		
		//System.out.println("hello Demo"+d.a);
			
		Parent p = new Parent();
		p.sayHello();
			
		
		//object class methods 
		
		Demo demo = new Demo();
		
		
		System.out.println( d.getClass());
		
		
		
		SubClass sc = new SubClass();
		sc.sub();
		sc.add();
		
		SubClass.sub();
		
		B b = new B();
		//b.a=200;
		b.land= 500;
				
		
	   System.out.println(b.land);
		
       Uncle1  uc1 = new C();
	   
	   uc1.fly1();
	   
	   uc1.fly3();
        	   
		Class.forName("com.example.DoesNotExist");
			
		
	}
	
}

 class B extends SubClass {
	
	private int a=100;
	public int b = 200;
	public int land = 200;
	public int cash = 10;
	
	
	
	
	
	
}

class C extends B implements Uncle1,Uncle2,Uncle3 {	

    public void fly1(){
		System.out.print("fly1:::::");
	}
	
	 public void fly3(){
        System.out.print("fly3:::::");
	}
	
	 public void fly2(){
		System.out.print("hhhgg");
	}
	
	
	
}


class D extends C{	
	public D(){
	}	
}

class Building {
	
	public int windows = 10;
	public int doors = 3;
	
	
	public Building( int windows, int doors ){
		this.windows=windows;
		this.doors=doors;
	}
	
}

interface Uncle1 {
	
	public void fly1();
	public void fly3();
		
	
}

interface Uncle2 {
	
	public void fly2();
		
	
}

interface Uncle3 {
		
	
}


			 
			 


