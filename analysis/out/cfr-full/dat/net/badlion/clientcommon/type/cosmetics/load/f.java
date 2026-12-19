/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.load;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.aCU;
import net.badlion.a.aCW;
import net.badlion.a.aCX;
import net.badlion.a.aFB;
import net.badlion.a.aFC;
import net.badlion.a.aNH;
import net.badlion.a.aNM;
import net.badlion.a.aNT;
import net.badlion.a.aNZ;
import net.badlion.a.db;
import net.badlion.clientcommon.type.cosmetics.load.c;
import net.badlion.clientcommon.type.cosmetics.load.e;
import net.badlion.clientcommon.util.j;

public final class f
extends c {
    private final aCX kd;

    public f(aCX aCX2) {
        this.kd = aCX2;
    }

    @Override
    public boolean a(aCU aCU2, aNM aNM2, int n2) {
        j.a a2;
        aFB aFB2;
        float f2;
        int n3;
        if (aNM2 == null) {
            return false;
        }
        aCW aCW2 = aCU2.brK();
        int n4 = aCW2.bru();
        aNH aNH2 = aCW2.brv();
        this.a(aNM2, aCU2);
        if (aNM2.buI() != aNH.WINGS || aNM2.bru() != 1) {
            if (aNM2.bHH() != null) {
                boolean bl2 = true;
                n3 = aNM2.bHH().btO();
                for (int i2 = 0; i2 < n3; ++i2) {
                    String string = this.b(aNM2, i2).getAsString();
                    if (db.jl.md(string)) continue;
                    bl2 = false;
                    break;
                }
                if (!bl2) {
                    return false;
                }
            } else {
                String string = this.b(aNM2).getAsString();
                if (!db.jl.md(string)) {
                    return false;
                }
                if (aCU2.brv() == aNH.WINGS) {
                    aNZ aNZ2 = null;
                    Map<String, aNZ> map = this.kd.bsB().btS().get((Object)aCU2.brv());
                    if (map != null) {
                        aNZ2 = map.get(aNM2.bHI());
                    }
                    if (aNZ2 != null && aNZ2.buq() != null && aNZ2.buq().size() > 0 && !db.jl.md(string + "-overlay")) {
                        return false;
                    }
                }
            }
        }
        if (aCU2.brq() && aCU2.brw() != null && aCU2.brw().has("color") && (aCU2.brv() != aNH.HAT || n4 != 159)) {
            this.kd.V(aCU2);
        } else {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        String string = "";
        if (aNM2.bHH() != null) {
            if (n2 == -1) {
                n2 = this.kd.a(aNM2, aNH2, n4);
            }
            if (n2 != -1) {
                string = this.b(aNM2, n2).getAsString();
            }
        } else {
            if (aNH2.equals((Object)aNH.WINGS) && n4 == 1) {
                db.minecraft.UM().q(aCX.csC);
                return true;
            }
            string = this.b(aNM2).getAsString();
        }
        n3 = db.jl.mc(string);
        aFC aFC2 = this.kd.bsr();
        if (aCU2.brr() && (f2 = aCU2.Cv()) != 1.0f && (aFB2 = aFC2.b(n3, (a2 = db.jl.mh(string)).getWidth(), a2.getHeight(), f2)).isComplete()) {
            n3 = aFB2.Da();
        }
        if (n3 == -1) {
            return false;
        }
        db.iW.cw(n3);
        return true;
    }

    @Override
    public void a(aNM aNM2, aCU aCU2) {
        Set<String> set;
        if (!this.cuT.add(aCU2.brK())) {
            return;
        }
        aNH aNH2 = aCU2.brv();
        String string = aNH2.getDirName();
        int n2 = aNM2.bru();
        boolean bl2 = aNM2.bHE() == aNT.LINEAR;
        aNZ aNZ2 = null;
        Map<String, aNZ> map = this.kd.bsB().btS().get((Object)aNH2);
        if (map != null) {
            aNZ2 = map.get(aNM2.bHI());
        }
        if ((set = this.kd.brZ().get(aCU2.brK())) == null) {
            set = new HashSet<String>();
        }
        if (string != null && !string.isEmpty() && aNH2 != aNH.INSIDER_NAMETAG_ICON) {
            if (aNM2.bHH() != null) {
                for (int i2 = 0; i2 < aNM2.bHH().btO(); ++i2) {
                    String string2;
                    e e2 = this.b(aNM2, i2);
                    String string3 = e2.getAsString();
                    if (!db.jl.isRegistered(string3)) {
                        String string4 = "blc/textures/cosmetics/" + string + "/" + n2 + "/" + string + "_" + n2 + "-" + i2;
                        String aNZ3 = (String)string4 + ".png";
                        set.add(db.jl.a(string3, aNZ3, bl2, bl2, false));
                        if (aNM2.bHO()) {
                            string2 = (String)string4 + "-1";
                            String string5 = string2 + ".png";
                            set.add(db.jl.a(string3 + "-1", string5, bl2, bl2, false));
                        }
                    }
                    if (aNZ2 == null || !aNZ2.bIC()) continue;
                    for (aNZ aNZ3 : aNZ2.buq()) {
                        e2 = this.a(aNM2, i2, aNZ3.bHI());
                        string3 = e2.getAsString();
                        if (db.jl.isRegistered(string3)) continue;
                        string2 = "blc/textures/cosmetics/" + string + "/" + n2 + "/" + string + "_" + n2 + "_" + aNZ3.bHI() + "-" + i2;
                        String string6 = string2 + ".png";
                        set.add(db.jl.a(string3, string6, bl2, bl2, false));
                        if (!aNM2.bHO()) continue;
                        String string7 = string2 + "-1";
                        string6 = string7 + ".png";
                        set.add(db.jl.a(string3 + "-1", string6, bl2, bl2, false));
                    }
                }
                this.kd.a(aCU2.brK(), set);
                return;
            }
            e e3 = this.b(aNM2);
            String string7 = e3.getAsString();
            if (!db.jl.isRegistered(string7)) {
                String string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + ".png";
                set.add(db.jl.a(string7, string8, bl2, bl2, false));
                if (aCU2.brs() && !db.jl.isRegistered(string7 + "-1")) {
                    string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + "-1.png";
                    set.add(db.jl.a(string7 + "-1", string8, bl2, bl2, false));
                }
                if (aNZ2 != null && aNZ2.buq() != null) {
                    for (aNZ aNZ4 : aNZ2.buq()) {
                        if (!aNZ4.bIC() || db.jl.isRegistered(string7 = (e3 = this.b(aNM2, aNZ4.bHI())).getAsString())) continue;
                        string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + "_" + aNZ4.bHI() + ".png";
                        set.add(db.jl.a(string7, string8, bl2, bl2, false));
                    }
                }
                if (aCU2.brv() == aNH.WINGS && aNZ2 != null && aNZ2.buq() != null && aNZ2.buq().size() > 0) {
                    string8 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + "_2.png";
                    set.add(db.jl.a(string7 + "-overlay", string8, bl2, bl2, false));
                }
            }
        } else {
            Object object;
            String string9 = null;
            boolean bl3 = false;
            switch (aNH2) {
                case BOW: {
                    string9 = "blc/textures/cosmetics/cupidbow/cupidbow_" + n2 + ".png";
                    break;
                }
                case INSIDER_NAMETAG_ICON: {
                    string9 = "blc/textures/cosmetics/insider_nametag/" + (aNM2.bHH() != null ? n2 + "/" : "") + n2 + ".avif";
                    bl3 = true;
                    bl2 = aNM2.bHE() == aNT.LINEAR;
                    break;
                }
                case BLC_NAMETAG_ICON: {
                    if (n2 == 1) {
                        string9 = "blc/textures/cosmetics/insider_nametag/badlion_logo.png";
                    }
                    bl3 = true;
                    bl2 = false;
                    break;
                }
                case SUPPORTER_PASS_ICON: {
                    object = "pass_icons";
                    string9 = "blc/textures/cosmetics/" + (String)object + "/" + n2 + "/" + (String)object + "_" + n2 + "-" + aCU2.brF().buH() + ".png";
                    bl3 = true;
                    bl2 = false;
                    break;
                }
                case WINGS: {
                    if (n2 != 1) break;
                    return;
                }
            }
            object = this.b(aNM2);
            String string10 = ((e)object).getAsString();
            if (string9 != null && !db.jl.isRegistered(string10)) {
                set.add(db.jl.a(string10, string9, bl2, bl2, bl3));
                switch (aCU2.brv()) {
                    case INSIDER_NAMETAG_ICON: 
                    case BLC_NAMETAG_ICON: {
                        if (db.jl.isRegistered(string10)) break;
                        set.add(db.jl.a(string10, string9, bl2, bl2, false));
                    }
                }
            }
        }
        this.kd.a(aCU2.brK(), set);
    }

    @Override
    public boolean b(aCU aCU2, aNM aNM2, int n2) {
        int n3 = aCU2.bru();
        String string = "blc/textures/cosmetics/elytra/elytra_" + n3 + ".png";
        String string2 = "elytra_" + n3;
        if (!this.cuU.contains(string2)) {
            this.cuU.add(string2);
            boolean bl2 = aNM2.bHE() == aNT.LINEAR;
            db.jl.a(string2, string, bl2, bl2, false);
            return false;
        }
        int n4 = db.jl.mc(string2);
        if (n4 == -1) {
            return false;
        }
        return db.jl.lZ(string2);
    }
}

