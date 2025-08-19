package largest;
import java.util.Arrays;
class largest {
	public static void main(String args[])
	{
		int marks[]= {88,76,90,66,95};
		Arrays.sort(marks);
		System.out.println("second largest:"+marks[marks.length-2]);
	}

}