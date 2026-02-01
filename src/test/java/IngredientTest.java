

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    @ParameterizedTest
    @MethodSource("ingredientSource")
    @DisplayName("Проверка корректности создания ингредиента и геттеров")
    void testIngredientFields(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertEquals(type, ingredient.getType());
        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice());
    }

    static Stream<Arguments> ingredientSource() {
        return Stream.of(
                Arguments.of(IngredientType.SAUCE, "Ketchup", 15.5f),
                Arguments.of(IngredientType.FILLING, "Beef", 120.0f),
                Arguments.of(IngredientType.SAUCE, "Mustard", 10.0f)
        );
    }
}
