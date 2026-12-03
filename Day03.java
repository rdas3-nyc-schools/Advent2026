void main() {
    ArrayList<String> lines = getFileData("src/data");
    int columns = lines.getFirst().length();
    int rows = lines.size();
    String[][] grid = new String[rows][columns];
    for (int i = 0; i < lines.size(); i++) {
        String line = lines.get(i);
        for (int j = 0; j < line.length(); j++) {
            String c = line.substring(j, j + 1);
            grid[i][j] = c;
        }
    }

    int partOneAnswer = getPartOneSquares(grid);
    int rotatedSquares = getPartTwoSquares(grid);
    IO.println("Part one answer: " + partOneAnswer);
    IO.println("Part two answer: " + (partOneAnswer + rotatedSquares));


}

public static int getPartTwoSquares(String[][] grid) {
    int rotatedSquares = 0;

    for (int i = 0; i < grid.length; i++) {
        for (int j = 0; j < grid[0].length; j++) {
            if (grid[i][j].equals("#")) {
                for (int r = i + 1; r < grid.length; r++) {
                    for (int c = 0; c < grid[0].length; c++) {
                        if (grid[r][c].equals("#")) {
                            if (c != j) {
                                boolean check = isRotatedSquare(i, j, r, c, grid);
                                if (check)
                                    rotatedSquares++;
                            }
                        }
                    }
                }
            }
        }
    }

    rotatedSquares /= 2;
    return rotatedSquares;
}

public static int getPartOneSquares(String[][] grid) {
    int answer = 0;
    for (int r = 0; r < grid.length; r++) {
        for (int c = 0; c < grid[0].length; c++) {
            if (grid[r][c].equals("#")) {
                for (int n = c + 1; n < grid[0].length; n++) {
                    if (grid[r][n].equals("#")) {
                        boolean check = isSquare(r, c, n, grid);
                        if (check)
                            answer++;
                    }
                }
            }
        }
    }
    return answer;

}

public static boolean isSquare(int topRow, int leftColumn, int rightColumn, String[][] grid) {
    int horizontalDistance = rightColumn - leftColumn;
    int bottomRow = topRow + horizontalDistance;

    try {
        return grid[bottomRow][leftColumn].equals("#") && grid[bottomRow][rightColumn].equals("#");
    } catch (IndexOutOfBoundsException outOfBounds) {
        return false;
    }
}

public static boolean isRotatedSquare(int topLeftRow, int topLeftColumn, int topRightRow, int topRightColumn, String[][] grid) {
    int bottomLeftRow = topLeftRow + (topRightColumn - topLeftColumn);
    int bottomLeftColumn = topLeftColumn - (topRightRow - topLeftRow);

    int bottomRightRow = topRightRow + (topRightColumn - topLeftColumn);
    int bottomRightColumn = topRightColumn - (topRightRow - topLeftRow);


    try {
        return grid[bottomLeftRow][bottomLeftColumn].equals("#") && grid[bottomRightRow][bottomRightColumn].equals("#");
    } catch (IndexOutOfBoundsException outOfBounds) {
        return false;
    }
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
