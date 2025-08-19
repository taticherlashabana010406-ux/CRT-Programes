public class insertionsort2
{
public static void insertionsort(int arr[])
{
int n=arr.length;
for(int i=1;i<n;i++)
{
int key=arr[i];
int j=i-1;
while(j>=0&&arr[j]>key)
{
arr[j+1]=arr[j];
j=j-1;
}
arr[j+1]=key;
}
}
public static void printArray(int arr[])
{
for(int num:arr)
{
System.out.println(num+"");
}
System.out.println();
}
public static void main(String args[])
{
int[] numbers={9,5,1,4,3};
printArray(numbers);
insertionsort(numbers);
printArray(numbers);
}
}



