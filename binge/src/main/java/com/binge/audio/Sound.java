package com.binge.audio;

/** List of UI sound effects and their bundled audio assets. */
public enum Sound {
    /** Soft tick when the pointer enters a thumbnail or control. */
    HOVER(0.35, "hover.mp3"),
    /** Generic click sound for navigation and chips. */
    CLICK(0.7, "click.mp3"),
    /** Rising whoosh when a trailer starts  loading. */
    OPEN(0.8, "launch.mp3"),
    /** Falling blip when the player closes. */
    CLOSE(0.7, "exit.mp3"),
    /** Sound when playback starts. */
    PLAY(0.7, "launch.mp3"),
    /** Sound when playback is paused */
    PAUSE(0.7, "click.mp3"),
    /** Sound when an item is added to My List. */
    ADD(0.7, "launch.mp3"),
    /** Sound when an item is removed from My List. */
    REMOVE(0.7, "exit.mp3"),
    /** Sound when the carousel page change. */
    SWIPE(0.6, "hover.mp3"),
    ERROR(0.8, "exit.mp3"),
    /** Deep "ta-dum" played during the start-up animation. */
    INTRO(0.9, "launch.mp3");

    private final double volume;
    private final String assetName;

    Sound(double volume, String assetName) {
        this.volume = volume;
        this.assetName = assetName;
    }

    double volume() {
        return volume;
    }

    String resourcePath() {
        return "/com/binge/sfx/" + assetName;
    }
}
