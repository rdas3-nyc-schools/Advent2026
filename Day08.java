void main() {
    StringBuilder password = new StringBuilder("fbgqtsvj");
    int start = 1387;
    int length = 16;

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
    password = new StringBuilder("fbgqtsvj");
    long partTwoAdd = 100000000000000L;
    StringBuilder partTwoPassword = new StringBuilder();
    for (long i = start + partTwoAdd; i < start + length + partTwoAdd; i++) {
        partTwoPassword.append(getLetterAt(password.toString(), password.length(), i));
    }
    System.out.println("Part two answer: " + partTwoPassword);
}

public static char getLetterAt(String password, int length, long index) {
    if (index <= length) {
        return password.charAt((int) (index - 1));
    }
    // First, see how many "iterations" we need to have the correct number of characters
    // I had to look this part up; not sure how you "figure" this out.
    long n = (long) ((-1 + Math.sqrt(-1 + 8.0 * (index - length))) / 2) + 1;

    // Second, figure out how long the String will be at that number of iterations
    long total = length + n * (n + 1) / 2;

    return getLetterAt(password, password.length(), total + n - index);
}
