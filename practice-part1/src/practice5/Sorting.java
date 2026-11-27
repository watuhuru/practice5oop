package practice5;

import java.util.Arrays;

/** Универсальные сортировки объектов, которые реализуют Comparable. */
public final class Sorting {
    private Sorting() { }

    public static <T extends Comparable<? super T>> void insertionSort(T[] list) {
        for (int i = 1; i < list.length; i++) {
            T key = list[i];
            int j = i - 1;
            while (j >= 0 && key.compareTo(list[j]) < 0) {
                list[j + 1] = list[j];
                j--;
            }
            list[j + 1] = key;
        }
    }

    public static <T extends Comparable<? super T>> void mergeSort(T[] list) {
        T[] buffer = list.clone();
        mergeSort(list, buffer, 0, list.length);
    }

    private static <T extends Comparable<? super T>> void mergeSort(
            T[] list, T[] buffer, int left, int right) {
        if (right - left <= 1) return;
        int middle = left + (right - left) / 2;
        mergeSort(list, buffer, left, middle);
        mergeSort(list, buffer, middle, right);

        int i = left, j = middle, k = left;
        while (i < middle && j < right) {
            if (list[i].compareTo(list[j]) <= 0) buffer[k++] = list[i++];
            else buffer[k++] = list[j++];
        }
        while (i < middle) buffer[k++] = list[i++];
        while (j < right) buffer[k++] = list[j++];
        System.arraycopy(buffer, left, list, left, right - left);
    }

    /** Создаёт новый массив, не меняя исходные, и сортирует его слиянием. */
    public static <T extends Comparable<? super T>> T[] combineAndSort(T[] first, T[] second) {
        T[] combined = Arrays.copyOf(first, first.length + second.length);
        System.arraycopy(second, 0, combined, first.length, second.length);
        mergeSort(combined);
        return combined;
    }
}
