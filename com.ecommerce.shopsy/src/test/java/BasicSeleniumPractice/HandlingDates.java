package BasicSeleniumPractice;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HandlingDates {

	public static void main(String[] args) {

		LocalDate date = LocalDate.now().plusDays(15);
		DateTimeFormatter df =  DateTimeFormatter.ofPattern("MM-dd-yyyy");
		String finalDate = date.format(df);
		System.out.println(finalDate);
	}

}
