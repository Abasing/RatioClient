/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.gson.JsonElement
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aKy;
import net.badlion.a.ais;
import net.badlion.a.db;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class i {
    private static final Pattern bGl = Pattern.compile("\\w+'s Chum Bucket");
    private static final Pattern bGm = Pattern.compile("\\w+'s Chumcap Bucket");
    private static final Pattern bGn = Pattern.compile("(10|[0-9])\\/10 Chums( FULL!)?");
    private static final int bGo = 7;
    private static Cache<UUID, a> bCE;
    private transient ais skyblockAddons;

    public i() {
        bCE = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
    }

    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.enableChumBucketHider.isTrue();
    }

    private boolean N(UI uI2) {
        UP uP2 = db.minecraft.UP();
        double d2 = Math.sqrt(uP2.f(uI2) * 7.0);
        Vector3d vector3d = new Vector3d(uI2.lO() - uP2.lO(), uI2.lP() - uP2.lP(), uI2.lQ() - uP2.lQ());
        double d3 = uP2.WJ().angle((Vector3dc)vector3d);
        return Math.abs(d3) < Math.PI / d2;
    }

    private boolean O(UI uI2) {
        Vg vg2 = uI2.XB();
        if (vg2 != null && vg2.aaM()) {
            VN vN2 = vg2.aaN();
            if (vN2 == null) {
                return false;
            }
            String string = "";
            if (db.getInstance().fr().is1_21AndUp() && vN2.ej("components")) {
                VN vN3 = vN2.en("components");
                if (vN3.ej("minecraft:custom_name")) {
                    String string2 = vN3.getString("minecraft:custom_name");
                    try {
                        string = new aKy((JsonElement)db.iR.fromJson(string2, JsonElement.class)).mN("extra").iR(0).mN("text").bEv().orElse("");
                    }
                    catch (Exception exception) {
                        return false;
                    }
                }
            } else if (vN2.ej("display")) {
                VN vN4 = vN2.en("display");
                string = vN4.getString("Name");
            }
            return string.contains("Chum Bucket") || string.contains("Chumcap Bucket");
        }
        return false;
    }

    public boolean P(UI uI2) {
        String string;
        if (uI2 == null || !this.isEnabled()) {
            return true;
        }
        a a2 = (a)bCE.getIfPresent((Object)uI2.WI());
        if (a2 != null) {
            if (this.skyblockAddons.enableChumBucketHiderShowBucket.isTrue() && uI2.Wy() == a2.bGr.Wy()) {
                return true;
            }
            return this.skyblockAddons.enableChumBucketHiderShowWhenLooking.isTrue() && this.N(a2.bGr);
        }
        if (uI2.WL() && uI2.WM() && (bGl.matcher(string = WY.getTextWithoutFormattingCodes(uI2.WN())).matches() || bGm.matcher(string).matches())) {
            UI uI3 = null;
            UI uI4 = null;
            List<UI> list = uI2.kA().e(uI2.lO() - 0.1, uI2.lP() - 1.0, uI2.lQ() - 0.1, uI2.lO() + 0.1, uI2.lP() + 1.0, uI2.lQ() + 0.1);
            for (UI uI5 : list) {
                if (!uI5.WL()) continue;
                if (uI5.WM() && bGn.matcher(WY.getTextWithoutFormattingCodes(uI5.WN())).matches()) {
                    uI3 = uI5;
                    continue;
                }
                if (uI5.WM() || !this.O(uI5)) continue;
                uI4 = uI5;
            }
            if (uI3 != null && uI4 != null) {
                a a3 = new a(uI2, uI3, uI4);
                bCE.put((Object)uI2.WI(), (Object)a3);
                bCE.put((Object)uI3.WI(), (Object)a3);
                bCE.put((Object)uI4.WI(), (Object)a3);
            }
            return false;
        }
        return true;
    }

    private class a {
        public UI bGp;
        public UI bGq;
        public UI bGr;

        public a(UI uI2, UI uI3, UI uI4) {
            this.bGp = uI2;
            this.bGq = uI3;
            this.bGr = uI4;
        }
    }
}

