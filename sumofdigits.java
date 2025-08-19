import java.util.Scanner;
class sumofdigits
{
	public static void main(String srgs[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int num=sc.nextInt();
		int sum=0,temp=num;
		while(temp>0)
		{
			sum+=temp%10;
			temp/=10;
		}
		System.out.println("sum of digits of"+num+"is:"+sum);
	}
}