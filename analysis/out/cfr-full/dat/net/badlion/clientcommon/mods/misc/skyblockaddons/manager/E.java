/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.aIR;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.amQ;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class e
extends aiP {
    public Map<a, Integer> bjL = new HashMap<a, Integer>();
    public static final Map<a, Integer> bjM = new HashMap<a, Integer>();
    private static final Logger LOGGER;
    private static aIR.l bjN;
    private final transient List<Pair<a, Integer>> bjO = new ArrayList<Pair<a, Integer>>();
    private transient boolean bjP = false;
    public transient boolean bjQ = false;

    public boolean aEm() {
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            Vg vg2 = uP2.YD();
            if (vg2.isEmpty() || !vg2.kC().aac()) {
                return false;
            }
            String string = asA.ad(vg2);
            if (string == null) {
                return false;
            }
            switch (string) {
                case "GRAPPLING_HOOK": 
                case "SOUL_WHIP": {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @aiK(aDT=5)
    private void aEn() {
        Object object;
        Iterator<Pair<a, Integer>> iterator;
        UP uP2;
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!this.bjP && bjN != null) {
            this.aEq();
            this.bjP = true;
        }
        if ((uP2 = db.minecraft.UP()) == null) {
            return;
        }
        if (!this.bjQ && (iterator = uP2.Zb()) instanceof UZ && ((UZ)((Object)iterator)).ZQ() != null && WY.getTextWithoutFormattingCodes(((UZ)((Object)iterator)).ZQ()).equals("Fishing Bag")) {
            this.bjO.clear();
            for (int i2 = 0; i2 < ((UZ)((Object)iterator)).ZR(); ++i2) {
                a a2;
                object = iterator.getContents().get(i2);
                if (object.isEmpty() || !object.aaG() || object.getDisplayName().equals(" ") || (a2 = a.getByDisplayName(object.getDisplayName())) == null) continue;
                this.bjO.add(Pair.of(a2, object.getStackSize()));
                this.bjQ = true;
            }
        }
        if (ais2.enableBaitList.isFalse() || !this.aEm()) {
            return;
        }
        this.bjL.clear();
        for (Vg vg2 : uP2.YF().getContents()) {
            if (vg2.isEmpty() || !vg2.aaG() || (object = a.getByDisplayName(vg2.getDisplayName())) == null) continue;
            int n2 = 0;
            if (this.bjL.containsKey(object)) {
                n2 = this.bjL.get(object);
            }
            this.bjL.put((a)((Object)object), n2 + vg2.getStackSize());
        }
        for (Pair<a, Integer> pair : this.bjO) {
            int n3 = 0;
            Integer n4 = this.bjL.get((Object)pair.getA());
            if (n4 != null) {
                n3 += n4.intValue();
            }
            this.bjL.put(pair.getA(), n3 + pair.getB());
            this.bjQ = false;
        }
    }

    public void aEo() {
        this.bjP = false;
        this.aEp();
    }

    private void aEp() {
        ais.bhb.a(map -> {
            if (map == null || !map.containsKey((Object)amQ.FISHING_BAG)) {
                return;
            }
            aIR.t t2 = (aIR.t)map.get((Object)amQ.FISHING_BAG);
            if (t2 == null || t2.inventories.isEmpty()) {
                LOGGER.warn("Found no fishing bag inventory from player!");
                return;
            }
            bjN = t2.inventories.get(0);
        }, amQ.FISHING_BAG);
    }

    private void aEq() {
        aIR.l l2;
        if (!this.bjP && (l2 = bjN) != null) {
            this.bjP = true;
            if (l2.bzC() != null && l2.bzC().ej("i")) {
                VO vO2 = l2.bzC().n("i", 10);
                int n2 = vO2.adA();
                for (int i2 = 0; i2 < n2; ++i2) {
                    a a2;
                    VN vN2 = vO2.cY(i2);
                    if (!vN2.ej("tag") || !vN2.en("tag").ej("display")) continue;
                    String string = vN2.en("tag").en("display").getString("Name");
                    if (!vN2.en("tag").ej("display") || !vN2.en("tag").en("display").ej("Name") || (a2 = a.getByDisplayName(string)) == null) continue;
                    this.bjO.add(Pair.of(a2, vN2.ek("Count")));
                }
            }
        }
    }

    public Map<a, Integer> aEr() {
        return this.bjL;
    }

    public void aEs() {
        if (!this.bjO.isEmpty()) {
            if (this.bjO.get(0).getB() == 1) {
                this.bjO.remove(0);
            } else {
                this.bjO.get(0).setB(this.bjO.get(0).getB() - 1);
            }
        }
    }

    static {
        bjM.put(a.CARROT, 1);
        bjM.put(a.MINNOW, 2);
        bjM.put(a.WHALE, 3);
        LOGGER = LogManager.getLogger(e.class);
    }

    public static enum a {
        MINNOW("\u00a7fMinnow Bait"),
        FISH("\u00a7fFish Bait"),
        LIGHT("\u00a7fLight Bait"),
        DARK("\u00a7fDark Bait"),
        SPIKED("\u00a7fSpiked Bait"),
        SPOOKY("\u00a7fSpooky Bait"),
        CARROT("\u00a7fCarrot Bait"),
        BLESSED("\u00a7aBlessed Bait"),
        WHALE("\u00a79Whale Bait"),
        ICE("\u00a7aIce Bait"),
        SHARK("\u00a7aShark Bait"),
        HOT("\u00a7aHot Bait"),
        CORRUPTED("\u00a7fCorrupted Bait"),
        GLOWY_CHUM("\u00a7aGlowy Chum Bait"),
        OBFUSCATED_ONE("\u00a7fObfuscated 1 Bait"),
        OBFUSCATED_TWO("\u00a7fObfuscated 2 Bait"),
        FROZEN("\u00a79Frozen Bait"),
        WORM("\u00a7aWorm Bait");

        private final String displayName;
        private final WJ resourceLocation;

        private a(String string2) {
            this.displayName = string2;
            this.resourceLocation = db.jd.n("skyblockaddons", "baits/" + this.name().toLowerCase(Locale.US) + ".png");
        }

        public static a getByDisplayName(String string) {
            string = string.replace("\u00a7r", "");
            for (a a2 : a.values()) {
                if (!string.startsWith(a2.displayName)) continue;
                return a2;
            }
            return null;
        }

        public WJ getResourceLocation() {
            return this.resourceLocation;
        }
    }
}

