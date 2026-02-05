package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

// Тестовый класс для проверки функциональности класса Database
@RunWith(Parameterized.class)
public class DatabaseBunTest {

    // Параметры теста, передаваемые из метода data()
    private final String name;
    private final float price;
    private final int index;

    // Экземпляр тестируемого класса
    Database database;
    // Список доступных булочек
    List<Bun> buns;

    // Конструктор для передачи параметров теста
    public DatabaseBunTest(int index, String name, float price) {
        this.index = index;
        this.name = name;
        this.price = price;
    }

    // Инициализация объекта Database и получение списков булочек перед каждым тестом
    @Before
    public void setUp() {
        database = new Database();
        buns = database.availableBuns();
    }

    // Метод, возвращающий набор тестовых данных
    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {0, "black bun", 100},
                {1, "white bun", 200},
                {2, "red bun", 300}
        });
    }

    // Проверяем, что список булочек не равен null, содержит 3 элемента, булочка по заданному индексу имеет правильное имя и цену
    @Test
    public void availableBunsReturnListOfBuns() {
        Bun bun = buns.get(index);
        assertNotNull("Список булочек не должен быть null", buns);
        assertEquals("Должно быть 3 вида булочек", 3, buns.size());
        assertEquals(String.format("Имя булочки под индексом %d", index), name, bun.getName());
        assertEquals(String.format("Цена булочки под индексом %d", index), price, bun.getPrice(), 0.0001f);
    }
}
