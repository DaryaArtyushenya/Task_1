package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    @ParameterizedTest
    @MethodSource("bunSource")
    void testBunFields(String name, float price) {
        Bun bun = new Bun(name, price);

        assertEquals(name, bun.getName());
        assertEquals(price, bun.getPrice());
    }

    static Stream<Object[]> bunSource() {
        return Stream.of(
                new Object[]{"white bun", 100.5f},
                new Object[]{"black bun", 200f},
                new Object[]{"sesame", 150.75f}
        );
    }
}
