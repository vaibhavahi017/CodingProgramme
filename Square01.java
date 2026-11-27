interface Square
{
	int calculate (int n);
}


class Square01

{
	public static void main(String[] args) 
	{
		Square  s1 = n ->n*n;
		System.out.println(s1.calculate( 10));
	}
}
