import java.util.Scanner;
public class hello {
    public static void main(String[] args) 
    {
       System.out.println("Enter the day of the week:");
       Scanner sc = new Scanner(System.in);
       String day = sc.nextLine();
         String result = "";    
         switch (day) {
          case "monday" -> result = "10am";
          case "tuesday" -> result = "9am";
          case "wednesday" -> result = "9am";
          case "thursday" -> result = "9am";
          case "friday" -> result = "8am";
          case "saturday" -> result = "sonne de ransi";
          case "sunday" -> result = "sone de ransi";
          default -> result = " aaj to chutti hai";
         }

         System.out.println(result);

      /*switch (n) {
        case 1 -> System.out.println("monday");
        case 2 -> System.out.println("tuesday");
        case 3 -> System.out.println("wednesday");
        default -> System.out.println("Invalid day");
       }*/
    }
}
