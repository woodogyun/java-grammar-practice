package grammar.practice.functional.lambda;

import grammar.practice.functional.entity.Employee;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;


@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class ComparatorTest {

    private static Stream<Arguments> sortDataFactory() {
        return Stream.of(
                arguments(List.of("matthew", "alison", "jack", "sam", "dean"),
                        List.of("alison", "dean", "jack", "matthew", "sam"), "정렬1"),
                arguments(List.of("mon", "sum", "tue", "thu", "fri", "wed", "sat"),
                        List.of("fri", "mon", "sat", "sum", "thu", "tue", "wed"), "정렬2"));
    }

    private static Stream<Arguments> employeeDataFactory() {
        return Stream.of(
                arguments(List.of(
                                new Employee("matthew", "sales", 23),
                                new Employee("alison", "marketing", 43),
                                new Employee("jack", "development", 32),
                                new Employee("sam", "sales", 38),
                                new Employee("dean", "development", 23),
                                new Employee("alan", "development", 49),
                                new Employee("jupyter", "development", 23),
                                new Employee("jay", "development", 43)
                        )
                        , "23,23,23,32,38,43,43,49"
                        , "23-dean,23-jupyter,23-matthew,32-jack,38-sam,43-alison,43-jay,49-alan"
                        , "49-alan,43-alison,43-jay,38-sam,32-jack,23-dean,23-jupyter,23-matthew"
                ));
    }

    @ParameterizedTest
    @MethodSource("sortDataFactory")
    public void comparator_테스트(List<String> source, List<String> expected) {
        List<String> result = source.stream().sorted(String::compareTo).toList();
        assertEquals(expected, result);
    }

    @ParameterizedTest(name = "Comparator.comparing().thenComparing()을 이용한 다중 정렬")
    @MethodSource("employeeDataFactory")
    public void 다중_정렬하기(List<Employee> source, String expected, String multiExpected, String reversedExpected) {
        final Function<Employee, Integer> byAge = e -> e.getAge();
        final Function<Employee, String> byName = e -> e.getName();
        String sorted = source.stream()
                .sorted(Comparator.comparing(byAge).thenComparing(byName))
                .map(e -> e.getAge() + "-" + e.getName())
                .collect(Collectors.joining(","));
        assertEquals(multiExpected, sorted);

        Stream.of(sorted.split(",")).forEach(System.out::println);

        String reversedSorted = source.stream()
                .sorted(Comparator.comparing(byAge).reversed().thenComparing(byName))
                .map(e -> e.getAge() + "-" + e.getName())
                .collect(Collectors.joining(","));
        assertEquals(reversedExpected, reversedSorted);

        Stream.of(reversedSorted.split(",")).forEach(System.out::println);
    }


}
