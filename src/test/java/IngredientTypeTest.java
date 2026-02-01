

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class IngredientTypeTest {

    @Test
    @DisplayName("Перечисление IngredientType содержит SAUCE и FILLING")
    void testEnumValues() {
        IngredientType[] expected = {IngredientType.SAUCE, IngredientType.FILLING};
        IngredientType[] actual = IngredientType.values();

        assertArrayEquals(expected, actual);
    }
}
