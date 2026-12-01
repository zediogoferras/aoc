public List<String> readInputFile() {
    File myObj = new File("inputs/input0.txt");
    List<String> result = new ArrayList<>();
    try (Scanner myReader = new Scanner(myObj)) {
        while (myReader.hasNextLine()) {
            String data = myReader.nextLine();
            result.add(data);
        }
    } catch (FileNotFoundException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
    }
    return result;
}

public void threeMostRepeatedNumbers() {
    List<String> inputList = readInputFile();
    Set<String> inputSet = new HashSet<String>(inputList);
    List<String> uniqueInputList = new ArrayList<>(inputSet);
    int[] appearanceCounter = new int[uniqueInputList.size()];
    // get how many times each number appears (map it by the unique list position)
    for (int i = 0; i < uniqueInputList.size(); i++) {
        int k = Collections.frequency(inputList, uniqueInputList.get(i));
        appearanceCounter[i] = k;
    }
    // get the 3 numbers that repeat the most
    int[] threeMostRepeated = new int[3];
    for (int i = 0; i < 3; i++) {
        int maxIndex = 0;
        for (int j = 1; j < appearanceCounter.length; j++) {
            maxIndex = appearanceCounter[j] > appearanceCounter[maxIndex] ? j : maxIndex;
        }
        appearanceCounter[maxIndex] = 0; // avoid counting the one who won now by resetting its value
        threeMostRepeated[i] = Integer.parseInt(uniqueInputList.get(maxIndex));
    }
    // multiply them
    int result = 1;
    System.out.println("The three numbers that repeat the most are:");
    for (int num : threeMostRepeated) {
        result *= num;
        System.out.println(num);
    }
    System.out.println("Result is:");
    System.out.println(result);
}

public void threeLeastRepeatedNumbers() {
    List<String> inputList = readInputFile();
    Set<String> inputSet = new HashSet<String>(inputList);
    List<String> uniqueInputList = new ArrayList<>(inputSet);
    int[] appearanceCounter = new int[uniqueInputList.size()];
    // get how many times each number appears (map it by the unique list position)
    for (int i = 0; i < uniqueInputList.size(); i++) {
        int k = Collections.frequency(inputList, uniqueInputList.get(i));
        appearanceCounter[i] = k;
    }
    // get the 3 numbers that repeat the least
    int[] threeLeastRepeated = new int[3];
    for (int i = 0; i < 3; i++) {
        int minIndex = 0;
        for (int j = 1; j < appearanceCounter.length; j++) {
            minIndex = appearanceCounter[j] < appearanceCounter[minIndex] ? j : minIndex;
        }
        appearanceCounter[minIndex] = Integer.MAX_VALUE; // avoid counting the one who won now by resetting its value
        threeLeastRepeated[i] = Integer.parseInt(uniqueInputList.get(minIndex));
    }
    // multiply them
    int result = 1;
    System.out.println("The three numbers that repeat the least are:");
    for (int num : threeLeastRepeated) {
        result *= num;
        System.out.println(num);
    }
    System.out.println("Result is:");
    System.out.println(result);
}

void main() {
    // DAY 1
    // threeMostRepeatedNumbers(); // problem 1
    threeLeastRepeatedNumbers(); // problem 2
}
