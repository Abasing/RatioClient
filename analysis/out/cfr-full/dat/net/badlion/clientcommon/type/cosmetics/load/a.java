/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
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
import net.badlion.a.dx;
import net.badlion.clientcommon.type.cosmetics.load.c;
import net.badlion.clientcommon.type.cosmetics.load.e;
import net.badlion.clientcommon.util.j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class a
extends c {
    private static final Logger LOGGER = LogManager.getLogger(a.class);
    private final aCX kd;

    public a(aCX aCX2) {
        this.kd = aCX2;
    }

    @Override
    public boolean a(aCU aCU2, aNM aNM2, int n2) {
        if (aNM2 == null) {
            return false;
        }
        String string = this.b(aNM2).getAsString();
        dx dx2 = db.jl.ma(string);
        if (dx2 == null) {
            this.a(aNM2, aCU2);
            return false;
        }
        aCW aCW2 = aCU2.brK();
        int n3 = aCW2.bru();
        if (aCU2.brq() && aCU2.brw() != null && aCU2.brw().has("color") && (aCU2.brv() != aNH.HAT || n3 != 159)) {
            this.kd.V(aCU2);
        } else {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        return this.a(dx2, n2, aCU2, aNM2);
    }

    @Override
    public void a(aNM aNM2, aCU aCU2) {
        Set<String> set;
        if (!this.cuT.add(aCU2.brK())) {
            return;
        }
        aNH aNH2 = aNM2.buI();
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
            String string2;
            if (aNM2.bHH() != null) {
                String string3;
                e e2 = this.b(aNM2);
                String string4 = e2.getAsString();
                if (!db.jl.md(string4)) {
                    String string5 = "blc/textures/cosmetics/" + string + "/" + n2 + "/" + string + "_" + n2;
                    String object = (String)string5 + ".avif";
                    set.add(db.jl.a(string4, object, bl2, bl2, false));
                    if (aNM2.bHO()) {
                        string3 = (String)string5 + "-1";
                        String string6 = string3 + ".avif";
                        set.add(db.jl.a(string4 + "-1", string6, bl2, bl2, false));
                    }
                }
                if (aNZ2 != null && aNZ2.bIC()) {
                    for (aNZ aNZ3 : aNZ2.buq()) {
                        e2 = this.b(aNM2, aNZ3.bHI());
                        string4 = e2.getAsString();
                        if (db.jl.isRegistered(string4)) continue;
                        string3 = "blc/textures/cosmetics/" + string + "/" + n2 + "/" + string + "_" + n2 + "_" + aNZ3.bHI();
                        String string7 = string3 + ".avif";
                        set.add(db.jl.a(string4, string7, bl2, bl2, false));
                        if (!aNM2.bHO()) continue;
                        String string8 = string3 + "-1";
                        string7 = string8 + ".avif";
                        set.add(db.jl.a(string4 + "-1", string7, bl2, bl2, false));
                    }
                }
                this.kd.a(aCU2.brK(), set);
                return;
            }
            e e3 = this.b(aNM2);
            String string8 = e3.getAsString();
            if (aNH2 == aNH.WINGS && n2 == 1 && !db.jl.isRegistered(string8)) {
                string2 = "blc/textures/cosmetics/wing/dragon.avif";
                set.add(db.jl.a(string8, string2, false, false, false));
            }
            if (!db.jl.isRegistered(string8)) {
                string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + ".avif";
                set.add(db.jl.a(string8, string2, bl2, bl2, false));
                if ((aCU2.brs() || aNM2.bHO()) && !db.jl.isRegistered(string8 + "-1")) {
                    string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + "-1.avif";
                    set.add(db.jl.a(string8 + "-1", string2, bl2, bl2, false));
                }
                if (aNZ2 != null && aNZ2.buq() != null) {
                    for (aNZ aNZ4 : aNZ2.buq()) {
                        if (!aNZ4.bIC() || db.jl.isRegistered(string8 = (e3 = this.b(aNM2, aNZ4.bHI())).getAsString())) continue;
                        string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + "_" + aNZ4.bHI() + ".avif";
                        set.add(db.jl.a(string8, string2, bl2, bl2, false));
                    }
                }
                if (aNH2 == aNH.WINGS && aNZ2 != null && aNZ2.buq() != null && aNZ2.buq().size() > 0) {
                    string2 = "blc/textures/cosmetics/" + string + "/" + string + "_" + n2 + "_2.avif";
                    set.add(db.jl.a(string8 + "-overlay", string2, bl2, bl2, false));
                }
            }
        } else {
            Object object;
            String string9 = null;
            boolean bl3 = false;
            switch (aNH2) {
                case BOW: {
                    string9 = "blc/textures/cosmetics/cupidbow/cupidbow_" + n2 + ".avif";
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
                        string9 = "blc/textures/cosmetics/insider_nametag/badlion_logo.avif";
                    }
                    bl3 = true;
                    bl2 = false;
                    break;
                }
                case SUPPORTER_PASS_ICON: {
                    object = "pass_icons";
                    string9 = "blc/textures/cosmetics/" + (String)object + "/" + n2 + "/" + (String)object + "_" + n2 + "-" + aCU2.brF().buH() + ".avif";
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
            LOGGER.debug("Trying to load nametag texture {}/{} {}", (Object)aNH2, (Object)n2, (Object)string10);
            if (string9 != null && !db.jl.isRegistered(string10)) {
                LOGGER.debug("Load nametag texture {}/{} {}", (Object)aNH2, (Object)n2, (Object)string10);
                set.add(db.jl.a(string10, string9, bl2, bl2, bl3));
            }
        }
        this.kd.a(aCU2.brK(), set);
    }

    @Override
    public boolean b(aCU aCU2, aNM aNM2, int n2) {
        int n3 = aCU2.bru();
        String string = "blc/textures/cosmetics/elytra/elytra_" + n3 + ".avif";
        String string2 = "elytra_" + n3;
        dx dx2 = db.jl.ma(string2);
        if (dx2 == null && !this.cuU.contains(string2)) {
            this.cuU.add(string2);
            boolean bl2 = aNM2.bHE() == aNT.LINEAR;
            db.jl.a(string2, string, bl2, bl2, false);
            return false;
        }
        return this.a(dx2, n2, aCU2, aNM2);
    }

    private boolean a(dx dx2, int n2, aCU aCU2, aNM aNM2) {
        int n3;
        if (dx2 == null) {
            return false;
        }
        if (n2 <= 0 && aCU2 != null && aNM2 != null && aNM2.bHH() != null) {
            int n4 = this.kd.a(aNM2, aCU2.brv(), aCU2.bru());
            n3 = dx2.P(n4);
        } else {
            n3 = dx2.P(n2);
            if (n3 == -1) {
                n3 = dx2.P(0);
            }
        }
        if (aCU2 != null) {
            j.a a2;
            aFB aFB2;
            float f2;
            aFC aFC2 = this.kd.bsr();
            if (aCU2.brr() && (f2 = aCU2.Cv()) != 1.0f && (aFB2 = aFC2.b(n3, (a2 = dx2.eK()).getWidth(), a2.getHeight(), f2)).isComplete()) {
                n3 = aFB2.Da();
            }
        }
        if (n3 != -1) {
            db.iW.cw(n3);
            return true;
        }
        return false;
    }
}

