class linearsearch
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in)
int n=scanner.nextInt();
int[] arr=new int[n];
for(i=0;i<n;i++)
{
	arr[i]=scanner.nextInt();
}
int target=scanner.nextInt();
for(i=0;i<n;i++)
{
if(arr[i]==target){
System.out.println(i);
break;
}
}
}
}	