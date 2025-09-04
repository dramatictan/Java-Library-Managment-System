/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CA2;

/**
 *
 * @author Tan Guan Ying
 * P2331308
 * DIT/FT/2A/04
 */

// Import sound modules
import java.awt.Toolkit;
import javax.sound.sampled.*;
import java.io.InputStream;
import java.io.File;
import java.io.IOException;

public class SoundUtils {
    public static void playSound(String resourcePath) {
        try {
            InputStream audioSrc = SoundUtils.class.getResourceAsStream(resourcePath);
            if (audioSrc == null) {
                System.err.println("Audio file not found: " + resourcePath);
                return;
            }
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(audioSrc);
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}