package ru.develonica.patterns.command;


import org.springframework.stereotype.Component;

@Component
public class LightOnCommand implements Command {

    private final Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }

}
