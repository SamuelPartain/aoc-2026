import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;


public static void main(String args[]) throws FileNotFoundException {
    // Read input file and set delimiter to read each char 
    Scanner scanner = new Scanner(new File("input2.txt"));
    scanner.useDelimiter("");

    // Define char sequence, distance, index and previous char checked
    char[] letters = {'r', 'o', 'y', 'g', 'b', 'v'};
    int distance = 0;
    int index = 0;
    char prev = 'r';

    // Read each char in the file
    while (scanner.hasNext()) {
        char c = scanner.next().charAt(0);
        
        // Checks for previous char to ensure that no 0 steps are taken
        if(prev == c) {
            index += 1;
            distance += 1;

            // resets index to stop outofbounds error
            if(index == 6) {
                index = 0;
            }
        } 

        // Sets current char as previous char for next iteration
        prev = c;

        // Loops through char sequence to find next correct char, resetting index if not found
        for (int i = index; i < letters.length; i++) {
            if (c == letters[i]) {
                index = i;
                break;
            }
            if (letters[i] == 'v') {
                i = -1;
            }
            distance += 1;
        }
    }

    System.out.println(distance);
}