public static String seed = "fbgqtsvj";
public static int start = 1387;
public static int length = 16;

void main() {
    StringBuilder password = new StringBuilder(seed);
    int index = 0;
    while (password.length() < (start + length)) {
        String extract = password.substring(index, index + index + 1);
        String reverse = new StringBuilder(extract).reverse().toString();
        password.append(reverse);
        index++;
    }
    String realPassword = password.substring(start - 1, (start - 1) + length);
    IO.println("Part one answer: " + realPassword);

    // reset password
    long partTwoAdd = 100000000000000L;
    StringBuilder partTwoPassword = new StringBuilder();
    for (long i = start + partTwoAdd; i < start + length + partTwoAdd; i++) {
        partTwoPassword.append(getLetterAt(i));
    }
    IO.println("Part two answer: " + partTwoPassword);
}

public static char getLetterAt(long index) {
    while (index > seed.length()) {
        // First, see how many "iterations" we need to have the correct number of characters
        // I had to look this up (and use desmos); not sure how to "figure" this out otherwise
        long n = (long) ((-1 + Math.sqrt(-1 + 8.0 * (index - seed.length()))) / 2) + 1;

        // Second, figure out how long the String will be at that number of iterations
        long total = seed.length() + n * (n + 1) / 2;

        // Update index instead of making a recursive call
        index = total + n - index;
    }
    return seed.charAt((int) (index - 1));
}
