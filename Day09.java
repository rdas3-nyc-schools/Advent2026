void main() {
    ArrayList<String> lines = getFileData("src/data");
    for (int i = 0; i < lines.size(); i++) {
        String line = lines.get(i);
        line = "#" + line + "#";
        lines.set(i, line);
    }
    int lengthOfLine = lines.get(0).length();
    String border = "";
    for (int i = 0; i < lengthOfLine; i++) {
        border += "#";
    }
    lines.addFirst(border);
    lines.addLast(border);
    String[][] grid = parseGrid(lines);
    while (updateGrid(grid)) { }
    System.out.println("Part one answer: " + computePrintTime(grid));
    completeGrid(grid);
    System.out.println("Part two answer: " + computePrintTime(grid));
}

public static boolean updateGrid(String[][] grid) {
    for (int r = 0; r < grid.length; r++) {
        for (int c = 0; c < grid[0].length; c++) {
            if (grid[r][c].equals(".")) {
                ArrayList<String> possible = getPossibleTraces(grid, r, c);
                if (possible.size() == 1) {
                    grid[r][c] = possible.getFirst();
                    return true;
                }

            }
        }
    }
    return false;
}

public static long computePrintTime(String[][] grid) {
    long total = 0;
    for (int r = 1; r < grid.length-1; r++) {

        for (int c = 1; c < grid[0].length-1; c++) {
            total += (getPositionFactor(grid, r, c) * getTraceAmount(grid[r][c]));
        }
    }
    return total;
}

public static long getPositionFactor(String[][] grid, int row, int col) {
    return 1 + (row-1) + (1000L * (col-1));
}

public static long getTraceAmount(String trace) {
    if ("|".equals(trace)) {
        return 2;
    } else if ("-".equals(trace)) {
        return 3;
    } else if ("F".equals(trace)) {
        return 5;
    } else if ("7".equals(trace)) {
        return 7;
    } else if ("L".equals(trace)) {
        return 11;
    } else if ("J".equals(trace)) {
        return 13;
    }
    return 0;
}

public static void printGrid(String[][] grid) {
    for (String[] row : grid) {
        for (String item : row) {
            IO.print(item);
        }
        IO.println();
    }
}

public static ArrayList<String> getPossibleTraces(String[][] grid, int row, int column) {
    ArrayList<String> possibleTraces = new ArrayList<>();
    boolean topConnect = checkTop(grid, row, column);
    boolean bottomConnect = checkBottom(grid, row, column);
    boolean rightConnect = checkRight(grid, row, column);
    boolean leftConnect = checkLeft(grid, row, column);

    // can be | if top and bottom are true
    if (topConnect && bottomConnect) possibleTraces.add("|");

    // can be - if left and right are true
    if (leftConnect && rightConnect) possibleTraces.add("-");

    // can be F if right and down are true
    if (rightConnect && bottomConnect) possibleTraces.add("F");

    // can be 7 if left and down are true
    if (leftConnect && bottomConnect) possibleTraces.add("7");

    // can be L if top and right are true
    if (topConnect && rightConnect) possibleTraces.add("L");

    // can be J if top and left are true
    if (topConnect && leftConnect) possibleTraces.add("J");

    ArrayList<String> finalTraces = new ArrayList<String>();

    String top = grid[row-1][column];
    String bottom = grid[row+1][column];
    String left = grid[row][column-1];
    String right = grid[row][column+1];
    for (String possible : possibleTraces) {
        boolean leftCheck = left.equals("-") || left.equals("F") || left.equals("L");
        boolean topCheck = top.equals("|") || top.equals("7") || top.equals("F");
        boolean bottomCheck = bottom.equals("|") || bottom.equals("J") || bottom.equals("L");
        boolean rightCheck = right.equals("-") || right.equals("J") || right.equals("7");
        // -
        // top must NOT BE | 7 F
        // bottom must NOT BE | J L
        if (possible.equals("-")) {
            if (topCheck) continue;
            if (bottomCheck) continue;
        }

        // |
        // left must NOT BE - F L
        // right must NOT BE - J 7
        if (possible.equals("|")) {
            if (leftCheck) continue;
            if (rightCheck) continue;
        }

        // F
        // left must NOT BE - F L
        // top must NOT BE | 7 F
        if (possible.equals("F")) {
            if (leftCheck) continue;
            if (topCheck) continue;
        }

        // 7
        // top must NOT BE | 7 F
        // right must NOT BE - J 7
        if (possible.equals("7")) {
            if (topCheck) continue;
            if (rightCheck) continue;
        }

        // L
        // bottom must NOT BE | J L
        // left must NOT BE - F L
        if (possible.equals("L")) {
            if (bottomCheck) continue;
            if (leftCheck) continue;
        }

        // J
        // bottom must NOT BE | J L
        // right must NOT BE - J 7
        if (possible.equals("J")) {
            if (bottomCheck) continue;
            if (rightCheck) continue;
        }
        finalTraces.add(possible);
    }

    return finalTraces;
}

public static boolean checkTop(String[][] grid, int row, int column) {
    // can connect to top if it is . F 7 or |
    boolean topConnect = false;
    String above = grid[row - 1][column];
    if (above.equals(".") || above.equals("F") || above.equals("7") || above.equals("|")) {
        topConnect = true;
    }
    return topConnect;
}

public static boolean checkBottom(String[][] grid, int row, int column) {
    // can connect to bottom if . | L J
    boolean bottomConnect = false;
    String above = grid[row + 1][column];
    if (above.equals(".") || above.equals("L") || above.equals("J") || above.equals("|")) {
        bottomConnect = true;
    }
    return bottomConnect;
}

public static boolean checkRight(String[][] grid, int row, int column) {
    // can connect to right if . - 7 J
    boolean rightConnect = false;
    String above = grid[row][column + 1];
    if (above.equals(".") || above.equals("-") || above.equals("7") || above.equals("J")) {
        rightConnect = true;
    }
    return rightConnect;
}

public static boolean checkLeft(String[][] grid, int row, int column) {
    // can connect to left if . - F L
    boolean leftConnect = false;

    String above = grid[row][column - 1];
    if (above.equals(".") || above.equals("-") || above.equals("F") || above.equals("L")) {
        leftConnect = true;

    }
    return leftConnect;
}

public static String[][] parseGrid(ArrayList<String> lines) {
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
    return grid;
}

public static boolean completeGrid(String[][] grid) {

    if (hasInvalidOrPrematureLoop(grid)) {
        return false;
    }

    int targetRow = -1;
    int targetCol = -1;
    ArrayList<String> fewestPossibleTraces = null;

    for (int row = 1; row < grid.length - 1; row++) {
        for (int col = 1; col < grid[0].length - 1; col++) {
            if (grid[row][col].equals(".")) {
                ArrayList<String> possibleTraces = getPossibleTraces(grid, row, col);
                if (possibleTraces.isEmpty()) {
                    return false;
                }
                if (fewestPossibleTraces == null || possibleTraces.size() < fewestPossibleTraces.size()) {
                    fewestPossibleTraces = possibleTraces;
                    targetRow = row;
                    targetCol = col;
                }
            }
        }
    }

    if (targetRow == -1) {
        return !hasInvalidOrPrematureLoop(grid);
    }

    String[][] savedGrid = copyGrid(grid);
    for (String traceChoice : fewestPossibleTraces) {
        grid[targetRow][targetCol] = traceChoice;
        if (completeGrid(grid)) {
            return true;
        }
        restoreGrid(grid, savedGrid);
    }

    return false;
}

public static boolean hasInvalidOrPrematureLoop(String[][] grid) {
    int totalEmptyAndTraceCells = 0;
    for (int row = 1; row < grid.length - 1; row++) {
        for (int col = 1; col < grid[0].length - 1; col++) {
            if (!grid[row][col].equals("#")) {
                totalEmptyAndTraceCells++;
                if (grid[row][col].equals(".")) {
                    ArrayList<String> possible = getPossibleTraces(grid, row, col);
                    if (possible.isEmpty()) {
                        return true;
                    }
                }
            }
        }
    }

    boolean[][] visited = new boolean[grid.length][grid[0].length];

    for (int startRow = 1; startRow < grid.length - 1; startRow++) {
        for (int startCol = 1; startCol < grid[0].length - 1; startCol++) {
            String startCell = grid[startRow][startCol];
            if (startCell.equals("#") || startCell.equals(".") || visited[startRow][startCol]) {
                continue;
            }

            int connectedLength = 0;
            boolean connectsToEmptyDot = false;

            ArrayList<Integer> rowsToCheck = new ArrayList<>();
            ArrayList<Integer> colsToCheck = new ArrayList<>();
            rowsToCheck.add(startRow);
            colsToCheck.add(startCol);
            visited[startRow][startCol] = true;

            int index = 0;
            while (index < rowsToCheck.size()) {
                int currentRow = rowsToCheck.get(index);
                int currentCol = colsToCheck.get(index);
                index++;

                String currentTrace = grid[currentRow][currentCol];
                connectedLength++;

                // Check Top
                if (connectsUp(currentTrace)) {
                    String topNeighbor = grid[currentRow - 1][currentCol];
                    if (topNeighbor.equals("#")) return true;
                    if (topNeighbor.equals(".")) {
                        connectsToEmptyDot = true;
                    } else if (!connectsDown(topNeighbor)) {
                        return true;
                    } else if (!visited[currentRow - 1][currentCol]) {
                        visited[currentRow - 1][currentCol] = true;
                        rowsToCheck.add(currentRow - 1);
                        colsToCheck.add(currentCol);
                    }
                }

                // Check Bottom
                if (connectsDown(currentTrace)) {
                    String bottomNeighbor = grid[currentRow + 1][currentCol];
                    if (bottomNeighbor.equals("#")) return true;
                    if (bottomNeighbor.equals(".")) {
                        connectsToEmptyDot = true;
                    } else if (!connectsUp(bottomNeighbor)) {
                        return true;
                    } else if (!visited[currentRow + 1][currentCol]) {
                        visited[currentRow + 1][currentCol] = true;
                        rowsToCheck.add(currentRow + 1);
                        colsToCheck.add(currentCol);
                    }
                }

                // Check Left
                if (connectsLeft(currentTrace)) {
                    String leftNeighbor = grid[currentRow][currentCol - 1];
                    if (leftNeighbor.equals("#")) return true;
                    if (leftNeighbor.equals(".")) {
                        connectsToEmptyDot = true;
                    } else if (!connectsRight(leftNeighbor)) {
                        return true;
                    } else if (!visited[currentRow][currentCol - 1]) {
                        visited[currentRow][currentCol - 1] = true;
                        rowsToCheck.add(currentRow);
                        colsToCheck.add(currentCol - 1);
                    }
                }

                // Check Right
                if (connectsRight(currentTrace)) {
                    String rightNeighbor = grid[currentRow][currentCol + 1];
                    if (rightNeighbor.equals("#")) return true;
                    if (rightNeighbor.equals(".")) {
                        connectsToEmptyDot = true;
                    } else if (!connectsLeft(rightNeighbor)) {
                        return true;
                    } else if (!visited[currentRow][currentCol + 1]) {
                        visited[currentRow][currentCol + 1] = true;
                        rowsToCheck.add(currentRow);
                        colsToCheck.add(currentCol + 1);
                    }
                }
            }

            if (!connectsToEmptyDot && connectedLength < totalEmptyAndTraceCells) {
                return true;
            }
        }
    }

    return false;
}

public static boolean connectsUp(String trace) {
    return trace.equals("|") || trace.equals("L") || trace.equals("J");
}

public static boolean connectsDown(String trace) {
    return trace.equals("|") || trace.equals("7") || trace.equals("F");
}

public static boolean connectsLeft(String trace) {
    return trace.equals("-") || trace.equals("J") || trace.equals("7");
}

public static boolean connectsRight(String trace) {
    return trace.equals("-") || trace.equals("L") || trace.equals("F");
}

public static String[][] copyGrid(String[][] grid) {
    String[][] copy = new String[grid.length][grid[0].length];
    for (int row = 0; row < grid.length; row++) {
        for (int col = 0; col < grid[0].length; col++) {
            copy[row][col] = grid[row][col];
        }
    }
    return copy;
}

public static void restoreGrid(String[][] grid, String[][] savedGrid) {
    for (int row = 0; row < grid.length; row++) {
        for (int col = 0; col < grid[0].length; col++) {
            grid[row][col] = savedGrid[row][col];
        }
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
