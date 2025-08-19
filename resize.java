package largest;

import java.util.Arrays;

public class resize {
	public static void main(String args[])
	{
		int original[]= {1,2,3,4,5,6};
		int resized[]=Arrays.copyOf(original, 10);
		System.out.println(Arrays.toString(resized));
	}

}
