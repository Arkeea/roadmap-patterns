package ru.develonica.patterns.command;

import org.springframework.stereotype.Component;

@Component
public class Stereo {

    public void on() {
        System.out.println("Стереосистема включена");
    }

    public void off() {
        System.out.println("Стереосистема выключена");
    }

    public void setCd() {
        System.out.println("Выбран источник: CD");
    }

    public void setVolume(int volume) {
        System.out.println("Громкость установлена на " + volume);
    }

}
