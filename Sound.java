package animate;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {

    Clip clip;
    URL soundURL[] = new URL[30];

    // Constructor initializes sound URLs for different events
    public Sound() {
        soundURL[1] = getClass().getResource("/sound/key.wav");
        soundURL[2] = getClass().getResource("/sound/unlock.wav");
        soundURL[3] = getClass().getResource("/sound/powerup.wav");
        soundURL[4] = getClass().getResource("/sound/fanfare.wav");
    }

    // Set the file for a specific sound event
    public void setFile(int i) {
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
        } catch (Exception e) {
            // Handle exceptions
        }
    }

    // Play the sound once
    public void play() {
        clip.start();
    }

    // Loop the sound continuously
    public void loop() {
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    // Stop playing the sound
    public void stop() {
        clip.stop();
    }
}
