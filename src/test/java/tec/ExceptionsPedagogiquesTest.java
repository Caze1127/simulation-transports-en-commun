package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Expérimentation illustrative : exceptions contrôlées et non contrôlées. */
class ExceptionsPedagogiquesTest {
    private void leverNonControlee() { throw new NullPointerException("Attention"); }
    private void leverControlee() throws ClassNotFoundException {
        throw new ClassNotFoundException("Attention");
    }
    @Test void testExceptionNonControlee() {
        assertThrows(NullPointerException.class, this::leverNonControlee);
    }
    @Test void testExceptionControlee() throws ClassNotFoundException {
        assertThrows(ClassNotFoundException.class, this::leverControlee);
    }
}
