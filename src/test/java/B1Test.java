import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class B1Test {
    public B1 b1;
    @BeforeEach
    public void setB1(){
        b1 = new B1();
    }

    @Test
    public void test1(){
        assertEquals(5000,b1.phiguixe(1));
    }
    @Test
    public void test2(){
        assertEquals(10000,b1.phiguixe(4.5F));
    }
    @Test
    public void test3(){
        assertEquals(20000,b1.phiguixe(24));
    }

    @Test
    public void test4(){
        assertThrows(IllegalArgumentException.class,()->b1.phiguixe(-1));
    }
    @Test
    public void test5(){
        assertThrows(IllegalArgumentException.class,()->b1.phiguixe(25));
    }
}