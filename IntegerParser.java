import java.util.Scanner;

public class IntegerParser {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.println("enter a line of text with numbers and words:");
        System.out.println("example: we have 2 dogs and 1 cat");
        System.out.println("-".repeat(50));
        
        // read the entire line from keyboard
        String line = keyboard.nextLine();
        
        // create a second scanner to parse the line token by token
        Scanner lineScanner = new Scanner(line);
        
        int sum = 0;
        
        // PART 2: try-catch goes INSIDE the loop
        // why inside? because we want to skip bad tokens and keep going
        // if try-catch was outside the loop, one error would stop the whole thing
        while (lineScanner.hasNext()) {
            String token = lineScanner.next();
            
            try {
                // try to convert the token to an integer
                int number = Integer.parseInt(token);
                sum += number;  // add to sum if successful
                System.out.println("  added: " + number);  // optional: show what we added
                
            } catch (NumberFormatException e) {
                // this runs if parseInt fails (token is not a number)
                // print a message so the user knows what got skipped
                System.out.println("  skipped: \"" + token + "\" (not a number)");
            }
        }
        
        System.out.println("-".repeat(50));
        System.out.println("the sum of all integers on the line is: " + sum);
        
        lineScanner.close();
        keyboard.close();
    }
}