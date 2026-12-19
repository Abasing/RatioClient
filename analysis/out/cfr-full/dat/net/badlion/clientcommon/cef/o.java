/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

public enum o {
    INITIALIZATION("initialization"),
    OPEN_MENU("openMenu"),
    INVOKE_TUTORIAL("invokeTutorial");

    private final String eventName;

    private o(String string2) {
        this.eventName = string2;
    }

    public String getEventName() {
        return this.eventName;
    }
}

