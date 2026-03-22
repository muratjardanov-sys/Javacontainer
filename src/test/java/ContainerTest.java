import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContainerTest {
    @Test
    void testAdd(){
        Container c = new Container();
        c.add(10);
        assertEquals(10,c.get(0));
    }

}
