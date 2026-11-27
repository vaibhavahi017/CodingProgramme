//import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.function.Predicate;

@FunctionalInterface
interface Consumer<T>
{
	void accept(T t);
}

@FunctionalInterface
interface MySupplier<T> {
    T get();
}

@FunctionalInterface
interface MyFunction<T, R> {
    R apply(T t);
}

@FunctionalInterface
interface MyPredicate<T> {
    boolean test(T t);
}
class Test02_Predefined_FIs
{
	public static void main(String[] args) 
	{
	/*	Consumer<Integer> c1= t->System.out.println(t);
		c1.accept(10);
		
		Consumer<String> c2 = value->System.out.println(value);
		c2.accept("Vaibhav");
		
		Consumer c3 =value ->{System.out.println(value);};
		c3.accept(10.5);
		
		
		Consumer <Integer> c4 =System.out::println;
		c4.accept(11);
		
		Consumer <String> c5 =System.out::println;
		c5.accept("Patil");
		
		//=======================
		System.out.println("**********For Array**********");
		Consumer <int[]> c6 = value->{for(int i=0; i<value.length;i++){
			System.out.println(value[i]);
		}
		
		};
		c6.accept(new int[]{3,4,5,6,7});
		System.out.println();
		*/
		
		
	/*	System.out.println("=========Supplier FI==============");
		
		Supplier <Integer> s1 =()->5;
		int res1=s1.get();
		System.out.println(res1);
	
		Supplier<String> s2=()->"vaibhav";
		String name =s2.get();
		System.out.println("Your name is :"+name);	
		
		
		Supplier<int[]> s3 =()->new int[]{3,5,5,6,6,7};
		int [] arr =s3.get();
		System.out.println(java.util.Arrays.toString(arr));
		
		
		*/
		
	  System.out.println("==========Function FI===========");//take input and return result 
		  
		  Function <String , String >f =(a1)->"Function res :"+a1.toUpperCase(); 
		  String r11 = f.apply("vaibhav");
		  System.out.println(r11);
		  
		  Function <Integer,String> f1 =(i)->"Function res :"+i;
		  String res6=f1.apply(10);
		  System.out.println(res6);
		  
		  
		  
		  
		  Function <String , Integer> f2 =(s)->s.length();
		  int res7=f2.apply("Vaibhav");
		  System.out.println(res7);
			
		  Function <String,Boolean>	f3 = (s)->s.isEmpty();
		  boolean res8 = f3.apply("");
		  System.out.println(res8);
		  
		  boolean res9 =f3.apply(" ");//String handling each space has one charachter this time it give result false
		   System.out.println(res9);
		   
		  Function <int[],Integer > f4 = ia->{int sum=ia[0];
		  for (int i=1;i<ia.length;i++){
			sum = sum+ia[i];
		  }
		  return sum;
		  };
		  
		  int res10=f4.apply(new int[]{3,4,5});
		  System.out.println(res10);


		  
		/*  System.out.println();
		  
		  System.out.println("=================Predicate FI================="); //one input and boolean result 
		  Predicate<Integer> p1 =(i)->i<0;
		  System.out.println(p1.test(-10));//true : pass -10 to p1 and -10 has argu and test the condition true or false
		  System.out.println(p1.test(10));//false
		   
		  Predicate<Integer> p2 =(i)-> i%2==0;
		  System.out.println(p2.test(10));//true
		  System.out.println(p2.test(15));//false
		*/
	}
}

