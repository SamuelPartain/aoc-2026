import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;


public static void main(String args[]) throws IOException {
    // Defines paths for input and output files
    Path input = Paths.get("input2-1.txt");
    Path output = Paths.get("output2-1.txt");

    // Defines order of characters in the output file.
    // Ordered this way to ensure furthest distance between each character in the output file.
    String order = "rvbgyo";

    // Read input file and strip trailing whitespace if it exists.
    String text = Files.readString(input).stripTrailing();

    // Convert input file to an array of characters.
    // Gives the chars as an int stream which is then converted to a Character array.
    Character[] chars = text.chars().mapToObj(c -> (char) c).toArray(Character[]::new);

    // Sorts array based on the index of the characters in the order string.
    Arrays.sort(chars, Comparator.comparingInt(order::indexOf));

    // Converts array back to a string.
    String sortedText = Arrays.stream(chars).map(String::valueOf).collect(Collectors.joining());

    // Writes the sorted text to the output file.
    Files.writeString(output, sortedText);

    // Passes the output file to the existing function created in day02.java to count the furthest distance possible for a given char string.
    countDistance(output);
}


// This is the same as day02.java with the exception of the input file being changed prior to counting.
// Created as a separate function to make it clearer.
public static void countDistance(Path output) throws FileNotFoundException {
    // Read output file and set delimiter to read each char 
    Scanner scanner = new Scanner(output.toFile());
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
