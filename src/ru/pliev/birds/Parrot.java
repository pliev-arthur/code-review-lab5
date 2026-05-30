// FIXME:
// 1. super.sound в конструкторе — избыточно, достаточно sound.
// 2. Random создаётся при каждом вызове sing() — следует вынести в статическое поле.

/*
package ru.pliev.birds;

import java.util.Random;

public class Parrot extends Bird {
    public Parrot(String text) {
        super.sound = text;
    }
    public void setText(String text) {
        super.sound = text;
    }
    public String getText() {
        return sound;
    }
    @Override
    public void sing() {
        int min = 1, max = sound.length();
        Random random = new Random();
        int countFirstLetters = random.nextInt((max - min + 1) + min);
        System.out.println((sound + " ").substring(0, countFirstLetters));
    }
    @Override
    public String toString() {
        return "Вид птицы: Попугай; Говорит случайное число первых символов текста: " + sound;
    }
}
*/

// FIXTO:
package ru.pliev.birds;

import java.util.Random;

/**
 * Попугай. Повторяет заданный текст, произнося случайное число первых символов.
 */
public class Parrot extends Bird {

    private static final Random RANDOM = new Random();

    public Parrot(String text) {
        sound = text;
    }

    public void setText(String text) {
        sound = text;
    }

    public String getText() {
        return sound;
    }

    @Override
    public void sing() {
        int min = 1;
        int max = sound.length();
        int countFirstLetters = RANDOM.nextInt((max - min + 1) + min);
        System.out.println((sound + " ").substring(0, countFirstLetters));
    }

    @Override
    public String toString() {
        return "Вид птицы: Попугай; Говорит случайное число первых символов текста: " + sound;
    }
}