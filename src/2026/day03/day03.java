import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.io.File;
import java.io.FileNotFoundException;

public static void main(String[] args) throws FileNotFoundException {
    // Scan input file
    Scanner scanner = new Scanner(new File("input3.txt"));
    // Use delimiter to read each character
    scanner.useDelimiter("");

    // Initialize 2D array to store the tree map
    // 141x141 since that is the size of the input file
    char[][] treeMap = new char[141][141];

    // initialize x and y positions
    int xpos = 0;
    int ypos = 0;

    // Read and add each character to the 2D array
    while (scanner.hasNext()) {
        char c = scanner.next().charAt(0);

        // If the character is a new line increment y-position and reset x
        if(c == '\n'){
            ypos++;
            xpos = 0;
        }
        
        // Stores characters into the array
        if(c == '#'){
            treeMap[ypos][xpos] = '#';
            xpos++;
        } else if(c == '.'){
            treeMap[ypos][xpos] = '.';
            xpos++;
        }
    }

    // Call actual function
    findSquares(treeMap);
}

public static void findSquares(char[][] treeMap){
    // Initialize used variables
    int squares = 0;

    int xpos1 = 0;
    int xpos2 = 0;

    int ypos = 0;
    int dist = 0;

    // Iterate through tree map, this decides the current row we are on
    for(int i = 0; i < treeMap.length; i++) {

        // Iterates through the current row, checking the x position
        for(int j = 0; j < treeMap[i].length; j++) {

            // If the current position is a tree ('#') store the position of it
            if(treeMap[i][j] == '#') {
                xpos1 = j;
                ypos = i;

                // Continue checking the row past the stored tree for another tree
                for(int k = j + 1; k < treeMap[i].length; k++) {

                    // Same thing here, store the position of the second tree
                    if(treeMap[i][k] == '#') {
                        xpos2 = k;

                        // Calculate distance between the two stored trees
                        dist = Math.abs(xpos1 - xpos2);
                        // ypos2 acts as the next row that should be checked for trees
                        int ypos2 = dist + ypos;

                        // Ensures we stay in bounds of the array
                        if(ypos2 < treeMap.length) {
                            // Checks if the xpos and the calculated y pos contains a tree, for both stored tree locations
                            if(treeMap[ypos2][xpos1] == '#' && treeMap[ypos2][xpos2] == '#') {
                                squares++;
                            }
                        }
                    }
                }    
            }
        }
    }
    System.out.println(squares);
}

/* Jumbled thought process
Map each position of a tree, x and y. iterate through the map in order to check for 4 locations 2x locations and 2y locations
for each tree position found (lock this one to find each square per row), check next tree in x position.
Iterate through next row, check x pos of next row [ypos + 1] to see if the position has # or . (x has 141 chars but simply looking for a \n most likely works to increase y pos)

Can take x pos of first tree - xpos second tree = dist. Check y pos of first tree + dist (most likely needs to be an absolute value, never being negative) if == # if yes check ypos of second tree + dist, if == # squares +=1
Keep first tree x pos, check after second tree xpos for next tree, repeat until \n
Scrap first tree x pos and get next location with a #
*/ 