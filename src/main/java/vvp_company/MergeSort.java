package vvp_company;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Сортировка слиянием (Merge Sort) с поддержкой контрольных точек (КТ).
 *
 * Контрольные точки:
 *   КТ1  — вход в mergeSort, проверка базового условия
 *   КТ2  — базовый случай: массив длиной <= 1, возврат
 *   КТ3  — вычисление mid, разделение массива
 *   КТ4  — рекурсивный вызов для левой половины
 *   КТ5  — рекурсивный вызов для правой половины
 *   КТ6  — вход в merge, инициализация слияния
 *   КТ7  — сравнение элементов из left и right
 *   КТ8  — дозапись остатка левой части
 *   КТ9  — дозапись остатка правой части
 *   КТ10 — возврат результата из merge
 */
public class MergeSort {

    private final boolean trackingEnabled = true;
    private final List<String> checkpointLog = new ArrayList<>();

    public int[] sort(int[] arr) {
        checkpointLog.clear();
        return mergeSort(arr);
    }

    public List<String> getCheckpointLog() { return List.copyOf(checkpointLog); }

    public String getCheckpointSequence() {
        return String.join("-", checkpointLog);
    }

    private int[] mergeSort(int[] arr) {
        checkpoint("КТ1");

        if (arr.length <= 1) {
            checkpoint("КТ2");
            return arr;
        }

        checkpoint("КТ3");
        var mid = arr.length / 2;

        checkpoint("КТ4");
        var left = mergeSort(Arrays.copyOfRange(arr, 0, mid));

        checkpoint("КТ5");
        var right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(left, right);
    }

    private int[] merge(int[] left, int[] right) {
        checkpoint("КТ6");
        var result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            checkpoint("КТ7");
            if (left[i] <= right[j]) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        if (i < left.length) {
            checkpoint("КТ8");
            while (i < left.length) result[k++] = left[i++];
        }

        if (j < right.length) {
            checkpoint("КТ9");
            while (j < right.length) result[k++] = right[j++];
        }

        checkpoint("КТ10");
        return result;
    }

    private void checkpoint(String name) {
        if (trackingEnabled) {
            checkpointLog.add(name);
        }
    }
}
