package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

// Тестовый класс для проверки функциональности класса Bun
@RunWith(Parameterized.class)
public class BunTest {

    // Поля для параметров тестов
    @Parameterized.Parameter(0)
    public String name;
    @Parameterized.Parameter(1)
    public float price;

    // Экземпляр тестируемого класса
    private Bun bun;

    // Метод, возвращающий набор тестовых данных
    @Parameterized.Parameters(name = "{index}: bun({0}, {1}) => name={2}, price={3}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Black Bun", 100},
                {"White Bun", 200.0f}
        });
    }

    // Инициализация объекта Bun перед каждым тестом
    @Before
    public void setUp() {
        bun = new Bun(name, price);
    }

    // Проверяет, что метод getName() возвращает корректное имя булочки
    @Test
    public void getNameReturnsCorrectName() {
        assertEquals(String.format("Имя не совпадает: ожидалось \"%s\", получено \"%s\"", name, bun.getName()), name, bun.getName());
    }

    // Проверяет, что метод getPrice() возвращает корректную цену булочки
    @Test
    public void getPriceReturnsCorrectPrice() {
        assertEquals(String.format("Цена не совпадает: ожидалось %.2f, получено %.2f", price, bun.getPrice()), price, bun.getPrice(), 0.0001f);
    }
}