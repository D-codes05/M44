package interview_importance;

import genericUtility.JavaUtility;

public class JavautilityImplementation {

	public static void main(String[] args) {
		JavaUtility jutil = new JavaUtility(); 
		
		int num = jutil.getRandomNumber();
		System.out.println(num);
		
		String todayDate = jutil.getCurrenDate();
		System.out.println(todayDate);

	   String expectedDate = jutil.togetRequiredDate();
	   System.out.println(expectedDate);
	}

}
