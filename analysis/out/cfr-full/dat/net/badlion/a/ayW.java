/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.settings.OdinCaptureType
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.odin.settings.OdinCaptureType;

public enum ayW {
    PUSH_TO_TALK(LC.cW("Push to Talk")),
    ALWAYS_ON(LC.cW("Always On")),
    VOICE_ACTIVITY(LC.cW("Voice Activity"));

    private final String display;

    private ayW(String string2) {
        this.display = string2;
    }

    public String toString() {
        return LC.translate(this.display, new Object[0]);
    }

    public OdinCaptureType toOdin() {
        switch (this) {
            case PUSH_TO_TALK: {
                return OdinCaptureType.PUSH_TO_TALK;
            }
            case ALWAYS_ON: {
                return OdinCaptureType.ALWAYS_ON;
            }
            case VOICE_ACTIVITY: {
                return OdinCaptureType.VOICE_ACTIVATION;
            }
        }
        return null;
    }
}

