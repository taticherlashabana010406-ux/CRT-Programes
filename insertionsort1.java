public class insertionsort1
{
public static void insertionsort(int arr[])
{
int n=arr.length;
for(i=1;i<n;i++)
{
int key=arr[i];
int j=j-1;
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
selectionsort(numbers);
printArray(numbers);
}
}



