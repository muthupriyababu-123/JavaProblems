package DateAndTimeProblems;
import java.time.*;
import java.time.format.*;

public class CurrentTime {

	public static void main(String[] args) {
		LocalTime time=LocalTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("hh:mm:ss a");//HH for railway time
		System.out.println(time.format(f));
		

	}

}
