// FIXME:
// 1. Локальные переменные _seconds, _hours, _minutes в toString() используют префикс '_' (не в Google Java Style).
// 2. Название метода getСurrentHours() содержит кириллическую букву 'С' (U+0421) вместо латинской 'C' (U+0043).
// 3. В while-циклах нет пробелов вокруг оператора '*': 24*3600 вместо 24 * 3600.

/*
package ru.pliev;

public class Time {
    private int seconds;

    public Time(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("Ошибка! Время не может быть отрицательным!");
        }
        while (seconds >= 24 * 3600) {
            seconds -= 24 * 3600;
        }
        this.seconds = seconds;
    }
    public Time(int hours,int minutes, int seconds) {
        if ((seconds < 0) || (minutes < 0) || (hours < 0)) {
            throw new IllegalArgumentException("Ошибка! Время не может быть отрицательным!");
        }
        seconds += minutes * 60 + hours * 3600;
        while (seconds >= 24 * 3600) {
            seconds -= 24 * 3600;
        }
        this.seconds = seconds;
    }

    public int getSeconds() {
        return seconds;
    }
    public void setSeconds(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("Ошибка! Время не может быть отрицательным!");
        }
        while (seconds >= 24 * 3600) {
            seconds -= 24 * 3600;
        }
        this.seconds = seconds;
    }
    public int getСurrentHours() {
        return seconds/3600;
    }
    public int getCurrentMinutes() {
        return (seconds - getСurrentHours() * 3600) / 60;
    }
    public int getCurrentSeconds() {
        return seconds - getСurrentHours() * 3600 - getCurrentMinutes() * 60;
    }
    @Override
    public String toString() {
        int _seconds = getCurrentSeconds();
        int _hours = getСurrentHours();
        int _minutes =  getCurrentMinutes();
        return _hours + ":" + _minutes + ":" + _seconds;
    }
}
*/

// FIXTO:
package ru.pliev;

/**
 * Представляет время в пределах одних суток (от 00:00:00 до 23:59:59).
 * Значение хранится в секундах; при превышении 24 часов автоматически
 * зацикливается (mod 86400).
 */
public class Time {

  private int seconds;

  /**
   * Создаёт объект времени из общего количества секунд.
   *
   * @param seconds количество секунд (неотрицательное)
   * @throws IllegalArgumentException если seconds отрицательное
   */
  public Time(int seconds) {
    if (seconds < 0) {
      throw new IllegalArgumentException("Ошибка! Время не может быть отрицательным!");
    }
    while (seconds >= 24 * 3600) {
      seconds -= 24 * 3600;
    }
    this.seconds = seconds;
  }

  /**
   * Создаёт объект времени из часов, минут и секунд.
   *
   * @param hours   часы (неотрицательное)
   * @param minutes минуты (неотрицательное)
   * @param seconds секунды (неотрицательное)
   * @throws IllegalArgumentException если любой аргумент отрицательный
   */
  public Time(int hours, int minutes, int seconds) {
    if ((seconds < 0) || (minutes < 0) || (hours < 0)) {
      throw new IllegalArgumentException("Ошибка! Время не может быть отрицательным!");
    }
    seconds += minutes * 60 + hours * 3600;
    while (seconds >= 24 * 3600) {
      seconds -= 24 * 3600;
    }
    this.seconds = seconds;
  }

  public int getSeconds() {
    return seconds;
  }

  public void setSeconds(int seconds) {
    if (seconds < 0) {
      throw new IllegalArgumentException("Ошибка! Время не может быть отрицательным!");
    }
    while (seconds >= 24 * 3600) {
      seconds -= 24 * 3600;
    }
    this.seconds = seconds;
  }

  public int getCurrentHours() {
    return seconds / 3600;
  }

  public int getCurrentMinutes() {
    return (seconds - getCurrentHours() * 3600) / 60;
  }

  public int getCurrentSeconds() {
    return seconds - getCurrentHours() * 3600 - getCurrentMinutes() * 60;
  }

  @Override
  public String toString() {
    int currentSeconds = getCurrentSeconds();
    int currentHours = getCurrentHours();
    int currentMinutes = getCurrentMinutes();
    return currentHours + ":" + currentMinutes + ":" + currentSeconds;
  }
}