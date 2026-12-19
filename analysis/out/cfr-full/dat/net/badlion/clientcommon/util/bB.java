/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum bb {
    WATER,
    NIGHT_VISION,
    INVISIBILITY,
    LEAPING,
    FIRE_RESISTANCE,
    SWIFTNESS,
    SLOWNESS,
    WATER_BREATHING,
    HEALING,
    HARMING,
    POISON,
    REGENERATION,
    STRENGTH,
    WEAKNESS;

    private static final int POTION_BIT = 15;

    public static bb fromDamage(int n2) {
        bb bb2;
        switch (n2 & 0xF) {
            case 1: {
                bb2 = REGENERATION;
                break;
            }
            case 2: {
                bb2 = SWIFTNESS;
                break;
            }
            case 3: {
                bb2 = FIRE_RESISTANCE;
                break;
            }
            case 4: {
                bb2 = POISON;
                break;
            }
            case 5: {
                bb2 = HEALING;
                break;
            }
            case 6: {
                bb2 = NIGHT_VISION;
                break;
            }
            case 8: {
                bb2 = WEAKNESS;
                break;
            }
            case 9: {
                bb2 = STRENGTH;
                break;
            }
            case 10: {
                bb2 = SLOWNESS;
                break;
            }
            case 11: {
                bb2 = LEAPING;
                break;
            }
            case 12: {
                bb2 = HARMING;
                break;
            }
            case 13: {
                bb2 = WATER_BREATHING;
                break;
            }
            case 14: {
                bb2 = INVISIBILITY;
                break;
            }
            default: {
                bb2 = WATER;
            }
        }
        return bb2;
    }
}

