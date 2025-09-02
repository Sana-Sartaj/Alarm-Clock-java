import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    LocalTime alarmTime  = null;

    String filePath = "фрози (frozy) - Parano feat. DDB [Ultra Records] [18tS9T-jqiw].wav";

    while(alarmTime == null){
      try{
      System.out.print("Enter an alarm time (HH:mm:ss): ");
      String inputTime = sc.nextLine();

      alarmTime = LocalTime.parse(inputTime, formatter);
      System.out.println("Alarm Set for " + alarmTime);

     }
     catch(DateTimeParseException e){
      System.out.println("Invalid Format");
     }
   

    }

    AlarmClock alarmClock = new AlarmClock(alarmTime, filePath, sc);
    Thread alarmThread = new Thread(alarmClock);

    alarmThread.start();
    
    
  }
}