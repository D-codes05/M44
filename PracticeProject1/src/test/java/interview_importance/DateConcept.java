package interview_importance;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateConcept {

	public static void main(String[] args) {
         Date date = new Date();
         SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
         String expDate = sim.format(date);
         System.out.println(expDate);
         //after 30days adding 
         Calendar cal = sim.getCalendar();
         cal.add(Calendar.DAY_OF_MONTH, 30);
         String reqDate = sim.format(cal.getTime());
         System.out.println(reqDate);
	}
}