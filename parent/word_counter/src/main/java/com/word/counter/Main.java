package com.word.counter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Этот метод считает, сколько раз каждое слово встречается в строке,
 * и возвращает слова, которые встречаются ровно 'n' раз.
 *
 * Шаги:
 * 1. Предобработка строки: перевод в нижний регистр, удаление не букв, разделение на слова.
 * 2. Подсчёт частоты слов с помощью HashMap.
 * 3. Сбор слов, которые встречаются ровно 'n' раз.
 * 4. Возврат списка этих слов.
 */
public class Main {
    public List<String> word_counter(String str, int n) {
        String[] words = str.toLowerCase().replaceAll("[^a-z ]", "").split("\\s+");
        Map<String, Integer> freq = new HashMap<>();

        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == n) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Main m = new Main();
        System.out.println(m.word_counter("hello world hello qwerty world", 2));
    }
}