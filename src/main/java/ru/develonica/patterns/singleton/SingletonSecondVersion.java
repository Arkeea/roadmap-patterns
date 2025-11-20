package ru.develonica.patterns.singleton;

/**
 * Инициализация статических полей по спецификации JVM происходит один раз, атомарно,
 * что даёт потокобезопасность без synchronized и volatile.
 */
public class SingletonSecondVersion {

    private SingletonSecondVersion() {

    }

    public static SingletonSecondVersion getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private static class SingletonHolder {

        private static final SingletonSecondVersion INSTANCE = new SingletonSecondVersion();

    }

}
