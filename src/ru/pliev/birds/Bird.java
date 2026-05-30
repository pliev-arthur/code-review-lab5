package ru.pliev.birds;

/**
 * Абстрактный базовый класс для всех птиц. Реализует интерфейс {@link Singable}.
 * Каждая конкретная птица определяет свой звук через поле {@code sound}.
 */
public abstract class Bird implements Singable {

    protected String sound;

    @Override
    public abstract void sing();
}