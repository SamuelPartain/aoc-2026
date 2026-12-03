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

// Helper to check if the index being checked is within bounds of the 2D array
public static boolean inBound(char[][] treeMap, int x, int y){
    boolean result = y >= 0 && 
                     y < treeMap.length &&
                     x >= 0 &&
                     x < treeMap[0].length; 
    return result;
}

public static void findSquares(char[][] treeMap){
    // Initialize used variables
    int squares = 0;

    // Iterate through tree map, this decides the current row we are on
    for(int i = 0; i < treeMap.length; i++) {
        // Iterates through the current row, checking the x position
        for(int j = 0; j < treeMap[i].length; j++) {

            // If the current position is a tree ('#') store the position of it
            if(treeMap[i][j] == '#') {
                int xpos1 = j;
                int ypos1 = i;

                // Continue checking the row past the stored tree for another tree
                for(int ypos2 = i; ypos2 < treeMap.length; ypos2++) {
                    // If the current row is the same as the first row we found a tree in, check from the next index
                    int xStart = (ypos2 == i) ? j + 1 : 0;

                    // Check current row for a second tree
                    for(int xpos2 = xStart; xpos2 < treeMap[ypos2].length; xpos2++){
                        // Skips iteration if current position does not have a tree
                        if(treeMap[ypos2][xpos2] != '#'){
                            continue;
                        }

                        // 2 distances needed between trees in order to check for squares
                        int xDist = xpos1 - xpos2;
                        int yDist = ypos1 - ypos2;

                        // Checks if a 90 degree to the left of the first tree exists
                        // Also checks the same for tree no.2
                        int leftTurn1x = xpos1 - yDist;
                        int leftTurn1y = ypos1 + xDist;
                        int leftTurn2x = xpos2 - yDist;
                        int leftTurn2y = ypos2 + xDist;

                        // checks if positions are within bounds of the array
                        if(inBound(treeMap, leftTurn1x, leftTurn1y) && inBound(treeMap, leftTurn2x, leftTurn2y)) {
                            // if the positions contain a tree, add to the total squares
                            if(treeMap[leftTurn1y][leftTurn1x] == '#' && treeMap[leftTurn2y][leftTurn2x] == '#'){
                                squares++;
                            }
                        }

                        // Same check as above but instead checking the right turn
                        int rightTurn1x = xpos1 + yDist;
                        int rightTurn1y = ypos1 - xDist;
                        int rightTurn2x = xpos2 + yDist;
                        int rightTurn2y = ypos2 - xDist;

                        // Same as above
                        if(inBound(treeMap, rightTurn1x, rightTurn1y) && inBound(treeMap, rightTurn2x, rightTurn2y)) {
                            if(treeMap[rightTurn1y][rightTurn1x] == '#' && treeMap[rightTurn2y][rightTurn2x] == '#'){
                                squares++;
                            }
                        }
                    }
                }    
            }
        }
    }
    // Since this version counts each square for every side, the result is cut by 4 for real answer
    System.out.println(squares / 4);
}



/* Jumbled thought process
Map each position of a tree, x and y. iterate through the map in order to check for 4 locations 2x locations and 2y locations
for each tree position found (lock this one to find each square per row), check next tree in x position.
Iterate through next row, check x pos of next row [ypos + 1] to see if the position has # or . (x has 141 chars but simply looking for a \n most likely works to increase y pos)

Can take x pos of first tree - xpos second tree = dist. Check y pos of first tree + dist (most likely needs to be an absolute value, never being negative) if == # if yes check ypos of second tree + dist, if == # squares +=1
Keep first tree x pos, check after second tree xpos for next tree, repeat until \n
Scrap first tree x pos and get next location with a #

For part 2 this would require me to essentially save the y distance as well as the x distance. 
I could save every single pair of trees to do so, not just the ones on the same row
*/ 