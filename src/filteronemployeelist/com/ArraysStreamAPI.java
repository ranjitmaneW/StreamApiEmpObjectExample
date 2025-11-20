package filteronemployeelist.com;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class ArraysStreamAPI {

	public static void main(String[] args) {
		//find second highest number in reverse order
		
		int  arr []= {10,30,80,70,40,30,80,10,20};
		
		Integer stream = Arrays.stream(arr)
		
		.boxed()
		
		
		.sorted(Comparator.reverseOrder())
		.distinct()
		.skip(1)
		
		.findFirst().get();
		
		System.out.println(stream);
		
		
		

		
	}

}
