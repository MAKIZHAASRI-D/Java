package day8;
import java.time.*;
import java.time.format.*;
import java.time.format.DateTimeFormatter;

public class DateTimeFormat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate t = LocalDate.now();
		LocalDate t1 = LocalDate.of(2006, 11,30);
		Period p = Period.between(t, t1);
		System.out.println(p.getYears()+" "+p.getDays()+" "+p.getMonths());
		System.out.println(t);
		System.out.println(t1);
		System.out.println(t1.getDayOfMonth());
		System.out.println(t1.getMonth());//String output
		System.out.println(t1.getYear());
		System.out.println(t1.plusDays(5));//minusDays()
		System.out.println(t1.isBefore(t));
		System.out.println(t1.isAfter(t));
		System.out.println(t1.isEqual(t));
		
		
		LocalTime timenow = LocalTime.now();//LocalTime.now(ZoneId.of("Asia/Kolkata"))
		System.out.println(timenow);
		LocalTime t2 = LocalTime.of(23,45,34);
		//Period p1 = Period.between(timenow, t2);
		Duration d =Duration.between(timenow, t2);
		System.out.println();
		System.out.println(d.toHours());
		System.out.println(t2);//getHours(),getMinutes(),plusHours(),plusMinutes();isAfter();
		System.out.println(t2.getHour());
		System.out.println(t2.getMinute());
		System.out.println(t2.getSecond());
		System.out.println(t2.plusHours(5));
		System.out.println(t2.minusHours(5));
		System.out.println(t2.isBefore(timenow));
		System.out.println(t2.isAfter(timenow));
		System.out.println(t2.equals(timenow));
		
		LocalDateTime t3 = LocalDateTime.now();
		System.out.println(t3);
		System.out.println(t3.toLocalDate());
		System.out.println(t3.toLocalTime());
		LocalDateTime t4 = LocalDateTime.of(2026, 12,22,10,45,56);
		System.out.println(t.format(DateTimeFormatter.ofPattern("dd-MM-yy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("E dd-MM-yy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("EEEE dd-MM-yy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("EEEEE dd-MM-yy")));
		System.out.println(t4.format(DateTimeFormatter.ofPattern("hh:mm a")));
		Duration d1 =Duration.between(t3, t4);
		System.out.println(d1.toHours());//d.toMinutes();//d.toMinutesPart();remaining minutes leaving out the hours//d.toSeconds();
		System.out.println(t3.isBefore(t4));
		System.out.println(t3.isAfter(t4));
		System.out.println(t3.isEqual(t4));
		/*
		 * dd Day
		 * MM month 01
		 * MMM short month name
		 * MMMM year 2026
		 * HH 24-hr format
		 * hh 12-hr format
		 * mm minutes
		 * ss seconds
		 * a AM/PM 
		 * 
		 * period difference between the date month year
		 * 
		 * 
		 */
		
		String s ="01-15-2025";
		DateTimeFormatter f = DateTimeFormatter.ofPattern("MM-dd-yyyy");
		LocalDate d3 = LocalDate.parse(s,f);
		System.out.println(d3);
		
		String s1 ="10:30 pm";
		DateTimeFormatter f1 = DateTimeFormatter.ofPattern("hh:mm a");
		LocalTime d4 = LocalTime.parse(s1,f1);
		System.out.println(d4);
		
		String s2 ="15-01-2025 10:30 pm";
		DateTimeFormatter f2 = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");
		LocalDateTime d5 = LocalDateTime.parse(s2,f2);
		System.out.println(d5);
		
		String s3 = "45-01-2025";
		DateTimeFormatter f3 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		try {
			LocalDate t5 = LocalDate.parse(s3,f3);
			System.out.println(t5);
		}catch(DateTimeParseException e) {
			System.out.println("Invalid");
		}
		LocalDateTime t6 = LocalDateTime.of(2026, 12,22,10,45,56);
		System.out.println(t6.format(DateTimeFormatter.ofPattern("EEEE, dd-MM-yy hh:mm a")));
		
		
		

	}

}
