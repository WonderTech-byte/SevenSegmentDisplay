import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class SegmentTest {

    Segment segment;
    @BeforeEach
    public void setup() {
        segment = new Segment();
    }

    @Test
    public void test_default_Switch_power(){
        assertFalse(segment.is_on());
    }

    @Test
    public void test_default_Switch_power_2(){
        assertFalse(segment.is_on());
        boolean[][] board = new boolean[9][5];
    }

    @Test
    public void test_segment_A(){
        int[] number = {1,0,0,0,0,0,0,1};
        segment.writeDisplay(number);
        boolean[][] led = {{true,true,true,true,true}};
        assertArrayEquals(led[0], segment.get_led()[0]);
    }

    @Test
    public void test_segment_B(){
        int[] number = {0,1,0,0,0,0,0,1};
        segment.writeDisplay(number);
        boolean[][] led = new boolean[9][5];
            for (int row = 0; row < 5; row++)
                led[row][4] = true;
        assertArrayEquals(led, segment.get_led());
    }

    @Test
    public void test_segment_C(){
        int[] number = {0,0,1,0,0,0,0,1};
        segment.writeDisplay(number);
        boolean[][] led = new boolean[9][5];
        for (int row = 4; row < 9; row++)
            led[row][4] = true;
        assertArrayEquals(led, segment.get_led());
    }

    @Test
    public void test_segment_D(){
        int[] number = {0,0,0,1,0,0,0,1};
        segment.writeDisplay(number);
        boolean[][] led = new boolean[9][5];
        for (int col = 0; col < 5; col++)
            led[8][col] = true;
        assertArrayEquals(led, segment.get_led());
    }

    @Test
    public void test_segment_E(){
        int[] number = {0,0,0,0,1,0,0,1};
        segment.writeDisplay(number);
        boolean[][] led = new boolean[9][5];
        for (int row = 4; row < 9; row++)
            led[row][0] = true;
        assertArrayEquals(led, segment.get_led());
    }

    @Test
    public void test_segment_F(){
        int[] number = {0,0,0,0,0,1,0,1};
        segment.writeDisplay(number);
        boolean[][] led = new boolean[9][5];
        for (int row = 0; row < 5; row++)
            led[row][0] = true;
        assertArrayEquals(led, segment.get_led());
    }

    @Test
    public void test_segment_G(){
        int[] number = {0,0,0,0,0,0,1,1};
        segment.writeDisplay(number);
        boolean[][] led = new boolean[9][5];
        Arrays.fill(led[4], true);
        assertArrayEquals(led, segment.get_led());
    }

}
