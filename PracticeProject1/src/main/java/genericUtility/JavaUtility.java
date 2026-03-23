package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
		Random ran = new Random();
		int ranCount = ran.nextInt(1000);
		return ranCount;
	}
	
	public String getCurrenDate() {
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-YYYY");
		String currenDate = sim.format(date);
		return currenDate;
	}
	public String togetRequiredDate() {
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-yyyy-MM");
		sim.format(date);
		
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String requireDate = sim.format(cal.getTime());
		return requireDate;
	}

}
