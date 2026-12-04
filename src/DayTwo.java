public class DayTwo {
    static final String PATTERN = "roygbv";

    public static void robotMovingPattern() {
        String inputCode = FileReaderHelper.readSingleLine("inputs/input1.txt");

        int n = getNumberOfSteps(inputCode.toString());
        System.out.println("Result is:");
        System.out.println(n);
    }

    public static void prolongedRobotMovingPattern() {
        StringBuilder inputCode = new StringBuilder(FileReaderHelper.readSingleLine("inputs/input1.txt"));

        // get prolonged inputCode
        char lastSelectedChar = 'r';
        StringBuilder prolongedInputCode = new StringBuilder();
        for (int i = 0; i < inputCode.length(); i++) {
            int j = getFurthestAwayCharIndex(lastSelectedChar, inputCode.substring(i)) + i;
            char c = inputCode.charAt(j);
            prolongedInputCode.append(c);
            lastSelectedChar = c;
            if (i != j) {
                char iChar = inputCode.charAt(i);
                inputCode.setCharAt(j, iChar);
            }
        }

        int n = getNumberOfSteps(prolongedInputCode.toString());
        System.out.println("Result is:");
        System.out.println(n);
    }

    private static int getNumberOfSteps(String inputCode) {
        // helper for both robotMovingPattern() and prolongedRobotMovingPattern() to avoid repeating too much code

        int n = 0;
        int k = 0; // pattern string position iterator
        // iterate through the inputCode's chars
        for (int i = 0; i < inputCode.length(); i++) {
            char instructionChar = inputCode.charAt(i);
            // iterate through pattern using saved position iterator (k)
            for (int j = 0; j < PATTERN.length(); j++) {
                n++;
                k++;
                if (k == PATTERN.length()) {
                    // reset pattern string position iterator
                    k = 0;
                }
                char currentChar = PATTERN.charAt(k);
                if (currentChar == instructionChar) {
                    // break when desired char is found and go to next instruction
                    break;
                }
            }
        }
        return n;
    }

    private static int getFurthestAwayCharIndex(char c, String s) {
        // helper for prolongedRobotMovingPattern()
        // gets index furthest away (in PATTERN) char from c, contained in the String s

        int result = -1; // can use z as default one as it isn't in the PATTERN String
        int i = PATTERN.indexOf(c); // start loop in the position of last char (it's the furthest away)
        while (result == -1) {
            // iterate over PATTERN backwards until we find the furthest char available in s
            if (i < 0) {
                i = PATTERN.length()-1;
            }
            result = s.indexOf(PATTERN.charAt(i));
            i--;
        }
        return result;
    }
}

