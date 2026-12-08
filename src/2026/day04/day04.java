import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public static void main(String args[]) throws FileNotFoundException{
    // Scan input file
    Scanner scanner = new Scanner(new File("input4.txt"));
    int instructions = 0;
    
    int index = 0;
    while (scanner.hasNextLine()) {
        String line = scanner.nextLine().trim();
        
        instructions += findSmallestBarCode(line);
    }
    scanner.close();

    System.out.println(instructions);
}

public static int findSmallestBarCode(String barcode) {
    for(int currentLength = 1; currentLength < barcode.length(); currentLength++) {
        char[] sequence = new char[currentLength];

        for(int i = 0; i < sequence.length; i++) {
            sequence[i] = '?';
        }

        boolean found = true;

        for(int i = 0; i < barcode.length(); i++) {
            int pointer = i % currentLength;
            char sequenceCol = sequence[pointer];
            char barcodeCol = barcode.charAt(i);

            if(sequenceCol == '?' && barcodeCol != '?') {
                sequence[pointer] = barcodeCol;
            } else if (barcodeCol != '?' && sequenceCol != barcodeCol) {
                found = false;
                break;
            }
        }

        if(found) {
            return currentLength;
        }
    }
    return barcode.length();
}

