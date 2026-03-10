package vvp_company;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("MergeSort")
class MergeSortTest {

    private MergeSort sorter;
    private static final Random RANDOM = new Random();

    @BeforeEach
    void setUp() {
        sorter = new MergeSort();
    }

    @Test
    @DisplayName("Пустой массив []")
    void testEmptyArray() {
        var arr = new int[]{};
        assertArrayEquals(arr, sorter.sort(arr));
    }

    @Test
    @DisplayName("Одноэлементный массив [42]")
    void testSingleElement() {
        var arr = new int[]{RANDOM.nextInt(-100, 100)};
        assertArrayEquals(arr, sorter.sort(arr));
    }

    @Test
    @DisplayName("Исходный массив не изменяется")
    void testOriginalNotMutated() {
        var original = new int[]{3, 1, 2};
        var copy = original.clone();
        sorter.sort(original);
        assertArrayEquals(copy, original, "Исходный массив не должен изменяться");
    }

    @Test
    @DisplayName("КТ: пустой массив - КТ1-КТ2")
    void testCheckpointsEmpty() {
        sorter.sort(new int[]{});

        var log = sorter.getCheckpointLog();
        assertEquals(List.of("КТ1", "КТ2"), log,
                "Пустой массив: только базовый случай");
    }

    @Test
    @DisplayName("КТ: один элемент [42] - КТ1-КТ2")
    void testCheckpointsSingle() {
        sorter.sort(new int[]{42});

        assertEquals(List.of("КТ1", "КТ2"), sorter.getCheckpointLog());
    }

    @Test
    @DisplayName("КТ: два элемента [3,1]")
    void testCheckpointsTwoElements() {
        sorter.sort(new int[]{3, 1});

        var log = sorter.getCheckpointLog();

        var expected = List.of(
                "КТ1",            // mergeSort([3,1])
                "КТ3",                      // mid=1
                "КТ4",                      // рекурсия left
                "КТ1", "КТ2",               // mergeSort([3])
                "КТ5",                      // рекурсия right
                "КТ1", "КТ2",               // mergeSort([1])
                "КТ6",                      // merge([3],[1])
                "КТ7",                      // сравнение
                "КТ8",                      // дозапись left
                "КТ10"                      // возврат
        );

        assertEquals(expected, log,
                "Последовательность КТ для [3,1] должна совпадать с эталоном.\n" +
                        "Получено: " + sorter.getCheckpointSequence());
    }

    @Test
    @DisplayName("КТ: уже отсортированный [1,2]")
    void testCheckpointsSortedPair() {
        sorter.sort(new int[]{1, 2});
        var log = sorter.getCheckpointLog();

        var expected = List.of(
                "КТ1", "КТ3",
                "КТ4", "КТ1", "КТ2",
                "КТ5", "КТ1", "КТ2",
                "КТ6", "КТ7",
                "КТ9",
                "КТ10"
        );

        assertEquals(expected, log,
                "Для [1,2] должна быть КТ9 (остаток правой), а не КТ8.\n" +
                        "Получено: " + sorter.getCheckpointSequence());
    }

    @Test
    @DisplayName("КТ: [4,2,7,1] - присутствуют все контрольные точки КТ1..КТ10")
    void testCheckpointsFourElementsAllPresent() {
        sorter.sort(new int[]{4, 2, 7, 1});
        var log = sorter.getCheckpointLog();

        for (var i = 1; i <= 10; i++) {
            final var kt = "КТ" + i;
            assertTrue(log.contains(kt),
                    "Контрольная точка " + kt + " должна присутствовать в трассировке");
        }
    }

    @Test
    @DisplayName("КТ: все одинаковые [5,5,5] - КТ8 всегда берёт left => не должно быть КТ7")
    void testCheckpointsAllEqualStability() {
        sorter.sort(new int[]{5, 5, 5});
        var log = sorter.getCheckpointLog();

        assertFalse(log.contains("КТ8"),
                "При одинаковых элементах КТ9 не должна встречаться (left[i]<=right[j] всегда)");
    }

    @Test
    @DisplayName("Большой массив (1000 элементов) - корректно отсортирован")
    void testLargeArray() {
        var n = 1000;

        var arr = RANDOM.ints().limit(n).toArray();

        var sorted = sorter.sort(arr);

        assertEquals(n, sorted.length);
        for (var i = 0; i < n - 1; i++) {
            assertTrue(sorted[i] <= sorted[i + 1],
                    "Элемент " + i + " должен быть <= элемента " + (i + 1));
        }
    }
}
