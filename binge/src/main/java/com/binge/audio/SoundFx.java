package com.binge.audio;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.media.AudioClip;

import java.net.URL;
import java.util.EnumMap;
import java.util.Map;

/**
  Plays bundled UI sound effects with low latency. If there is no audio device, it turns itself
  off quietly instead of crashing.
 */
public final class SoundFx {

    private static final long HOVER_GAP_NANOS = 70_000_000L;

    private final BooleanProperty enabled = new SimpleBooleanProperty(true);
    private final Map<Sound, AudioClip> clips = new EnumMap<>(Sound.class);
    private boolean unavailable;
    private long lastHover;

    public BooleanProperty enabledProperty() {
        return enabled;
    }

    public void play(Sound sound) {
        if (!enabled.get() || unavailable) {
            return;
        }
        if (sound == Sound.HOVER) {
            long now = System.nanoTime();
            if (now - lastHover < HOVER_GAP_NANOS) {
                return;
            }
            lastHover = now;
        }
        try {
            AudioClip clip = clips.computeIfAbsent(sound, this::createClip);
            clip.play(sound.volume());
        } catch (RuntimeException e) {
            unavailable = true;
            System.err.println("Sound effects disabled: " + e.getMessage());
        }
    }

    /** Pre-loads all sounds so the first hover plays without lag. */
    public void warmUp() {
        for (Sound sound : Sound.values()) {
            try {
                clips.computeIfAbsent(sound, this::createClip);
            } catch (RuntimeException e) {
                unavailable = true;
                return;
            }
        }
    }

    private AudioClip createClip(Sound sound) {
        URL resource = SoundFx.class.getResource(sound.resourcePath());
        if (resource == null) {
            throw new IllegalStateException("Missing sound effect: " + sound.resourcePath());
        }
        return new AudioClip(resource.toExternalForm());
    }
}
