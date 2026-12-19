/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import java.util.Locale;
import net.badlion.a.aBN;
import net.badlion.a.dB;
import net.badlion.clientcommon.cef.o;
import org.jetbrains.annotations.Nullable;

@aBN
public class dA
implements dB {
    String path;
    @Nullable
    List<String> excludeSettings;
    @Nullable
    List<String> conflicts;

    public dA(b b2, @Nullable List<String> list, @Nullable List<String> list2) {
        this.path = b2.getName();
        this.excludeSettings = list;
        this.conflicts = list2;
    }

    @Override
    public o gN() {
        return o.OPEN_MENU;
    }

    public static enum b {
        EMOTES,
        MENUS,
        CONTROLS,
        COSMETICS,
        SOCIAL,
        MODS,
        PROFILES,
        PREMIUM,
        EDIT_GUI("editGui");

        String name;

        private b() {
        }

        private b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return this.name != null ? this.name : this.name().toLowerCase(Locale.US);
        }
    }

    public static class a {
        String path;
        List<String> oC;

        public a(String string, List<String> list) {
            this.path = string;
            this.oC = list;
        }
    }
}

