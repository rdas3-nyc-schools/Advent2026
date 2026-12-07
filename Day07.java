import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Day07 {
    static void main() {
        ArrayList<String> lines = getFileData("src/data");
        HashMap<String, LocationInfo> locations = new HashMap<>();
        for (String line : lines) {
            LocationInfo info = new LocationInfo(line);
            locations.put(info.location, info);
        }

        System.out.println("Part one answer: " + findLocation("SHOVEL", locations));
        // Part 2 is some sort of substitution equation?
        // still figuring this out
    }

    public static String findLocation(String location, HashMap<String, LocationInfo> locations) {
        LocationInfo info = locations.get(location);
        if (info.fixed) {
            return info.x + "," + info.y;
        }
        else {
            if (info.between) {
                String firstLocation = findLocation(info.fromLocation, locations);
                String secondLocation = findLocation(info.otherLocation, locations);

                int firstX = Integer.parseInt(firstLocation.split(",")[0]);
                int firstY = Integer.parseInt(firstLocation.split(",")[1]);

                int secondX = Integer.parseInt(secondLocation.split(",")[0]);
                int secondY = Integer.parseInt(secondLocation.split(",")[1]);

                int x = (firstX + secondX) / 2;
                int y = (firstY + secondY) / 2;

                return x + "," + y;
            }

            else if (info.delta) {
                // B is +17,-161 from A
                String fromLocation = findLocation(info.fromLocation, locations);
                String xChange = info.x;
                String yChange = info.y;
                int originalX = Integer.parseInt(fromLocation.split(",")[0]);
                int originalY = Integer.parseInt(fromLocation.split(",")[1]);
                int xo = Integer.parseInt(xChange.substring(1));
                int yo = Integer.parseInt(yChange.substring(1));
                int finalX = 0;
                int finalY = 0;
                if (xChange.charAt(0) == '+') {
                    finalX = originalX + xo;
                }
                else {
                    finalX = originalX - xo;
                }
                if (yChange.charAt(0) == '+') {
                    finalY = originalY + yo;
                }
                else {
                    finalY = originalY - yo;
                }
                return finalX + "," + finalY;
            }
        }
        return "Not found";
    }

    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (!line.isEmpty())
                    fileData.add(line);
            }
            return fileData;
        } catch (FileNotFoundException e) {
            return fileData;
        }
    }

}

class LocationInfo {
    public String location;
    public String x;
    public String y;
    public boolean between;
    public boolean delta;
    public String fromLocation;
    public String otherLocation;
    public boolean fixed;


    public LocationInfo(String line) {
        fixed = false;
        location = line.split(" ")[0];
        if (line.contains("is at")) {
            fixed = true;
            x = line.split(" ")[3].split(",")[0];
            y = line.split(" ")[3].split(",")[1];
        }
        else if (line.contains("from")) {
            x = line.split(" ")[2].split(",")[0];
            y = line.split(" ")[2].split(",")[1];
            fromLocation = line.split(" ")[4];
            delta = true;
        }
        else if (line.contains("between")) {
            between = true;
            fromLocation = line.split(" ")[3];
            otherLocation = line.split(" ")[5];
        }
    }

    public String toString() {
        if (fromLocation == null) {
            return location + " at " + x + "," + y;
        }
        else {
            if (between) {
                return location + " between " + fromLocation + " and " + otherLocation;
            }
            if (delta) {
                return location + " at " + x + "," + y + " from " + fromLocation;
            }

        }
        return "";
    }
}


