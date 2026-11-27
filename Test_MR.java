class A1
{
	static void m1(){
		System.out.println("A1 m1() Hi");
	}
	
	static void m1(int a){
		System.out.println("A1 m1(int PM)"+a);
	}
	
	void m2(){
		System.out.println("A1 m2() no parameter non SM Hello");
	}
	
	void m2(int a){
		System.out.println("A1 m2(int PM)"+a);
	}
	
	A1(){
		System.out.println("A1 NPC ");
	}
	A1(int a){
		System.out.println("A1 IPC a :"+a);
	}
	
	
	
}

@FunctionalInterface
interface Abc1
{
	void abc();
}

@FunctionalInterface
interface Abc2
{
	void abc(int a);
}

@FunctionalInterface
interface Abc3
{
	void abc(String s);
}


@FunctionalInterface
interface Abc4
{
	String m3(); //return type related
}

class Test_MR 
{
	public static void main(String[] args) 
	{
		System.out.println("executed the non  parameterized static m1() method from A1 class");
		
		Abc1 a1 = ()->{System.out.println("Le hi");};
		a1.abc();
		//=====================for static method========================
		
		Abc1 a2 = ()->{A1.m1();};
		a2.abc();
		//============================================
		
		Abc1 a3 = A1::m1;//method refference short-cut for LE
		a3.abc();
		//========================================
		
		System.out.println("executed the parameterized static m1() method from A1 class");
		Abc2 a4 =a->{A1.m1(a);}; //(int a)->{A.m1(a)} no need to write like this for single parameter
		a4.abc(10);
		
		Abc2 a5 =  A1::m1;
		a5.abc(20);
		System.out.println();
		//=====================end======================
		
		
		
		Abc1 a6 =()->{new A1().m2();};//by using the lambada expression 
		a6.abc();
		
		Abc1 a7 =new A1()::m2;//by using the method refference 
		a7.abc(); //Execution flow :Execute no paramterized non static m2() from A1 class and constructor also execute and first ctor execute
		System.out.println();
		//=======================================
		 
		 System.out.println("Execute  the parameterised non static m2() from A1 class");
		 Abc2 a8 =a ->new A1().m2(a);//by using LE
		 a8.abc(30);
		 
		 Abc2 a9=new A1()::m2;//By using MR
		 a9.abc(40);//call the non static parameterized m2 method from A1 class
		 //===================
		 System.out.println("Constructor");
		 
		 Abc1 a10 =()->{new A1();};
		 a10.abc();//call the no param ctor from A1 class
		 
		 
		 Abc2 a11 =(a)->{new A1(a);};
		 a11.abc(50);
		 
		 Abc2 a12 = A1::new;
		 a12.abc(12);
		 //=======================
		 System.out.println();
		 Abc3 a13 = (s)->{System.out.println(s);};
		 a13.abc("vaibhav");
		 
		 Abc3 a14 =System.out::println;
		 a14.abc("vaibhav"); //pass vaibhav as arg to abc of a14 and a14 receive the arg and the same arg give to println and print this o/p vaibhav
		 
		 System.out.println();
		 
		 Abc4 a15 =()->{return "VAIBHAV".toLower Case();};
		 a15.m3();
		 String res =a15.m3();
		 System.out.println(res);
		 
		 Abc4 a16 ="vaibhav"::toUpperCase;
		 System.out.println(a16.m3());
		
	}
}
