interface Check {
    void verify(int n);
}

public class Test_Even_Odd {
    public static void main(String[] args) {

        Check c = (n) -> {
            if (n % 2 == 0)
                System.out.println(n+" :  is a Even Number");
            else
                System.out.println(n+" :  is a Odd Number" );
        };

        c.verify(11);
    }
}