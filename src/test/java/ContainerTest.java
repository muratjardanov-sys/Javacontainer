import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContainerTest {
    @Test
    void testAdd(){
        Container c = new Container();
        c.add(10);
        assertEquals(10,c.get(0));
    }
    @Test
    void testRemove() {
        Container list = new Container();
        list.add(10);
        list.add(20);
        list.remove(0);
        assertEquals(20, list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    void testGrow() {
        Container list = new Container();

        for (int i = 0; i < 15; i++) {
            list.add(i);
        }
        assertEquals(15, list.size());
        assertEquals(14, list.get(14));
    }

}
