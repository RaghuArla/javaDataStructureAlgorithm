package com.inner;

//One advantage of inner classes, is that they can access attributes and methods of the outer class:

public class OuterClass {
	
	int x = 10; 
	
	public void sayHello(String msg){
		System.out.println(msg);
	}
	
	public static void main(String[] args) {
		OuterClass oc = new OuterClass();
		oc.sayHello("from outerclass");
		
		OuterClass.InnerClass  ic = oc.new InnerClass();
		ic.sayBye();
		
		OuterClass.InnerProtectedClass   ipc = oc.new InnerProtectedClass();
		System.out.println(ipc.y);
		
		OuterClass.InnerPrivateClass   iprvtec = oc.new InnerPrivateClass();
		System.out.println(iprvtec.y);
		
		OuterClass.InnerStaticClass myInnerStatic = new OuterClass.InnerStaticClass();
        System.out.println(myInnerStatic.y);
	   
	}
	
	class InnerClass {
		public void sayBye(){
		System.out.println("Say Bye from Inner class and acess the outer class variable & methods "+x);
		 sayHello("from Innerclass");
	    }
		
	}
	
	//Private Inner Class
    //Unlike a "regular" class, an inner class can be private or protected. 
    //If you don't want outside objects to access the inner class, declare the class as private:
	
   private class InnerPrivateClass {
    int y = 5;
   }
   
   private class InnerProtectedClass {
    int y = 10;
   }
	
	
  //Static Inner Class
  //An inner class can also be static, which means that you can access it without creating an object of the outer class:
  //Note: just like static attributes and methods, a static inner class does not have access to members of the outer class.

  static class InnerStaticClass {
    int y = 50090;
  }
	
	
}

// 3. Compile from the root directory (where the com folder is):
// compile     C:\Users\raarla\Desktop\javalearning>javac com/inner/OuterClass.java
// run         C:\Users\raarla\Desktop\javalearning>java com.inner.OuterClass

 

 