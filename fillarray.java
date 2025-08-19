package cse;

import java.util.Arrays;

public class fillarray {
	public static void main(String args[])
	{
		int arr[]=new int[5];
		Arrays.fill(arr,1,2,8);
		System.out.println("the filled array:"+Arrays.toString(arr));
	}
}