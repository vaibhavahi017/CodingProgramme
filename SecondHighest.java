import java.util.*;
import java.util.stream.*;

public class SecondHighest {
    public static void main(String[] args) {

        List<Integer> list =
            Arrays.asList(1,2,3,4,5,5,6,2,6,7);

      //  int secondhighest =list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		//System.out.println(secondhighest);
		
		//list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println); //this is descending order
		
		//list.stream().distinct().sorted(Comparator.reverseOrder()).forEach(System.out::println);//remove the duplicate
		

    }
}