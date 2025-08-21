package call_by_referenace;

class Date{
	int dd,mm,yy;

	@Override
	public String toString() {
		return "Date [dd=" + dd + ", mm=" + mm + ", yy=" + yy + "]";
	}

	public Date(int dd, int mm, int yy) {
		super();
		this.dd = dd;
		this.mm = mm;
		this.yy = yy;
	}
	
}

public class swapping2 {
	public static void changeDate(Date []arr)
	{
		 int tempDd = arr[0].dd;
	        int tempMm = arr[0].mm;
	        int tempYy = arr[0].yy;

	        arr[0].dd = arr[1].dd;
	        arr[0].mm = arr[1].mm;
	        arr[0].yy = arr[1].yy;

	        arr[1].dd = tempDd;
	        arr[1].mm = tempMm;
	        arr[1].yy = tempYy;
		
	}
	public static void main(String[] args) {
		Date obj1=new Date(1,1,2022);
		Date obj2=new Date(2,2,2023);
		System.out.println(obj1);
		System.out.println(obj2);
		Date []arrs=new Date[2];
		arrs[0]=obj1;
		arrs[1]=obj2;		
		changeDate(arrs);
		System.out.println(obj1);
		System.out.println(obj2);
	}

}
