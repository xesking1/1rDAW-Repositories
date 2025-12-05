import org.junit.jupiter.api.Test;
import org.springframework.util.Assert;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void weekDay() {

        Main miVariable = new Main();
        miVariable.weekDay(1);

        assertEquals("dijous",miVariable.weekDay(3),"El numero 3 corresponde al dia dijous");
    }
}