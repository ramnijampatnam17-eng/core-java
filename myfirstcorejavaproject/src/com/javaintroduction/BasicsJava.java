package com.javaintroduction;

public class BasicsJava {
	    
	    static {
	        System.out.println("1. STATIC BLOCK - Nenu first vastha JVM can load the class first so thats y static block will execute!");
	    }
	    
	    {
	        System.out.println("3. INSTANCE BLOCK - Object ki mundu nenu!");
	    }
	    
	    BasicsJava() {
	        System.out.println("4. CONSTRUCTOR - Nenu tarvatha!");
	    }
	    
	    static void staticMethod() {
	        System.out.println("6. STATIC METHOD");
	    }
	    
	    void instanceMethod() {
	        System.out.println("5. INSTANCE METHOD");
	    }
	    
	    public static void main(String[] args) {
	        System.out.println("2. MAIN METHOD START");
	        
	        BasicsJava obj = new  BasicsJava();
	        obj.instanceMethod();
	        BasicsJava.staticMethod();
	        
	        System.out.println("--- 2nd Object ---");
	        BasicsJava obj2 = new  BasicsJava();
	    }
	}

