package praktikum;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BurgerReceiptTest {

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void receiptWithMultipleIngredientsShouldShowAll() {
        Bun bun = new Bun("test bun", 100);
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "hot sauce", 50);
        Ingredient filling = new Ingredient(IngredientType.FILLING, "cutlet", 80);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String receipt = burger.getReceipt();

        // Проверяем, что все ингредиенты отображаются
        assertTrue("Чек должен содержать hot sauce", receipt.contains("hot sauce"));
        assertTrue("Чек должен содержать cutlet", receipt.contains("cutlet"));
        assertTrue("Чек должен содержать sauce", receipt.contains("sauce"));
        assertTrue("Чек должен содержать filling", receipt.contains("filling"));

        // Проверяем структуру чека
        String[] lines = receipt.split("\n");
        boolean hasOpeningBun = false;
        boolean hasClosingBun = false;
        boolean hasPrice = false;
        int ingredientLines = 0;

        for (String line : lines) {
            if (line.contains("(==== test bun ====)")) {
                if (!hasOpeningBun) {
                    hasOpeningBun = true;
                } else {
                    hasClosingBun = true;
                }
            } else if (line.startsWith("= ") && line.endsWith(" =")) {
                ingredientLines++;
            } else if (line.startsWith("Price:")) {
                hasPrice = true;
            }
        }

        assertTrue("Чек должен содержать открывающую булочку", hasOpeningBun);
        assertTrue("Чек должен содержать закрывающую булочку", hasClosingBun);
        assertTrue("Чек должен содержать строку с ценой", hasPrice);
        assertEquals("Должно быть 2 строки с ингредиентами", 2, ingredientLines);
    }

    @Test
    public void receiptShouldLowerCaseIngredientTypes() {
        Bun bun = new Bun("test bun", 100);
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "test sauce", 50);
        Ingredient filling = new Ingredient(IngredientType.FILLING, "test filling", 80);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String receipt = burger.getReceipt();

        // Проверяем, что типы ингредиентов в нижнем регистре
        assertTrue("Тип sauce должен быть в нижнем регистре", receipt.contains("sauce"));
        assertTrue("Тип filling должен быть в нижнем регистре", receipt.contains("filling"));
        assertFalse("Тип SAUCE не должен быть в верхнем регистре", receipt.contains("SAUCE"));
        assertFalse("Тип FILLING не должен быть в верхнем регистре", receipt.contains("FILLING"));
    }
}