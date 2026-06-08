import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {

    private static final File FILE = new File("500_000_szam.txt");
    private static final int ARRAY_LENGTH = 500000;

    public static int[] readFile() {
        try {
            return tryReadFile();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage() + "\nHiba a fájl betöltése közben.");
            return new int[0];
        }
    }

    private static int[] tryReadFile() throws FileNotFoundException {
        List<Integer> numList = new ArrayList<>();
        try(Scanner sc = new Scanner(FILE)) {
            while(sc.hasNextLine()) {
                String numStr = sc.nextLine();
                int num = Integer.parseInt(numStr);
                numList.add(num);
            }
        }
        int index = 0;
        int[] numArray = new int[ARRAY_LENGTH];
        for (Integer integer : numList) {
            numArray[index] = integer;
            index++;
        }
        return numArray;
    }
}
