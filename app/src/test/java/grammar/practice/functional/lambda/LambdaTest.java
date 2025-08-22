package grammar.practice.functional.lambda;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class LambdaTest {

    // 람다식이란?
    // 메서드를 수식만으로 추상화 한 것

    @Test
    public void 자바의_익명_클래스() {
        Plus plusOperation = new Plus() {
            @Override
            public int operate(int x, int y) {
                return x + y;
            }
        };
        int result = plusOperation.operate(2, 4);
        assertEquals(6, result);
    }

    @Test
    public void 메서드_추상화한_람다식() {
        Plus plus = (x, y) -> x + y;
        int result = plus.operate(2, 4);
        assertEquals(6, result);
    }

    @Test
    public void 프로세스_정의를_여러줄로_사용할_경우() {
        Plus plus = ((x, y) -> {
            int result = x + y;
            return result;
        });
        assertEquals(6, plus.operate(2, 4));
    }

    @Test
    public void 함수를_파라미터로_넘기기() {
        int result = operator((x, y) -> x + y, 2, 4);
        assertEquals(6, result);

        result = operator((x, y) -> x * y, 2, 4);
        assertEquals(8, result);

        result = operator((x, y) -> x - y, 2, 4);
        assertEquals(-2, result);
    }

    private int operator(Operator oper, int x, int y) {
        return oper.operate(x, y);
    }


}
