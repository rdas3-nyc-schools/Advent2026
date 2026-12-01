import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day01 {
    public static void main(String[] args) {

        ArrayList<String> lines = getFileData("src/data");

        HashMap<String, Integer> frequencies = new HashMap<>();

        for (String s : lines) {
            if (frequencies.containsKey(s)) {
                int value = frequencies.get(s);
                value++;
                frequencies.put(s, value);
            }
            else {
                frequencies.put(s, 1);
            }
        }

        int partOneProduct = 1;
        int partTwoProduct = 1;

        for (int i = 0; i < 3; i++) {
            String maxKey = Collections.max(
                    frequencies.entrySet(),
                    Map.Entry.comparingByValue()
            ).getKey();

            String minKey = Collections.min(
                    frequencies.entrySet(),
                    Map.Entry.comparingByValue()
            ).getKey();

            partOneProduct *= Integer.parseInt(maxKey);
            partTwoProduct *= Integer.parseInt(minKey);

            frequencies.remove(maxKey);
            frequencies.remove(minKey);
        }

        System.out.println("Part one answer: " + partOneProduct);
        System.out.println("Part two answer: " + partTwoProduct);
    }

    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (!line.equals(""))
                    fileData.add(line);
            }
            return fileData;
        }
        catch (FileNotFoundException e) {
            return fileData;
        }
    }
}
