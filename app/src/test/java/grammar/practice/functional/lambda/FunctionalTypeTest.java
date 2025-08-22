package grammar.practice.functional.lambda;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class FunctionalTypeTest {

    @Test
    public void 함수형_인터페이스의_종류() {

    }

    @Test
    public void 입력값만_있는_경우() {
        Consumer<Integer> consumer = (x) -> System.out.println(x);
        consumer.accept(3);
    }

    @Test
    public void 출력값만_있는_경우() {
        Supplier<String> supplier = () -> "글자";
        String result = supplier.get();
        assertEquals("글자", result);
    }

    @Test
    public void 입출력이_모두_있는_경우() {
        Function<String, List<String>> function = (string) -> {
            return List.of(string);
        };
        assertEquals("korea", function.apply("korea").getFirst());
    }

    @Test
    public void 참거짓을_판단하는_경우() {
        Predicate<String> predicate = (string) -> "true".equals(string);
        assertFalse(predicate.test("false"));
    }

    @Test
    public void 인아웃_없는_인터페이스() {
        Runnable runnable = () -> System.out.println("run~");
        runnable.run();
    }
}
