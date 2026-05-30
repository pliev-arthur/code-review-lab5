// FIXME:
// 1. super.sound в конструкторе — избыточно, достаточно sound.
// 2. Random создаётся при каждом вызове sing() — следует вынести в статическое поле.
// 3. Имя класса содержит кириллическую букву 'С'

/*
package ru.pliev.birds;

import java.util.Random;

public class Сuckoo extends Bird {
    public Сuckoo() {
        super.sound = "ку-ку";
    }
    public String getSound() {
        return sound;
    }
    @Override
    public void sing() {
        int min = 1, max = 10;
        Random random = new Random();
        int countCucu = random.nextInt((max - min + 1) + min);
        System.out.println((sound + " ").repeat(countCucu));
    }
    @Override
    public String toString() {
        return "Вид птицы: Кукушка; Издает случайное число раз от 1 до 10 звук: " + sound;
    }
}
*/

// FIXTO:
package ru.pliev.birds;

import java.util.Random;

/**
 * Кукушка. Издаёт звук "ку-ку" случайное количество раз (от 1 до 10).
 */
public class Сuckoo extends Bird {

    private static final Random RANDOM = new Random();

    public Сuckoo() {
        sound = "ку-ку";
    }

    public String getSound() {
        return sound;
    }

    @Override
    public void sing() {
        int min = 1;
        int max = 10;
        int countCucu = RANDOM.nextInt((max - min + 1) + min);
        System.out.println((sound + " ").repeat(countCucu));
    }

    @Override
    public String toString() {
        return "Вид птицы: Кукушка; Издает случайное число раз от 1 до 10 звук: " + sound;
    }
}