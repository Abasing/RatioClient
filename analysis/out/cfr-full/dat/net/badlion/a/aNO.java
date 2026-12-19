/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.anH;
import net.badlion.a.anK;
import net.badlion.a.anN;
import net.badlion.a.aoH;
import net.badlion.a.asF;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class anO {
    private static final Logger LOGGER = LogManager.getLogger(anO.class);
    private String displayName = "";
    private anN bCo;
    private float bCp = 0.0f;
    private Pair<Float, anK.a> bCq;
    private String bCr = "";
    private float bCs = 0.0f;
    private boolean bCt;
    private final asF bCu;
    private asF bCv;
    private UUID uuid;
    private String uniqueId;
    private String skin;
    private Vg stack;

    public anO(asF asF2, @NotNull anN anN2, boolean bl2, float f2, String string, String string2, UUID uUID, String string3, Vg vg2) {
        this.bCu = asF2;
        this.bCv = asF2;
        this.displayName = anN2.getName();
        this.bCt = bl2;
        this.bCp = f2;
        this.bCo = anN2;
        this.uuid = uUID;
        this.uniqueId = string3;
        this.skin = string2;
        this.stack = vg2;
    }

    private void ik(String string) {
        if (string == null) {
            return;
        }
        String[] stringArray = string.split("_");
        if (stringArray.length >= 3) {
            this.bCr = stringArray[2];
            String string2 = stringArray[stringArray.length - 1];
            if (string.contains("TIER_BOOST") && asF.values().length > this.bCu.ordinal() + 1) {
                this.bCv = asF.values()[this.bCu.ordinal() + 1];
            }
            if (string.contains("VAMPIRE") && this.displayName.equalsIgnoreCase("bat") || string.contains("JERRY") && this.displayName.equalsIgnoreCase("jerry")) {
                this.bCv = asF.MYTHIC;
            } else {
                switch (string2) {
                    case "COMMON": {
                        this.bCs = 0.2f;
                        break;
                    }
                    case "UNCOMMON": {
                        this.bCs = 0.3f;
                        break;
                    }
                    case "RARE": {
                        this.bCs = 0.4f;
                        break;
                    }
                    case "EPIC": {
                        this.bCs = 0.5f;
                    }
                }
            }
        }
    }

    public static anO a(anK.b b2, Vg vg2) {
        asF asF2 = asF.COMMON;
        try {
            asF2 = asF.valueOf(b2.tier.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        anN anN2 = anN.ofId(b2.type.toUpperCase(Locale.ROOT)).orElseThrow(() -> new anH("Unknown pet type! " + b2.type));
        return new anO(asF2, anN2, b2.active, b2.exp, b2.heldItem, b2.skin, b2.uuid, b2.uniqueId, vg2);
    }

    public anK.a aQx() {
        if (this.bCq != null && this.bCp == this.bCq.getA().floatValue()) {
            return this.bCq.getB();
        }
        anK.a a2 = anK.a(this.bCp, this.aQH(), this.aQv());
        this.bCq = Pair.of(Float.valueOf(this.bCp), a2);
        return a2;
    }

    public int aQv() {
        return this.bCo.aQv();
    }

    public void b(asF asF2) {
        this.bCv = asF2;
    }

    public asF aQy() {
        return this.bCv;
    }

    public int aQz() {
        return this.aQx().getLevel();
    }

    public void di(float f2) {
        this.bCp = f2;
    }

    public float aQA() {
        return this.bCp;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String string) {
        this.displayName = string;
    }

    public String fH(boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        if (bl2) {
            stringBuilder.append((Object)WY.GRAY).append("[Lvl ").append(this.aQz()).append("] ");
        }
        stringBuilder.append((Object)this.aQy().getColorCode()).append(this.getDisplayName());
        if (this.aQF()) {
            stringBuilder.append(" \u2726");
        }
        return stringBuilder.toString();
    }

    public anN aQB() {
        return this.bCo;
    }

    public String aQC() {
        return this.bCr;
    }

    public float aQD() {
        return this.bCs;
    }

    public boolean isActive() {
        return this.bCt;
    }

    public String aQE() {
        return this.uniqueId;
    }

    public boolean aQF() {
        return this.skin != null;
    }

    public void b(anK.b b2, Vg vg2) {
        asF asF2 = asF.COMMON;
        try {
            asF2 = asF.valueOf(b2.tier.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        this.bCv = asF2;
        anN anN2 = anN.ofId(b2.type.toUpperCase(Locale.ROOT)).orElse(null);
        if (anN2 != null) {
            this.bCo = anN2;
        } else {
            LOGGER.debug("Pet type not found, petType: {}", (Object)b2.type);
        }
        this.skin = b2.skin;
        this.stack = vg2;
        this.ik(b2.heldItem);
    }

    public Optional<Vg> aQG() {
        Optional<Vg> optional = Optional.ofNullable(this.stack);
        if (!optional.isPresent() && this.aQF()) {
            optional = Optional.ofNullable(ais.bhx.aFK().get("PET_SKIN_" + this.skin)).map(aoH::BB);
        }
        if (!optional.isPresent()) {
            optional = Optional.ofNullable(ais.bhx.aFK().get(this.aQB().getId() + ";" + this.aQy().ordinal())).map(aoH::BB);
        }
        if (!optional.isPresent()) {
            optional = Optional.ofNullable(ais.bhx.aFK().get(this.aQB().getId() + ";" + (this.aQy().ordinal() - 1))).map(aoH::BB);
        }
        return optional;
    }

    public asF aQH() {
        if (this.aQB().gS("BINGO")) {
            return asF.COMMON;
        }
        return this.bCv;
    }
}

