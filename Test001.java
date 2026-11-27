interface Add 
{
	int sum(int a, int b);
}


class Test001

{
	public static void main(String[] args) 
	{
		Add a1 =(int a,int b)->a+b;
		System.out.println(a1.sum(10,20));
	}
}
