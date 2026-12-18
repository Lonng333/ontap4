import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    public NhanVienService service;
    @BeforeEach
    public void setService(){
        service = new NhanVienService();
    }

    @Test
    public void Test_01(){
        NhanVien n = new NhanVien("NV01","Long",19,2,100000f,"CNTT");
        service.them(n);
        assertEquals(1,service.getNv().size());
    }
    @Test
    public void Test_02(){
        NhanVien n = new NhanVien("NV01","Long",59,2,100000f,"CNTT");
        service.them(n);
        assertEquals(1,service.getNv().size());
    }
    @Test
    public void Test_03(){
        NhanVien n = new NhanVien("NV01","Long",60,2,100000f,"CNTT");
        service.them(n);
        assertEquals(1,service.getNv().size());
    }
    @Test
    public void Test_04(){
        NhanVien n = new NhanVien("NV01","Long",58,2,100000f,"CNTT");
        service.them(n);
        assertEquals(1,service.getNv().size());
    }
    @Test
    public void Test0_01(){
        NhanVien n = new NhanVien("NV01","Long",17,2,100000f,"CNTT");
        assertThrows(IllegalArgumentException.class,()->service.them(n));
    }
    @Test
    public void Test0_02(){
        NhanVien n = new NhanVien("NV01","Long",61,2,100000f,"CNTT");
        assertThrows(IllegalArgumentException.class,()->service.them(n));
    }
}