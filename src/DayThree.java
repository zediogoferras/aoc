import java.util.List;

public class DayThree {
    public static void getNumberOfGridAlignedSquares() {
        List<String> inputRows = FileReaderHelper.readMultipleLines("inputs/input2.txt");
        char map[][] = getMapFromInputRows(inputRows);
        int n = map.length; // number of rows
        int m = map[0].length; // number of columns

        int numberOfSquares = 0; // number of squares
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // here we select the position we want to use as a starting point, and for each
                // starting point, we will check for squares in every position until the end of the map

                if (map[i][j] == '#'){ // only start searching if starting point is a tree
                    for (int k = 1; k < Math.min(n-i, m-j); k++) {
                        // check every possible edge of the square, for every possible square length
                        if (map[i+k][j] == '#' && map[i][j+k] == '#' && map[i+k][j+k] == '#') {
                            numberOfSquares++;
                        }
                    }
                }

            }
        }

        System.out.println("Result is:");
        System.out.println(numberOfSquares);
    }

    public static void getNumberOfAllSquares() {
        List<String> inputRows = FileReaderHelper.readMultipleLines("inputs/input2.txt");
        char map[][] = getMapFromInputRows(inputRows);
        int n = map.length; // number of rows
        int m = map[0].length; // number of columns

        int numberOfSquares = 0; // number of squares
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // here we select the position we want to use as a starting point, and for each
                // starting point, we will check for squares in every position until the end of the map

                if (map[i][j] == '#'){ // only start searching if starting point is a tree
                    // I think this is a very dumb way of doing it (especially the intermediary if statement)
                    // there is probably a much better way of doing this using real math, but I tried to solve this
                    // the best I could without googling it and came up with this, and thought it was pretty funny

                    for (int k = 1; k < m-j; k++) { // horizontal shift from 1st to 2nd edge
                        for (int l = 0; k+l < n-i; l++) { // vertical shift from 1st to 2nd edge
                            // calculate all possible edges positions
                            int secondEdgeRow = i+l;
                            int secondEdgeCol = j+k;
                            int thirdEdgeRow = secondEdgeRow+k;
                            int thirdEdgeCol = secondEdgeCol-l;
                            int finalEdgeRow = thirdEdgeRow-l;
                            int finalEdgeCol = thirdEdgeCol-k;

                            if (thirdEdgeCol < 0 || finalEdgeCol < 0) {
                                // do not check coordinates out of bounds (behind)
                                // this happens because from the third edge onwards, we start decreasing columns, so
                                // it can leave to a negative value, which would be out of bounds if the first edge
                                // is from one of the first columns
                                continue;
                            }

                            char secondEdge = map[secondEdgeRow][secondEdgeCol];
                            char thirdEdge = map[thirdEdgeRow][thirdEdgeCol];
                            char finalEdge = map[finalEdgeRow][finalEdgeCol];

                            if (secondEdge == '#' && thirdEdge == '#' && finalEdge == '#') {
                                numberOfSquares++;
                            }
                        }
                    }
                }

            }
        }

        System.out.println("Result is:");
        System.out.println(numberOfSquares);
    }

    private static char[][] getMapFromInputRows(List<String> inputRows){
        int numberOfRows = inputRows.size();
        int numberOfColumns = inputRows.get(0).length();
        char map[][] = new char[numberOfRows][numberOfColumns];
        for (int i = 0; i < numberOfRows; i++) {
            String row = inputRows.get(i);
            for (int j = 0; j < numberOfColumns; j++) {
                map[i][j] = row.charAt(j);
            }
        }
        return map;
    }

}
