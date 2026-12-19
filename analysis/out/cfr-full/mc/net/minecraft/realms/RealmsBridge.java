/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.realms;

import java.lang.reflect.Constructor;
import net.minecraft.realms.RealmsScreen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RealmsBridge
extends RealmsScreen {
    private static final Logger LOGGER = LogManager.getLogger();
    private axu previousScreen;

    public void switchToRealms(axu axu2) {
        this.previousScreen = axu2;
        try {
            Class<?> clazz = Class.forName("com.mojang.realmsclient.RealmsMainScreen");
            Constructor<?> cfr_renamed_0 = clazz.getDeclaredConstructor(RealmsScreen.class);
            cfr_renamed_0.setAccessible(true);
            Object cfr_renamed_2 = cfr_renamed_0.newInstance(this);
            ave.A().a(((RealmsScreen)cfr_renamed_2).getProxy());
        }
        catch (Exception exception) {
            LOGGER.error("Realms module missing", (Throwable)exception);
        }
    }

    public awr getNotificationScreen(axu axu2) {
        try {
            this.previousScreen = axu2;
            Class<?> clazz = Class.forName("com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen");
            Constructor<?> cfr_renamed_0 = clazz.getDeclaredConstructor(RealmsScreen.class);
            cfr_renamed_0.setAccessible(true);
            Object cfr_renamed_2 = cfr_renamed_0.newInstance(this);
            return ((RealmsScreen)cfr_renamed_2).getProxy();
        }
        catch (Exception exception) {
            LOGGER.error("Realms module missing", (Throwable)exception);
            return null;
        }
    }

    @Override
    public void init() {
        ave.A().a(this.previousScreen);
    }
}

