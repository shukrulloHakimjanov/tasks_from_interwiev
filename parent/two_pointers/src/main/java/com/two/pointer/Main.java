package com.two.pointer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/*
 * Этот класс содержит два метода для удаления дубликатов из отсортированного массива:
 *
 * 1. two_pointers(int[] nums)
 *    - Использует принцип "два указателя".
 *    - Проходит по массиву и сравнивает текущий элемент со следующим.
 *    - Добавляет число в результат только если оно отличается от следующего.
 *    - В конце отдельно добавляется последний элемент.
 *    - Результат: List<Integer> с уникальными элементами, сохранёнными в порядке.
 *
 *    Пример:
 *    Вход:  [1, 1, 1, 2, 2, 3, 3, 3, 6, 6, 10, 10]
 *    Выход: [1, 2, 3, 6, 10]
 *
 * 2. two_pointers_v2(int[] nums)
 *    - Использует HashSet.
 *    - Просто добавляет все элементы массива в Set (дубликаты автоматически убираются).
 *    - Результат: Set<Integer> (уникальные значения, но порядок не сохраняется).
 *
 *    Пример:
 *    Вход:  [1, 1, 2, 3, 3]
 *    Выход: [1, 2, 3] (порядок может отличаться)
 */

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
    public Set<Integer> two_pointers_v2(int[] nums) {
        if (nums.length == 0) return new HashSet<>();
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        return set;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 3, 3, 3, 3,6,6,10,10};
        Main obj = new Main();
        System.out.println(obj.two_pointers(arr));
        System.out.println(obj.two_pointers_v2(arr));
    }
}