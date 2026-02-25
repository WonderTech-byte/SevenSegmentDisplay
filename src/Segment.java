import java.util.Arrays;

public class Segment {

    private final boolean[][] board;
    private int[] segmentBoardSwitch;

    Segment() {
        this.board = new boolean[9][5];
        this.segmentBoardSwitch = new int[8]; // 0-6 segments, 7 = master switch
    }

    public boolean is_on() {
        return segmentBoardSwitch[7] == 1;
    }


    private void turn_segment_on() {

        // A
        if (segmentBoardSwitch[0] == 1)
            for (int col = 0; col < 5; col++)
                board[0][col] = true;

        // B
        if (segmentBoardSwitch[1] == 1)
            for (int row = 0; row < 5; row++)
                board[row][4] = true;

        // C
        if (segmentBoardSwitch[2] == 1)
            for (int row = 4; row < 9; row++)
                board[row][4] = true;

        // D
        if (segmentBoardSwitch[3] == 1)
            for (int col = 0; col < 5; col++)
                board[8][col] = true;

        // E
        if (segmentBoardSwitch[4] == 1)
            for (int row = 4; row < 9; row++)
                board[row][0] = true;

        // F
        if (segmentBoardSwitch[5] == 1)
            for (int row = 0; row < 5; row++)
                board[row][0] = true;

        // G
        if (segmentBoardSwitch[6] == 1)
            for (int col = 0; col < 5; col++)
                board[4][col] = true;
    }

    public boolean[][] get_led(){
        return board;
    }

    public void writeDisplay(int[] array) {
        System.arraycopy(array, 0, segmentBoardSwitch, 0, 8);
        turn_segment_on();
        if (is_on()) {
            for (boolean[] ledSwitches : board) {
                for (boolean ledSwitch : ledSwitches) {
                    System.out.print(ledSwitch ? " #" : "  ");
                }
                System.out.println();
            }
        }
    }

    public void display(String numbers){
        int[] number = new int[8];
        if(numbers.length() == 8){
            for(int index = 0; index < numbers.length(); index++){
                number[index] = ((numbers.charAt(index) - '0'));
            }
        }
        writeDisplay(number);
    }


}
