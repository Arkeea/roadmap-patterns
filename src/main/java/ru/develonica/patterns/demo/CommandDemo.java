package ru.develonica.patterns.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.develonica.patterns.command.LightOffCommand;
import ru.develonica.patterns.command.LightOnCommand;
import ru.develonica.patterns.command.SimpleRemoteControl;
import ru.develonica.patterns.command.StereoOnWithCdCommand;

@Order(9)
@Component
@RequiredArgsConstructor
public class CommandDemo implements PatternDemo{

    private final SimpleRemoteControl remote;
    private final LightOnCommand lightOnCommand;
    private final LightOffCommand lightOffCommand;
    private final StereoOnWithCdCommand stereoOnWithCdCommand;

    @Override
    public String name() {
        return "Command";
    }

    @Override
    public void runDemo() throws Exception {
        System.out.println("=== Command pattern demo start ===");

        // Включаем свет
        remote.setCommand(lightOnCommand);
        System.out.println("Нажимаем кнопку (Light ON):");
        remote.buttonWasPressed();

        // Выключаем свет
        remote.setCommand(lightOffCommand);
        System.out.println("Нажимаем кнопку (Light OFF):");
        remote.buttonWasPressed();

        // Включаем стерео с CD
        remote.setCommand(stereoOnWithCdCommand);
        System.out.println("Нажимаем кнопку (Stereo ON with CD):");
        remote.buttonWasPressed();

        System.out.println("=== Command pattern demo end ===");
    }

}
