package DateAndTimeProblems;
import java.time.*;
import java.time.format.*;

public class CurrentDateAndTimeTogether {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yy");
		LocalTime time=LocalTime.now();
		DateTimeFormatter t=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(date.format(f));
		System.out.println(time.format(t));
		

	}

}
