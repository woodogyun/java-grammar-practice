package grammar.practice.functional.lambda;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class CollectionTest {

    private static Stream<Arguments> dataListFactory() {
        return Stream.of(
                arguments(
                        List.of("Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George", "Hannah"),
                        List.of("ALICE", "BOB", "CHARLIE", "DIANA", "ETHAN", "FIONA", "GEORGE", "HANNAH"),
                        "대문자로 바꾸기")
        );
    }

    private static Stream<Arguments> filterDataFactory() {
        return Stream.of(
                arguments(
                        List.of("Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George", "Hannah"),
                        List.of("ALICE", "BOB", "CHARLIE", "DIANA", "ETHAN", "FIONA", "GEORGE", "HANNAH"),
                        "a"),
                arguments(
                        List.of("Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George", "Hannah"),
                        List.of("ALICE", "BOB", "CHARLIE", "DIANA", "ETHAN", "FIONA", "GEORGE", "HANNAH"),
                        "s"),
                arguments(
                        List.of("Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George", "Hannah"),
                        List.of("ALICE", "BOB", "CHARLIE", "DIANA", "ETHAN", "FIONA", "GEORGE", "HANNAH"),
                        "m")
        );
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("dataListFactory")
    public void 컬렉션을_이터레이트하는_기존의_방법(List<String> source, List<String> expected, String testTitle) {
        List<String> upperNames = new ArrayList<>();
        for (String name : source) {
            upperNames.add(name.toUpperCase());
        }
        assertEquals(expected, upperNames);
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("dataListFactory")
    public void 컬렉션을_foreach메소드를_사용하는방법(List<String> source, List<String> expected, String testTitle) {
        List<String> upperNames = new ArrayList<>();
        source.forEach(name -> upperNames.add(name.toUpperCase()));
        assertEquals(expected, upperNames);
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("dataListFactory")
    public void 컬렉션을_stream을_이용하는방법(List<String> source, List<String> expected, String testTitle) {
        List<String> list = source.stream().map((name) -> name.toUpperCase()).toList();
        assertEquals(expected, list);
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("dataListFactory")
    public void stream을_filter_이용하는방법(List<String> source, List<String> expected, String testTitle) {
        boolean hasA = "Alice".contains("A");
        assertTrue(hasA);
    }

//    @ParameterizedTest
//    @MethodSource("dataListFactory")
//    public void stream을_reduce_이용하는방법(List<String> source, List<String> expected, String separator) {
//        Optional<String> reduce = source.stream().reduce((acc, next) -> acc + separator + next);
//    }

}
