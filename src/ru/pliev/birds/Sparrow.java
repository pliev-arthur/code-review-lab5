// FIXME:
// 1. super.sound в конструкторе — избыточно, достаточно sound

/*
package ru.pliev.birds;

public class Sparrow extends Bird {
    public Sparrow() {
        super.sound = "чырык";
    }

    public String getSound() {
        return sound;
    }

    @Override
    public void sing() {
        System.out.println(sound);
    }

    @Override
    public String toString() {
        return "Вид птицы: Воробей; Издает звук: " + sound;
    }
}
*/

// FIXTO:
package ru.pliev.birds;

/**
 * Воробей. Издаёт звук "чырык".
 */
public class Sparrow extends Bird {

    public Sparrow() {
        sound = "чырык";
    }

    public String getSound() {
        return sound;
    }

    @Override
    public void sing() {
        System.out.println(sound);
    }

    @Override
    public String toString() {
        return "Вид птицы: Воробей; Издает звук: " + sound;
    }
}