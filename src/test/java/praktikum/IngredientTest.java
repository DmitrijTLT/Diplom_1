package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;
import static praktikum.IngredientType.*;

// Тестовый класс для проверки функциональности класса Ingredient
@RunWith(Parameterized.class)
public class IngredientTest {

    // Параметры тестов
    @Parameterized.Parameter(0)
    public IngredientType type;
    @Parameterized.Parameter(1)
    public String name;
    @Parameterized.Parameter(2)
    public float price;

    // Экземпляр тестируемого класса
    private Ingredient ingredient;

    // Метод, возвращающий набор тестовых данных
    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {SAUCE, "hot sauce", 100},
                {FILLING, "cutlet", 100.0f}
        });
    }

    // Инициализация объекта Ingredient перед каждым тестом
    @Before
    public void setUp() {
        ingredient = new Ingredient(type, name, price);
    }

    // Проверяет, что метод getName() возвращает корректное имя ингредиента
    @Test
    public void getNameReturnsExpectedName() {
        assertEquals(String.format("Имя не совпадает: ожидалось \"%s\", получено \"%s\"", name, ingredient.getName()), name, ingredient.getName());
    }

    // Проверяет, что метод getPrice() возвращает корректную цену ингредиента
    @Test
    public void getPriceReturnsExpectedPrice() {
        assertEquals(String.format("Цена не совпадает: ожидалось %.2f, получено %.2f", price, ingredient.getPrice()), price, ingredient.getPrice(), 0.0001f);
    }

    // Проверяет, что метод getType() возвращает корректный тип ингредиента
    @Test
    public void getTypeReturnsExpectedType() {
        assertEquals(String.format("Тип не совпадает: ожидалось \"%s\", получено \"%s\"", type, ingredient.getType()), type, ingredient.getType());
    }
}
