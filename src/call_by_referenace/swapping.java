package call_by_referenace;

public class swapping {
	public static void changeValue(int [] a)
	{
		int temp;
		temp=a[0];
		a[0]=a[1];
		a[1]=temp;
		
	}
	public static void main(String[] arg) {
		int []arr=new int[2];
		arr[0]=5;
		arr[1]=7;
		System.out.println("No 1 : "+arr[0]+" No 2 : "+arr[1]);
		changeValue(arr);
		System.out.println("No 1 : "+arr[0]+" No 2 : "+arr[1]);
	
	}

}
