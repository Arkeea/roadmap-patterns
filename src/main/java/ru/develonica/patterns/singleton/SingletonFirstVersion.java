package ru.develonica.patterns.singleton;

public class SingletonFirstVersion {

    private static volatile SingletonFirstVersion instance;

    private SingletonFirstVersion() {

    }

    public static SingletonFirstVersion getInstance() {
        if (instance == null) {
            synchronized (SingletonFirstVersion.class) {
                if (instance == null) {
                    instance = new SingletonFirstVersion();
                }
            }
        }

        return instance;
    }

}
