package DateAndTimeProblems;
import java.time.*;
import java.time.format.*;

public class CurrentDate {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MMMM-yyyy");//MM=12,MMM=dec,MMMM=december
		System.out.println(date.format(f));
		
	

	}

}
