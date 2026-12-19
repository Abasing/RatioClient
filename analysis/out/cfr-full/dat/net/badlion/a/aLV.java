/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.asA;

public enum alv {
    FANCY,
    HIGHRES,
    SECRETS,
    ROOM_NAME,
    SECRETS_AND_NAME,
    HYPIXEL_NEW,
    HYPIXEL_OLD,
    NONE;

    private static final alv[] knownRoomValues;
    private static final alv[] unknownRoomValues;

    public static alv[] knownRoomValues() {
        return knownRoomValues;
    }

    public static alv[] unknownRoomValues() {
        return unknownRoomValues;
    }

    public String toString() {
        return asA.kg(this.name());
    }

    static {
        knownRoomValues = new alv[]{FANCY, SECRETS, ROOM_NAME, SECRETS_AND_NAME, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES};
        unknownRoomValues = new alv[]{FANCY, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES, NONE};
    }
}

