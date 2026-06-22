public class Gameboard {
    private Tile[][] tiles;
    private int score;
    private int gridSize = 4;

    public Gameboard() {
        tiles = new Tile[gridSize][gridSize];
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                tiles[i][j] = new Tile();
            }
        }
    }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public Tile[][] getTiles() { return tiles; }
    public Tile getTile(int x, int y) { return tiles[x][y]; }

    public void copyBoard(Gameboard inputBoard, Gameboard outputBoard) {
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                outputBoard.tiles[i][j].setValue(inputBoard.tiles[i][j].getValue());
            }
        }
    }
   
    public int[] listCollapse(int[] input) {
        int[] output = new int[input.length];
        int inputIndex = 0;
        int lookaheadInputIndex = 0;

        // Fill in _something_ for every value in the output array
        for (int outputIndex = 0; outputIndex < output.length; outputIndex++) {                    
            // Look for the first non-zero value in the input array
            while (inputIndex <= input.length) { 
                if (inputIndex >= input.length) { break; }
                if(input[inputIndex] == 0) inputIndex++; 
                else break;
            }

            // Case 1: We're at the end of the input array, so output is 0
            if (inputIndex >= input.length) {
                output[outputIndex] = 0;
                continue;
            }
            
            // Case 2: We have a valid input to place here, and there's nothing to collapse into it
            lookaheadInputIndex = inputIndex + 1;
            while (lookaheadInputIndex < input.length) { 
                if (input[lookaheadInputIndex] == input[inputIndex]) { break;}
                else { lookaheadInputIndex++; }
            }

            lookaheadInputIndex = inputIndex + 1;

            while (lookaheadInputIndex < input.length) {
                if (input[lookaheadInputIndex] != 0) break;
                else lookaheadInputIndex++;
            }

            // So this should give us the position of first non-zero value, and if it wasn't found, then lookaheadInputIndex should == input.length

            // Might be easier to divide into 3 cases from here:

            // Case 2: There is no subsequent non-zero values
            if(lookaheadInputIndex == input.length) { output[outputIndex] = input[inputIndex]; inputIndex++; continue;}

            // Case 3: There is a subsequent non-zero value, but it doesn't match the current value
            if(input[lookaheadInputIndex] != input[inputIndex]) { output[outputIndex] = input[inputIndex]; inputIndex++; continue;}

            // Case 4: There is a subsequent non-zero value, and it DOES match the current value (the only case remaining)
            this.setScore(this.getScore() + input[lookaheadInputIndex]);
            output[outputIndex] = 2*input[lookaheadInputIndex];
            inputIndex = lookaheadInputIndex + 1;
            

            if (lookaheadInputIndex >= input.length) {
                output[outputIndex] = input[inputIndex];
                inputIndex++;
                continue;
            }

            // Case 3: We have a valid input to place here, and there's something after it to collapse in
            this.setScore(this.getScore() + input[lookaheadInputIndex]);
            output[outputIndex] = 2*input[lookaheadInputIndex];
            inputIndex = lookaheadInputIndex + 1;
        }
        return output;
    }

    public boolean up() {
        boolean moved = false;
        int[] temp = new int[gridSize];
        for (int col = 0; col < gridSize; col++) {
            for (int row = 0; row < gridSize; row++) {
                temp[row] = tiles[row][col].getValue();
            }
            int[] newTemp = listCollapse(temp);
            for(int i = 0; i < gridSize; i++) {
                if(newTemp[i] != temp[i]) {
                    moved = true;
                    continue;
                }
            }
            temp = listCollapse(temp);
            for (int row = 0; row < gridSize; row++) {
                tiles[row][col].setValue(newTemp[row]);
            }
        }
        return moved;
    }
    public boolean down() {
        boolean moved = false;
        int[] temp = new int[gridSize];
        for (int col = 0; col < gridSize; col++) {
            for (int row = 0; row < gridSize; row++) {
                temp[row] = tiles[4-row-1][col].getValue();
            }
            int[] newTemp = listCollapse(temp);
            for(int i = 0; i < gridSize; i++) {
                if(newTemp[i] != temp[i]) {
                    moved = true;
                    continue;
                }
            }
            temp = listCollapse(temp);
            for (int row = 0; row < gridSize; row++) {
                tiles[4-row-1][col].setValue(newTemp[row]);
            }
        }
        return moved;
    }
    public boolean left() {
        boolean moved = false;
        int[] temp = new int[gridSize];
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                temp[col] = tiles[row][col].getValue();
            }
            int[] newTemp = listCollapse(temp);
            for(int i = 0; i < gridSize; i++) {
                if(newTemp[i] != temp[i]) {
                    moved = true;
                    continue;
                }
            }
            temp = listCollapse(temp);
            for (int col = 0; col < gridSize; col++) {
                tiles[row][col].setValue(newTemp[col]);
            }
        }
        return moved;
    }
    public boolean right() {
        boolean moved = false;
        int[] temp = new int[gridSize];
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                temp[col] = tiles[row][4-col-1].getValue();
            }
            int[] newTemp = listCollapse(temp);
            for(int i = 0; i < gridSize; i++) {
                if(newTemp[i] != temp[i]) {
                    moved = true;
                    continue;
                }
            }
            for (int col = 0; col < gridSize; col++) {
                tiles[row][4-col-1].setValue(newTemp[col]);
            }
        }
        return moved;
    }

    public void randomSpawn() {
        if (countEmptyTiles() == 0) { return; }
        boolean empty = true;
        int x = 0 , y = 0;
        double pickNumber = 0.00;
        while (empty) {
            x = (int) (Math.random() * gridSize);
            y = (int) (Math.random() * gridSize);
            pickNumber = Math.random();
            if (tiles[x][y].getValue() == 0) {
                if (pickNumber < 0.9) { tiles[x][y].setValue(2); } 
                else { tiles[x][y].setValue(4); }
                empty = false;
            }
        }
        // System.out.println("Spawned " + pickNumber + " at " + x + ", " + y);

    }
    public Tile[][] getBoard() { return tiles; }
    public int getHighestTile() {
        int highest = tiles[0][0].getValue();
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                if (tiles[i][j].getValue() > highest) highest = tiles[i][j].getValue();
            }
        }
        return highest;
    }

    public int countEmptyTiles() {
        int count = 0;
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                if (tiles[i][j].getValue() == 0) count++;
            }
        }
        return count;
    }

    public boolean gameOver() {
        if (countEmptyTiles() != 0) { return false; }
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize-1; col++) {
                if (tiles[row][col].getValue() == tiles[row][col+1].getValue()) { return false; }
            }
        }

        for (int row = 0; row < gridSize-1; row++) {
            for (int col = 0; col < gridSize; col++) {
                if (tiles[row][col].getValue() == tiles[row+1][col].getValue()) { return false; }
            }
        }

        return true;
    }


}
