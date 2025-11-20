package ru.develonica.patterns.command;

import org.springframework.stereotype.Component;

@Component
public class StereoOnWithCdCommand implements Command {

    private final Stereo stereo;

    public StereoOnWithCdCommand(Stereo stereo) {
        this.stereo = stereo;
    }

    @Override
    public void execute() {
        stereo.on();
        stereo.setCd();
        stereo.setVolume(11);
    }

}
