/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import net.badlion.a.UI;
import net.badlion.a.XG;
import net.badlion.a.aBP;
import net.badlion.a.aar;
import net.badlion.a.ahU;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.aF;

@aBP
public class Perspective
extends aar {
    @aBP
    public static float getPitch() {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            return unlockedPitch;
        }
        UI uI2 = db.minecraft.Vj();
        return uI2 == null ? 0.0f : uI2.WH();
    }

    @aBP
    public static float getYaw() {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            return unlockedYaw;
        }
        UI uI2 = db.minecraft.Vj();
        return uI2 == null ? 0.0f : uI2.WG();
    }

    @aBP
    public static void rotatePitch(float f2, float f3, float f4, float f5) {
        ahU.aBJ();
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            db.iW.A(unlockedPitch, f3, f4, f5);
            aF.glRotatef(unlockedPitch, f3, f4, f5, false);
        } else {
            db.iW.A(f2, f3, f4, f5);
            aF.glRotatef(f2, f3, f4, f5, false);
        }
    }

    @aBP
    public static void rotateYaw(float f2, float f3, float f4, float f5) {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            db.iW.A(unlockedYaw + 180.0f, f3, f4, f5);
            aF.glRotatef(unlockedYaw + 180.0f, f3, f4, f5, false);
        } else {
            db.iW.A(f2, f3, f4, f5);
            aF.glRotatef(f2, f3, f4, f5, false);
        }
    }

    @aBP
    public static void setAngles(float f2, float f3) {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            prevUnlockedYaw = unlockedYaw;
            prevUnlockedPitch = unlockedPitch;
            unlockedYaw = (float)((double)unlockedYaw + (double)f2 * 0.15);
            unlockedPitch = (float)((double)unlockedPitch - (double)f3 * 0.15);
            unlockedPitch = XG.v(unlockedPitch, -90.0f, 90.0f);
            if (unlockedYaw != prevUnlockedYaw || unlockedPitch != prevUnlockedPitch) {
                db.minecraft.Vk();
            }
        } else if (db.minecraft.UP() != null) {
            db.minecraft.UP().setAngles(f2, f3);
        }
    }
}

