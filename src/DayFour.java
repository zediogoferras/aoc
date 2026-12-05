import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class DayFour {

    static final String PATTERN = "roygbv";

    private static String transformSequenceIfPossible(String sequence, String sequenceToCompare) {
        // transforms '?' in sequence into sequenceToCompare compatible chars
        StringBuilder sb = new StringBuilder(sequence);
        for (int i = 0; i < Math.min(sb.length(), sequenceToCompare.length()); i++) {
            char c0 = sb.charAt(i);
            char c1 = sequenceToCompare.charAt(i);
            if (c0 == '?' && c1 != '?') {
                sb.setCharAt(i, c1);
            }
        }
        return sb.toString();
    }

    private static boolean sequencesAreCompatible(String sequence, String sequenceToCompare) {
        // checks if sequence is compatible with sequenceToCompare
        for (int i = 0; i < Math.min(sequence.length(), sequenceToCompare.length()); i++) {
            char c0 = sequence.charAt(i);
            char c1 = sequenceToCompare.charAt(i);
            if (c0 != c1 && c1 != '?') {
                return false;
            }
        }
        return true;
    }

    private static void getShortestBarCodeSequence(List<String> inputCodes) {
        int result = 0;
        for (int i = 0; i < inputCodes.size(); i++) {
            StringBuilder code = new StringBuilder(inputCodes.get(i));
            int n = code.length();

            boolean shortestSequenceFound = false;
            for (int sequenceLength = 1; sequenceLength <= n; sequenceLength++) {
                String currentSequence = code.substring(0, sequenceLength);

                for (int j = sequenceLength; j < n; j+=sequenceLength) {
                    String sequenceToCompare;
                    if (j+sequenceLength > n) {
                        // I use this for the extra case where the final sequence to be compared in the code
                        // is smaller than the sequenceLength
                        // in this case, what we want to compare is the remaining chars in the code with the first
                        // chars of the currentSequence
                        sequenceToCompare = code.substring(j, n);
                    }
                    else {
                        sequenceToCompare = code.substring(j, j+sequenceLength);
                    }

                    // convert ? in currentSequence to adjust to what is on sequenceToCompare's side, and overwrite it
                    currentSequence = transformSequenceIfPossible(currentSequence, sequenceToCompare);

                    if (!sequencesAreCompatible(currentSequence, sequenceToCompare)) {
                        shortestSequenceFound = false;
                        break;
                    }
                    shortestSequenceFound = true;
                }

                if (shortestSequenceFound) {
                    result += currentSequence.length();
                    break;
                }

            }
            if (!shortestSequenceFound) {
                // no shortest sequence found, so whole code has to be used
                result += code.length();
            }
        }

        System.out.println(result);

    }

    public static void getMultipleBarCodeSequences() {
        List<String> inputCodes = FileReaderHelper.readMultipleLines("inputs/input3.txt");
        getShortestBarCodeSequence(inputCodes);
    }

    public static void getBarCodeSequence() {
        List<String> inputCodes = FileReaderHelper.readMultipleLines("inputs/input3.txt");
        String inputCode = "";
        for(int i = 0; i < inputCodes.size(); i++) {
            inputCode += inputCodes.get(i);
        }
        getShortestBarCodeSequence(List.of(inputCode));
    }
}
