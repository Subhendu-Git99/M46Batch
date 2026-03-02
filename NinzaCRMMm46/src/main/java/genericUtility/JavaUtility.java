package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility
{
	public String randomAlphabet() 
	{
        Random rand = new Random();
        char Upper= (char) ('A' + rand.nextInt(26));
		String RandomAlpabet = "" + Upper;
		return RandomAlpabet;
		}

		public int randomNumber() {
		Random rand = new Random();
        int RandomNumber = rand.nextInt(1000);
        return RandomNumber;
		}

		public String currentDate() {
        Date d= new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = simple.format(d);
		return currentdate;
		} 
		
		public String expectedDate() {
		Date d = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("dd-MM-yyyy");
		simple.format(d);
        Calendar cal = simple.getCalendar();
        cal.add(cal.DAY_OF_MONTH, 45);
        String expectedCloseDate = simple.format(cal.getTime());
        return expectedCloseDate;
		}

}
