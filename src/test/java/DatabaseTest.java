

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.Bun;
import praktikum.Database;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DatabaseTest {

    @Test
    @DisplayName("availableBuns возвращает корректный список булок")
    void testAvailableBuns() {
        Database db = new Database();
        List<Bun> buns = db.availableBuns();

        assertEquals(3, buns.size());
        assertEquals("black bun", buns.get(0).getName());
        assertEquals(100, buns.get(0).getPrice());
    }

    @Test
    @DisplayName("availableIngredients возвращает корректный список ингредиентов")
    void testAvailableIngredients() {
        Database db = new Database();
        List<Ingredient> ingredients = db.availableIngredients();

        assertEquals(6, ingredients.size());

        assertEquals(IngredientType.SAUCE, ingredients.get(0).getType());
        assertEquals("hot sauce", ingredients.get(0).getName());
        assertEquals(100, ingredients.get(0).getPrice());
    }
}
