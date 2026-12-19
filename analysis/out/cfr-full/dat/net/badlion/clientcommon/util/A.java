/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.WY;
import net.badlion.clientcommon.util.B;
import net.badlion.clientcommon.util.t;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class A {
    private static final String bCN = "blc/biomecolors.json";
    private static final Logger LOGGER = LogManager.getLogger(A.class);
    private static Map<String, WY> cDA;

    public static WY mm(String string) {
        if (cDA == null) {
            A.bAA();
        }
        if (cDA == null) {
            return WY.WHITE;
        }
        string = string.toLowerCase(Locale.ROOT).replace(" ", "_");
        return cDA.get(string);
    }

    private static void bAA() {
        t.c("https://assets.badlion.net/mods/biomecolors.json", new B());
    }

    static /* synthetic */ Map B(Map map) {
        cDA = map;
        return cDA;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }
}

