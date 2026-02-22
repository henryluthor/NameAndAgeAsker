import java.util.Scanner;

public class NameAndAgeAsker {
  public static void main(String[] args){
    Scanner myScanner = new Scanner(System.in); // Create a Scanner object

    System.out.println("Enter your name:");    
    String name = myScanner.nextLine(); // Read user input

    System.out.println("Enter your age");
    int nextAge = myScanner.nextInt() + 1;
    myScanner.close();

    System.out.println("Hi " + name + "! Your will turn " + nextAge + " this year.");
  }
}
