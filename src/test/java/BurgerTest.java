

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient ing1;

    @Mock
    private Ingredient ing2;

    @Mock
    private Ingredient ing3;

    private Burger burger;

    @BeforeEach
    void setUp() {
        burger = new Burger();
    }

    @Test
    @DisplayName("setBuns устанавливает булочку")
    void testSetBuns() {
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    @DisplayName("addIngredient добавляет ингредиент")
    void testAddIngredient() {
        burger.addIngredient(ing1);
        assertEquals(1, burger.ingredients.size());
        assertEquals(ing1, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("removeIngredient удаляет ингредиент по индексу")
    void testRemoveIngredient() {
        burger.addIngredient(ing1);
        burger.addIngredient(ing2);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(ing2, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("moveIngredient корректно перемещает ингредиенты")
    void testMoveIngredient() {
        burger.addIngredient(ing1);
        burger.addIngredient(ing2);
        burger.addIngredient(ing3);

        burger.moveIngredient(0, 2);

        assertEquals(List.of(ing2, ing3, ing1), burger.ingredients);
    }

    @Test
    @DisplayName("getPrice корректно считает цену бургера")
    void testGetPrice() {
        when(bun.getPrice()).thenReturn(100f);
        when(ing1.getPrice()).thenReturn(20f);
        when(ing2.getPrice()).thenReturn(30f);

        burger.setBuns(bun);
        burger.addIngredient(ing1);
        burger.addIngredient(ing2);

        float price = burger.getPrice();

        assertEquals(250f, price);
    }

    @Test
    @DisplayName("getReceipt формирует корректный чек")
    void testGetReceipt() {
        when(bun.getName()).thenReturn("Black Bun");
        when(bun.getPrice()).thenReturn(100f);

        when(ing1.getName()).thenReturn("Hot Sauce");
        when(ing1.getType()).thenReturn(IngredientType.SAUCE);
        when(ing1.getPrice()).thenReturn(50f);

        burger.setBuns(bun);
        burger.addIngredient(ing1);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("Black Bun"));
        assertTrue(receipt.contains("sauce Hot Sauce"));
        assertTrue(receipt.contains("Price: 250.000000"));
    }
    @Test
    @DisplayName("getReceipt корректно выводит несколько ингредиентов")
    void testGetReceiptMultipleIngredients() {
        when(bun.getName()).thenReturn("Black Bun");
        when(bun.getPrice()).thenReturn(100f);

        when(ing1.getName()).thenReturn("Hot Sauce");
        when(ing1.getType()).thenReturn(IngredientType.SAUCE);
        when(ing1.getPrice()).thenReturn(50f);

        when(ing2.getName()).thenReturn("Beef");
        when(ing2.getType()).thenReturn(IngredientType.FILLING);
        when(ing2.getPrice()).thenReturn(70f);

        burger.setBuns(bun);
        burger.addIngredient(ing1);
        burger.addIngredient(ing2);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("sauce Hot Sauce"));
        assertTrue(receipt.contains("filling Beef"));
    }


}
