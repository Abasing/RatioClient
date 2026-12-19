/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.regex.Pattern;
import net.badlion.a.UZ;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.apt;
import net.badlion.a.apu;
import net.badlion.a.aqf;
import net.badlion.a.db;
import net.badlion.a.oE;

public class apr {
    private static final Pattern bFB = Pattern.compile("/warp (?<warpName>[a-z_]*)");
    private static final String bFC = "Click to warp!";
    private static final String bFD = "Warp not unlocked!";
    private static final String bFE = "You're in combat!";
    private static final String bFF = "You are here!";
    public static boolean bFG = false;
    private oE bFH;

    public boolean aSW() {
        UZ uZ2;
        if (aqf.aWb()) {
            return false;
        }
        if (this.bFH != null && !this.bFH.isClosed() && this.bFH.If) {
            return true;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (db.minecraft.US() != null && db.minecraft.US().afN() && ais2.isEnabled() && ais2.fancyWarpMenu.isTrue() && (uZ2 = db.minecraft.US().afP()).ZQ() != null && WY.getTextWithoutFormattingCodes(uZ2.ZQ()).equals("Fast Travel")) {
            EnumMap<apt, apu> enumMap = new EnumMap<apt, apu>(apt.class);
            for (apt apt2 : apt.values()) {
                enumMap.put(apt2, apu.UNLOCKED);
            }
            bFG = true;
            if (enumMap.size() == 0) {
                return true;
            }
            for (apt apt2 : apt.values()) {
                if (enumMap.containsKey((Object)apt2)) continue;
                enumMap.put(apt2, apu.UNLOCKED);
            }
            if (this.bFH != null && db.getInstance().fI().r(oE.class) != null) {
                this.bFH = new oE(enumMap);
                db.getInstance().fI().e(this.bFH);
                return true;
            }
            this.bFH = (oE)db.getInstance().fI().f(new oE(enumMap));
            return true;
        }
        return false;
    }

    public boolean aSX() {
        return this.bFH != null && !this.bFH.isClosed();
    }

    public void aIn() {
        if (this.bFH != null && !this.bFH.isClosed() && !this.bFH.tw()) {
            this.bFH.If = false;
            db.getInstance().fI().o(oE.class);
            this.bFH = null;
        }
    }
}

