import java.util.HashMap;

public class Day02 {

    public static String PATTERN = "roygbv";

    static void main() {

        String instructions = "rybryb";
        String partTwoInstructions = getPartTwoInstructions(instructions);
        System.out.println("Part one answer: " + processInstructions(instructions));
        System.out.println("Part two answer: " + processInstructions(partTwoInstructions));

    }

    public static int processInstructions(String instructions) {
        int distance = 0;
        int position = 0;

        for (int i = 0; i < instructions.length(); i++) {
            char currentInstruction = instructions.charAt(i);

            boolean reachedNextWayPoint = false;
            while (!reachedNextWayPoint) {
                position++;
                distance++;
                if (position == 6) {
                    position = 0;
                }
                if (PATTERN.charAt(position) == currentInstruction) {
                    reachedNextWayPoint = true;
                }
            }
        }

        return distance;
    }

    public static String getPartTwoInstructions(String instructions) {
        HashMap<String, Integer> instructionsMap = new HashMap<>();
        for (int i = 0; i < instructions.length(); i++) {
            String c = instructions.substring(i,i+1);
            if (instructionsMap.containsKey(c)) {
                instructionsMap.put(c, instructionsMap.get(c)+1);
            }
            else {
                instructionsMap.put(c, 1);
            }
        }

        String newInstructions = "";
        String longest = "";
        char waypoint = 'r';
        while (!instructionsMap.isEmpty()) {
            longest = findLongestAvailableWaypoint(instructionsMap, waypoint);
            int amount = instructionsMap.get(longest);
            for (int i = 0; i < amount; i++) {
                newInstructions += longest;
            }
            instructionsMap.remove(longest);
            waypoint = longest.charAt(0);
        }

        return newInstructions;
    }

    public static int getDistance(char letter, char nextLetter) {
        boolean reachedNextWayPoint = false;
        int position = PATTERN.indexOf(letter);
        int distance = 0;
        while (!reachedNextWayPoint) {
            position++;
            distance++;
            if (position == 6) {
                position = 0;
            }
            if (PATTERN.charAt(position) == nextLetter) {
                return distance;
            }
        }
        return 0;
    }

    public static String findLongestAvailableWaypoint(HashMap<String, Integer> instructionMap, char currentWayPoint) {
        int maxDistance = 0;
        String maxInstruction = "";
        for (String s : instructionMap.keySet()) {
            int distance = getDistance(currentWayPoint, s.charAt(0));
            if (distance > maxDistance) {
                maxDistance = distance;
                maxInstruction = s;
            }

        }
        return maxInstruction;
    }
}
