package com.two.pointer;
import java.util.ArrayList;
import java.util.List;

/*
 * Этот метод удаляет подряд идущие дубликаты из отсортированного массива.
 * В результате остаётся только одно вхождение каждого числа.
 *
 * Шаги:
 * 1. Если массив пустой → вернуть пустой список.
 * 2. Создать список для хранения уникальных чисел.
 * 3. Пройти по массиву:
 *      - Сравнить текущее число со следующим.
 *      - Если они разные → добавить текущее число в список.
 * 4. Последний элемент добавить отдельно (он всегда уникален по сравнению со следующим).
 * 5. Вернуть список уникальных чисел.
 *
 * Пример:
 * Вход: [1, 1, 1, 2, 2, 3, 3, 3, 6, 6, 10, 10]
 * Выход: [1, 2, 3, 6, 10]
 * */


public class Main {
    public List<Integer> two_pointers(int[] nums) {
        if (nums.length == 0) return new ArrayList<>();

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] != nums[i + 1]) {
                list.add(nums[i]);
            }
        }

        list.add(nums[nums.length - 1]);

        return list;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 3, 3, 3, 3,6,6,10,10};
        Main obj = new Main();
        System.out.println(obj.two_pointers(arr));
    }
}