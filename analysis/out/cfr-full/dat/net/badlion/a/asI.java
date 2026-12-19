/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.badlion.a.AJ;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Ay;
import net.badlion.a.FN;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.asG;
import net.badlion.a.asH;
import net.badlion.a.asK;
import net.badlion.a.db;
import net.badlion.a.fR;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.nc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class asI
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(asI.class);
    public static final Cache<WJ, Object> bXz = Caffeine.newBuilder().expireAfterWrite(3L, TimeUnit.MINUTES).build();
    public static boolean bXA = false;
    private final transient Map<String, asH> bXB = new HashMap<String, asH>();
    private final transient Map<String, asH> bXC = new HashMap<String, asH>();
    private transient boolean bXD = false;
    private final transient asG bXE = new asG(this);
    @aBP
    private final a loadedData = new a();

    public static boolean bbl() {
        nc nc2;
        if (db.getInstance().getWrapper().getActiveModProfile().getSoundsMod().isEnabled() && db.getInstance().fI() != null && (nc2 = db.getInstance().fI().r(nc.rb())) instanceof nc) {
            Yq yq2 = nc2.sm();
            return yq2 instanceof asI || yq2 instanceof asG;
        }
        return false;
    }

    public asI() {
        super(LC.cW("Sounds Mod"), LC.cW("Sounds"), false, new Yv[0]);
        this.iconDimension = new aU(128, 128);
    }

    @Override
    public void reset() {
        this.bXE.reset();
        this.bXB.forEach((string, asH2) -> asH2.volume.setValue(1.0));
        this.loadedData.editedSounds.clear();
        this.loadedData.favorites.clear();
        super.reset();
    }

    @Override
    public boolean isSupportingModSquareSizes() {
        return true;
    }

    public void az(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String string : list) {
            String string2 = asK.getUniversalNameForSound(string);
            asH asH2 = this.bXB.get(string);
            if (asH2 == null) continue;
            string2 = string2.replace("none.", "");
            if (asH2.volume.floatValue() == 1.0f) {
                this.loadedData.editedSounds.remove(string2);
                continue;
            }
            this.loadedData.editedSounds.put(string2, Float.valueOf(asH2.volume.floatValue()));
        }
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.SOUND_EVENT);
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        this.bbm();
        nc nc2 = db.getInstance().fI().r(nc.rb());
        boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().getValue();
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.NONE);
        yQ2.ez(true);
        FN fN2 = new FN(this, nc2, "Favorites", f2, null, FN.a.BUTTON, true, this.getToggledCategories().contains("Favorites"), "mod-options-category-options-row");
        yQ2.K(fN2);
        for (Map.Entry<String, asH> entry : this.bXC.entrySet()) {
            String string = entry.getValue().bbi();
            FN fN3 = new FN(this, nc2, string, f2, null, FN.a.BUTTON, true, this.getToggledCategories().contains(string), "mod-options-category-options-row");
            for (asH asH2 : entry.getValue().subCategories) {
                String string2 = asK.getUniversalNameForSound(asH2.bbj());
                String string3 = asH2.bbi();
                if (this.loadedData.favorites.contains(string2)) {
                    fN2.a(string3, this.a(nc2, asH2, bl2, true, null));
                    continue;
                }
                fN3.a(string3, this.a(nc2, asH2, bl2, false, null));
            }
            yQ2.K(fN3);
        }
        return yO2.r(this);
    }

    public zu<?> a(nc nc2, asH asH2, boolean bl2, boolean bl3, At.a a2) {
        String string = bl2 ? "compact-" : "";
        String string2 = asK.getUniversalNameForSound(asH2.bbj());
        return ((Ay)((Ay)new Ay().bT(string + "sounds-mod-subcategory-container")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + asH2.bbi()).bT(string + "sounds-mod-subcategory-sound-title"), new Ae(this.e(asH2)).bT(string + "sounds-mod-subcategory-icon"), ((zt)new zt().bT("sounds-mod-subcategory-fav-container")).d(new zu[]{new AJ(gP.vy, gP.vx, bl3, () -> {
            if (bl3) {
                this.loadedData.favorites.remove(string2);
            } else {
                this.loadedData.favorites.add(string2);
            }
            nc nc2 = db.getInstance().fI().r(nc.rb());
            nc2.sf();
        }).bT(string + "sounds-mod-subcategory-fav")})})).f(() -> {
            this.bXE.a(asH2.bXw, asH2);
            nc2.d(this.bXE);
            if (a2 != null) {
                a2.onClick();
            }
        });
    }

    @Override
    public void onEvent(Event event) {
        this.bbm();
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fR) {
            asH asH2;
            fR fR2 = (fR)event;
            String string = fR2.lM();
            String[] stringArray = string.split("\\.");
            if (stringArray.length == 2) {
                string = "none." + string;
            }
            if ((asH2 = this.bXB.get(string)) != null && fR2.lR() > 0.0f) {
                fR2.w(asH2.volume.floatValue());
            }
        }
    }

    private void bbm() {
        if (this.bXD || this.loadedData == null) {
            return;
        }
        HashMap<String, asH> hashMap = new HashMap<String, asH>();
        List<String> list = db.minecraft.VV();
        if (list.isEmpty()) {
            return;
        }
        this.bXD = true;
        for (String string2 : list) {
            String string3;
            String[] stringArray = string2.split("\\.");
            if (stringArray.length < 2) continue;
            asH asH2 = null;
            String string4 = "";
            if (stringArray.length == 2) {
                asH2 = hashMap.computeIfAbsent("none.", string -> new asH(null, new ArrayList<asH>(), "none"));
                string4 = "none";
            }
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                string3 = stringArray[i2];
                if (!hashMap.containsKey(string4 = string4 + (i2 > 0 || string4.startsWith("none") ? "." + string3 : string3))) {
                    asH asH3 = new asH(asH2, new ArrayList<asH>(), string3);
                    hashMap.put(string4, asH3);
                    if (asH2 != null) {
                        asH2.subCategories.add(asH3);
                    }
                    asH2 = asH3;
                    continue;
                }
                asH2 = (asH)hashMap.get(string4);
            }
            asH asH4 = asH2.bbh();
            if (asH4 == null) {
                return;
            }
            string3 = asK.getUniversalNameForSound(string2);
            if (this.loadedData.editedSounds.containsKey(string3)) {
                asH2.volume.setValue((Number)this.loadedData.editedSounds.get(string3));
            }
            this.bXC.putIfAbsent(asH4.bXw, asH4);
            this.bXB.put(string4, asH2);
        }
    }

    private gN e(asH asH2) {
        asH asH3 = asH2.bbh();
        switch (asH3.bbi().trim()) {
            case "Entity": {
                return gP.zj;
            }
            case "Item": {
                return gP.zo;
            }
            case "Ambient": {
                return gP.zk;
            }
            case "UI": {
                return gP.zl;
            }
            case "Music": {
                return gP.zr;
            }
            case "Weather": {
                return gP.zq;
            }
            case "Enchant": {
                return gP.zm;
            }
            case "None": 
            case "Event": {
                return gP.zp;
            }
        }
        return gP.zn;
    }

    public static Collection<asH> bbn() {
        asI asI2 = db.getInstance().getActiveModProfile().getSoundsMod();
        if (!asI2.bXD) {
            asI2.bbm();
        }
        return asI2.bXB.values();
    }

    @aBN
    public static class a {
        public final Map<String, Float> editedSounds = new HashMap<String, Float>();
        public final List<String> favorites = new ArrayList<String>();
    }
}

