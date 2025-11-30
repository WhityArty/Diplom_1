package praktikum;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class IngredientTypeTest {

    @Test
    public void valuesShouldReturnAllTypes() {
        IngredientType[] types = IngredientType.values();
        assertEquals("Должно быть 2 типа ингредиентов", 2, types.length);
    }

    @Test
    public void valueOfShouldWorkForSauce() {
        IngredientType sauce = IngredientType.valueOf("SAUCE");
        assertEquals("SAUCE должен быть корректным значением", IngredientType.SAUCE, sauce);
    }

    @Test
    public void valueOfShouldWorkForFilling() {
        IngredientType filling = IngredientType.valueOf("FILLING");
        assertEquals("FILLING должен быть корректным значением", IngredientType.FILLING, filling);
    }

    @Test
    public void sauceToStringShouldReturnCorrectString() {
        assertEquals("SAUCE должен преобразовываться в строку правильно", "SAUCE", IngredientType.SAUCE.toString());
    }

    @Test
    public void fillingToStringShouldReturnCorrectString() {
        assertEquals("FILLING должен преобразовываться в строку правильно", "FILLING", IngredientType.FILLING.toString());
    }
}