void main() {
    ArrayList<String> codes = getFileData("src/data");

    int partOneAnswer = 0;
    for (String code : codes) {
        partOneAnswer += getAnswer(code);
    }

    StringBuilder longCode = new StringBuilder();
    for (String code : codes) {
        longCode.append(code);
    }

    int partTwoAnswer = getAnswer(longCode.toString());

    IO.println("Part one answer: " + partOneAnswer);
    IO.println("Part two answer: " + partTwoAnswer);
}

public static int getAnswer(String code) {

    int unique = findUniqueChars(code);
    if (unique == 0) {
        return 1;
    } else if (unique == 1) {
        return 1;
    } else {
        for (int splitLength = unique; splitLength <= code.length(); splitLength++) {
            String[] subCodes = splitByLength(code, splitLength).split(",");
            int desiredLength = subCodes[0].length();
            for (int c = 0; c < subCodes.length; c++) {
                StringBuilder currentCode = new StringBuilder(subCodes[c]);
                if (currentCode.length() != desiredLength) {
                    int addQ = desiredLength - currentCode.length();
                    for (int a = 0; a < addQ; a++) {
                        currentCode.append("?");
                    }
                    subCodes[c] = currentCode.toString();
                }
            }
            boolean check = checkValidSplit(subCodes);
            if (check) {
                return subCodes[0].length();
            }
        }
    }

    return 0;
}

public static boolean checkValidSplit(String[] subCodes) {
    int lengthCheck = subCodes[0].length();

    for (int i = 0; i < lengthCheck; i++) {
        HashSet<String> letters = new HashSet<>();
        for (String subCode : subCodes) {
            letters.add(subCode.charAt(i) + "");
        }
        letters.remove("?");
        if (letters.size() > 1) return false;
    }
    return true;
}

public static String splitByLength(String code, int length) {
    StringBuilder codeSplit = new StringBuilder();
    int currentIndex = 0;
    while (currentIndex < code.length()) {
        String currentChar = code.substring(currentIndex, currentIndex + 1);
        codeSplit.append(currentChar);
        if ((currentIndex + 1) % length == 0 && currentIndex != code.length() - 1) {
            codeSplit.append(",");
        }
        currentIndex++;
    }

    return codeSplit.toString();
}

public static int findUniqueChars(String code) {
    HashSet<String> uniqueChars = new HashSet<>();
    for (int j = 0; j < code.length(); j++) {
        String c = code.substring(j, j + 1);
        if (!c.equals("?")) {
            uniqueChars.add(c);
        }
    }
    return uniqueChars.size();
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
