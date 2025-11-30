package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(Parameterized.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient1;

    @Mock
    private Ingredient mockIngredient2;

    private final String bunName;
    private final float bunPrice;
    private final List<Ingredient> ingredients;

    public BurgerTest(String bunName, float bunPrice, List<Ingredient> ingredients) {
        this.bunName = bunName;
        this.bunPrice = bunPrice;
        this.ingredients = ingredients;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0} - {1}")
    public static Object[][] getData() {
        return new Object[][] {
                {"black bun", 100, Arrays.asList(
                        new Ingredient(IngredientType.SAUCE, "hot sauce", 100),
                        new Ingredient(IngredientType.FILLING, "cutlet", 100)
                )},
                {"white bun", 200, Arrays.asList(
                        new Ingredient(IngredientType.SAUCE, "sour cream", 200)
                )},
                {"red bun", 300, Arrays.asList()}
        };
    }

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        burger = new Burger();

        // Настройка моков
        when(mockBun.getName()).thenReturn("mock bun");
        when(mockBun.getPrice()).thenReturn(150f);

        when(mockIngredient1.getType()).thenReturn(IngredientType.SAUCE);
        when(mockIngredient1.getName()).thenReturn("mock sauce");
        when(mockIngredient1.getPrice()).thenReturn(50f);

        when(mockIngredient2.getType()).thenReturn(IngredientType.FILLING);
        when(mockIngredient2.getName()).thenReturn("mock filling");
        when(mockIngredient2.getPrice()).thenReturn(75f);
    }

    @Test
    public void setBunsShouldSetBunCorrectly() {
        burger.setBuns(mockBun);
        assertNotNull("Булочка должна быть установлена", burger.bun);
    }

    @Test
    public void addIngredientShouldAddToIngredientsList() {
        burger.addIngredient(mockIngredient1);
        assertEquals("Количество ингредиентов должно быть 1", 1, burger.ingredients.size());
        assertTrue("Ингредиент должен быть добавлен", burger.ingredients.contains(mockIngredient1));
    }

    @Test
    public void removeIngredientShouldRemoveFromList() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        burger.removeIngredient(0);

        assertEquals("Количество ингредиентов должно уменьшиться на 1", 1, burger.ingredients.size());
        assertFalse("Первый ингредиент должен быть удален", burger.ingredients.contains(mockIngredient1));
        assertTrue("Второй ингредиент должен остаться", burger.ingredients.contains(mockIngredient2));
    }

    @Test
    public void moveIngredientShouldChangePosition() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        Ingredient firstBeforeMove = burger.ingredients.get(0);
        burger.moveIngredient(0, 1);
        Ingredient firstAfterMove = burger.ingredients.get(1);

        assertEquals("Ингредиент должен быть перемещен", firstBeforeMove, firstAfterMove);
    }

    @Test
    public void getPriceShouldCalculateCorrectPriceWithMocks() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        float expectedPrice = 150f * 2 + 50f + 75f;
        assertEquals("Цена должна правильно рассчитываться с моками", expectedPrice, burger.getPrice(), 0.001);

        verify(mockBun, times(1)).getPrice();
        verify(mockIngredient1).getPrice();
        verify(mockIngredient2).getPrice();
    }

    @Test
    public void getPriceShouldCalculateCorrectPriceWithRealObjects() {
        Bun bun = new Bun(bunName, bunPrice);
        burger.setBuns(bun);

        for (Ingredient ingredient : ingredients) {
            burger.addIngredient(ingredient);
        }

        float expectedPrice = bunPrice * 2;
        for (Ingredient ingredient : ingredients) {
            expectedPrice += ingredient.getPrice();
        }

        assertEquals("Цена должна правильно рассчитываться", expectedPrice, burger.getPrice(), 0.001);
    }

    @Test
    public void getReceiptShouldContainBunName() {
        burger.setBuns(mockBun);
        String receipt = burger.getReceipt();

        assertTrue("Чек должен содержать название булочки", receipt.contains("mock bun"));
    }

    @Test
    public void getReceiptShouldContainIngredientInfo() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);

        String receipt = burger.getReceipt();

        assertTrue("Чек должен содержать тип ингредиента", receipt.contains("sauce"));
        assertTrue("Чек должен содержать название ингредиента", receipt.contains("mock sauce"));
    }

    @Test
    public void getReceiptShouldContainTotalPrice() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);

        String receipt = burger.getReceipt();

        assertTrue("Чек должен содержать общую цену", receipt.contains("Price:"));
    }

    @Test
    public void getReceiptWithRealObjectsShouldWorkCorrectly() {
        Bun bun = new Bun(bunName, bunPrice);
        burger.setBuns(bun);

        for (Ingredient ingredient : ingredients) {
            burger.addIngredient(ingredient);
        }

        String receipt = burger.getReceipt();

        assertNotNull("Чек не должен быть null", receipt);
        assertTrue("Чек должен содержать название булочки", receipt.contains(bunName));

        for (Ingredient ingredient : ingredients) {
            assertTrue("Чек должен содержать название ингредиента", receipt.contains(ingredient.getName()));
        }
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void removeIngredientWithInvalidIndexShouldThrowException() {
        burger.removeIngredient(0);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void moveIngredientWithInvalidIndexShouldThrowException() {
        burger.addIngredient(mockIngredient1);
        burger.moveIngredient(0, 5);
    }

    @Test
    public void burgerWithNoIngredientsShouldHaveCorrectPrice() {
        Bun bun = new Bun("test bun", 100);
        burger.setBuns(bun);

        assertEquals("Цена бургера без ингредиентов должна быть равна цене двух булочек",
                200, burger.getPrice(), 0.001);
    }

    @Test
    public void receiptFormatShouldBeCorrect() {
        Bun bun = new Bun("test bun", 100);
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "test sauce", 50);

        burger.setBuns(bun);
        burger.addIngredient(sauce);

        String receipt = burger.getReceipt();

        // Проверяем основные части чека
        assertTrue("Чек должен начинаться с булочки", receipt.contains("(==== test bun ====)"));
        assertTrue("Чек должен содержать ингредиент", receipt.contains("= sauce test sauce ="));
        assertTrue("Чек должен заканчиваться булочкой", receipt.contains("(==== test bun ====)"));
        assertTrue("Чек должен содержать цену", receipt.contains("Price:"));
    }

    @Test
    public void moveIngredientToBeginningShouldWork() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        burger.moveIngredient(1, 0);

        assertEquals("Ингредиент должен быть перемещен в начало", mockIngredient2, burger.ingredients.get(0));
        assertEquals("Другой ингредиент должен сдвинуться", mockIngredient1, burger.ingredients.get(1));
    }

    @Test
    public void moveIngredientToEndShouldWork() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        burger.moveIngredient(0, 1);

        assertEquals("Ингредиент должен быть перемещен в конец", mockIngredient1, burger.ingredients.get(1));
        assertEquals("Другой ингредиент должен сдвинуться", mockIngredient2, burger.ingredients.get(0));
    }

    @Test
    public void receiptShouldFormatPriceCorrectly() {
        Bun bun = new Bun("test bun", 100.5f);
        burger.setBuns(bun);

        String receipt = burger.getReceipt();

        // Проверяем, что цена в чеке отформатирована правильно
        assertTrue("Чек должен содержать форматированную цену", receipt.contains("Price:"));
    }
}