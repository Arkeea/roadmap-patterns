package ru.develonica.patterns.command;

import org.springframework.stereotype.Component;

@Component
public class SimpleRemoteControl {

    private Command slot;

    public void setCommand(Command command) {
        this.slot = command;
    }

    public void buttonWasPressed() {
        if (slot != null) {
            slot.execute();
        } else {
            System.out.println("Команда не назначена на кнопку");
        }
    }

}
