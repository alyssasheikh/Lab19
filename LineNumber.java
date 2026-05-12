import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class LineNumber {
    public static void main(String[] args) {
        
        // PART A: save the FIRST number of each line to outputNumber.txt
        
        try {
            // scanner to read from the input file
            File inputFile = new File("test.txt");
            Scanner fileScanner = new Scanner(inputFile);
            
            // printwriter to write to the output file
            PrintWriter outputWriter = new PrintWriter("outputNumber.txt");
            
            System.out.println("reading from test.txt...");
            System.out.println("-".repeat(50));
            
            // read each line from the file
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.println("line: " + line); // debug: print what we read
                
                // create a second scanner to parse numbers from this line
                Scanner lineScanner = new Scanner(line);
                
                // get the FIRST number on the line
                if (lineScanner.hasNextInt()) {
                    int firstNumber = lineScanner.nextInt();
                    outputWriter.println(firstNumber);
                    System.out.println("  first number: " + firstNumber);
                } else {
                    // if line has no numbers, write nothing? or maybe write 0?
                    // depends on requirements, but our file has numbers
                    outputWriter.println("no number found");
                }
                
                lineScanner.close();
            }
            
            outputWriter.close();
            fileScanner.close();
            
            System.out.println("-".repeat(50));
            System.out.println("done! first numbers saved to outputNumber.txt");
            
        } catch (FileNotFoundException e) {
            // this happens if test.txt doesn't exist
            System.out.println("error: file 'test.txt' not found!");
            System.out.println("make sure the file is in the same folder as this program.");
        }
        
        // -----------------------------------------------------------------
        // PART B: save the LAST number of each line to outputLastNumber.txt
        // -----------------------------------------------------------------
        
        System.out.println("\n\n" + "=".repeat(50));
        System.out.println("part b: extracting last numbers");
        System.out.println("-".repeat(50));
        
        try {
            File inputFile = new File("test.txt");
            Scanner fileScanner = new Scanner(inputFile);
            PrintWriter outputWriter = new PrintWriter("outputLastNumber.txt");
            
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                
                // create scanner to parse this line
                Scanner lineScanner = new Scanner(line);
                
                int lastNumber = 0;
                boolean foundAny = false;
                
                // go through all numbers on the line
                // the last number we see will be the one we save
                while (lineScanner.hasNextInt()) {
                    lastNumber = lineScanner.nextInt();
                    foundAny = true;
                }
                
                if (foundAny) {
                    outputWriter.println(lastNumber);
                    System.out.println("line: " + line);
                    System.out.println("  last number: " + lastNumber);
                } else {
                    outputWriter.println("no numbers found");
                }
                
                lineScanner.close();
            }
            
            outputWriter.close();
            fileScanner.close();
            
            System.out.println("-".repeat(50));
            System.out.println("done! last numbers saved to outputLastNumber.txt");
            
        } catch (FileNotFoundException e) {
            System.out.println("error: file 'test.txt' not found!");
        }
        
        // show what got saved to the files
        System.out.println("\n\n" + "=".repeat(50));
        System.out.println("contents of outputNumber.txt (first numbers):");
        System.out.println("-".repeat(50));
        try {
            Scanner readOutput = new Scanner(new File("outputNumber.txt"));
            while (readOutput.hasNextLine()) {
                System.out.println(readOutput.nextLine());
            }
            readOutput.close();
        } catch (FileNotFoundException e) {
            System.out.println("file not found");
        }
        
        System.out.println("\n" + "-".repeat(50));
        System.out.println("contents of outputLastNumber.txt (last numbers):");
        System.out.println("-".repeat(50));
        try {
            Scanner readOutput = new Scanner(new File("outputLastNumber.txt"));
            while (readOutput.hasNextLine()) {
                System.out.println(readOutput.nextLine());
            }
            readOutput.close();
        } catch (FileNotFoundException e) {
            System.out.println("file not found");
        }
    }
}