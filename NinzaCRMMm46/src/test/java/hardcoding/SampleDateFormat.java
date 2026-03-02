package hardcoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SampleDateFormat {
	public static void main(String[] args) {
		Date d= new Date();
		System.out.println(d);
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		String currentDate = simple.format(d);
		System.out.println(currentDate);
		Calendar cal= simple.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 45);
		String expectedCloseDate = simple.format(cal.getTime());
		System.out.println(expectedCloseDate);
	}
}
