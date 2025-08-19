package cse;

import java.util.Arrays;

public class reverse {
	public static void main(String[] args)
	{
		int[] arr= {1,2,3,4,5};
		int[] reversed=Arrays.copyOf(arr, arr.length);
		for(int i=0;i<reversed.length/2;i++)
		{
			int temp=reversed[i];
			reversed[i]=reversed[reversed.length-1-i];
			reversed[reversed.length-1-i]=temp;
		}
		System.out.println(Arrays.toString(reversed));
	}

}