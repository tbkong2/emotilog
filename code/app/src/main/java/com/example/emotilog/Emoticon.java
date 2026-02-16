package com.example.emotilog;

import java.time.LocalDateTime;
import java.util.Date;

public class Emoticon { /** Just a class for all the moods */
    public Date datetime; /** For the time stamp the moment its created*/
    public Emoji emoji;  /** For which emotion it is choosing*/
    public enum Emoji{
        HAPPY,
        SAD,
        ANGRY,
        SORROWFUL,
        SARCASTIC,
        GRATEFUL,
        ANXIOUS,
        CRAZY,
        CONFUSED
    }
    public Emoticon(Emoji emoji) {
        this.datetime = new Date();
        this.emoji = emoji;
    }

    public Emoji getEmoji() {  /** Useful for trying to get it to display in other tabs*/
        return emoji;
    }

    public Date getDatetime() { /** Useful for displaying and tracking by date on other tabs*/
        return datetime;
    }
}
