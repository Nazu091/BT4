import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sps;
    @BeforeEach
    public void setUp(){
        sps = new SanPhamService();
    }

    @Test
    public void HL_1(){
        SanPham sp = new SanPham("sp01", "MayTinh",2025, 10f, 1,"SachLS");
        assertTrue(sps.them(sp));
    }

    @Test
    public void HL_200(){
        SanPham sp = new SanPham("sp01", "MayTinh",2025, 10f, 200,"SachLS");
        assertTrue(sps.them(sp));
    }

    @Test
    public void HL_201() {
        SanPham sp = new SanPham("sp01", "MayTinh", 2025, 10f, 201, "SachLS");
        assertThrows(IllegalArgumentException.class,()->sps.them(sp));
    }

    @Test
    public void HL_0() {
        SanPham sp = new SanPham("sp01", "MayTinh", 2025, 10f, 0, "SachLS");
        assertThrows(IllegalArgumentException.class,()->sps.them(sp));
    }
    @Test
    public void HL_20(){
        SanPham sp = new SanPham("sp01", "MayTinh",2025, 10f, 20,"SachLS");
        assertTrue(sps.them(sp));
    }
}