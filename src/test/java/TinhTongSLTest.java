import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSLTest {
    private TinhTongSL tt;
    @BeforeEach
    public void setUp(){
        tt=new TinhTongSL();
    }

    @Test
    public void HL_1_500(){
        assertEquals(499, tt.soLe(499,500));
    }

    @Test
    public void HL_1_(){
        assertEquals(1, tt.soLe(1,2));
    }

    @Test
    public void KHL_0(){
        assertThrows(IllegalArgumentException.class, ()->tt.soLe(0,1));
    }

    @Test
    public void KHL_501(){
        assertThrows(IllegalArgumentException.class,()->tt.soLe(4,501));
    }

    @Test
    public void HL_50(){
        assertEquals(625,tt.soLe(1,50));
    }
}