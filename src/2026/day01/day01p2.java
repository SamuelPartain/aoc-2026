import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.HashMap;

public static void main(String[] args) throws FileNotFoundException {
    Scanner scanner =  new Scanner (new File("input1-2.txt"));
    HashMap<Integer, Integer> idOccurrence = new HashMap<>();

    while(scanner.hasNext()) {
        int idNumber = Integer.parseInt(scanner.nextLine());

        if(idOccurrence.containsKey(idNumber)){
            idOccurrence.put(idNumber, idOccurrence.get(idNumber) + 1);
        } else {
            idOccurrence.put(idNumber, 1);
        }
    }

    int id1 = 0;
    int id2 = 0;
    int id3 = 0;
    int count1 = Integer.MAX_VALUE;
    int count2 = Integer.MAX_VALUE;
    int count3 = Integer.MAX_VALUE;

    for (Map.Entry<Integer, Integer> entry : idOccurrence.entrySet()) {
        int id = entry.getKey();
        int count = entry.getValue();

        if(count < count1) {
            count3 = count2;
            id3 = id2;
            count2 = count1;
            id2 = id1;
            count1 = count;
            id1 = id;
        } else if(count < count2) {
            count3 = count2;
            id3 = id2;
            count2 = count;
            id2 = id;
        } else if(count < count3) {
            count3 = count;
            id3 = id;
        }
    }
    scanner.close();

    System.out.println(id1 * id2 * id3);
}