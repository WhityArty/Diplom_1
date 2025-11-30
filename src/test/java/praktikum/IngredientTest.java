package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientTest {

    private final IngredientType type;
    private final String name;
    private final float price;

    public IngredientTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0} - {1} - {2}")
    public static Object[][] getData() {
        return new Object[][] {
                {IngredientType.SAUCE, "hot sauce", 100},
                {IngredientType.SAUCE, "sour cream", 200},
                {IngredientType.FILLING, "cutlet", 100},
                {IngredientType.FILLING, "dinosaur", 200}
        };
    }

    @Test
    public void getPriceShouldReturnCorrectPrice() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Цена ингредиента должна совпадать", price, ingredient.getPrice(), 0.001);
    }

    @Test
    public void getNameShouldReturnCorrectName() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Название ингредиента должно совпадать", name, ingredient.getName());
    }

    @Test
    public void getTypeShouldReturnCorrectType() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Тип ингредиента должен совпадать", type, ingredient.getType());
    }
}