/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Locale;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.asE;
import net.badlion.a.db;

public class aqr
extends aqh {
    private Vg bOv;

    public aqr(aqg aqg2) {
        super(aqg2);
    }

    public int a(Vg vg2, int n2, int n3, boolean bl2) {
        List<String> list;
        if (this.aWj().G(n2, n3, 16, 16)) {
            return -1;
        }
        int n4 = 16;
        int n5 = n2;
        int n6 = n3;
        if (bl2) {
            ++n4;
            --n5;
            --n6;
            if (!vg2.isEmpty() && this.aWd().bNY) {
                asE.b(n2, n3, vg2);
            }
        }
        if (this.aWd().bNY) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.aes();
            db.iW.s(0.0f, 0.0f, 35.0f);
        }
        if (!vg2.isEmpty()) {
            if (this.aWd().bNY) {
                db.iW.aei();
                db.minecraft.UV().a(vg2, n2, n3, false, false);
                db.iW.aej();
                db.iW.aea();
                db.iW.adX();
            }
            if (this.aWd().bNT && this.bNS.D(n5, n6, n4, n4)) {
                list = vg2.dB(db.minecraft.getGameSettings().ahq());
                if (!(list.isEmpty() || list.size() == 1 && WY.getTextWithoutFormattingCodes((String)list.get(0)).trim().equals(""))) {
                    ais.bhm.a(vg2, list);
                    this.bNS.c(list, true);
                }
                if (this.bOv != vg2) {
                    db.jK.bA(-1);
                }
                this.bOv = vg2;
            }
        }
        if (this.aWd().bNY) {
            db.iW.aet();
            if (vg2.getStackSize() > 1) {
                list = WY.WHITE.toString() + vg2.getStackSize();
                int n7 = n2 + 17 - this.bNS.cq((String)((Object)list));
                int n8 = n3 + 9;
                db.iW.s(0.0f, 0.0f, 60.0f);
                this.bNS.b((String)((Object)list), n7, n8, true);
                db.iW.s(0.0f, 0.0f, -60.0f);
            }
            if (!this.aWo().aWz() && bl2 && this.bNS.D(n2, n3, 16, 16) && this.aWd().bNV) {
                this.bNS.f(n2, n3, 16, 16, -2130706433);
            }
            boolean bl3 = true;
            if (this.aWd().bNX != null) {
                if (vg2.isEmpty()) {
                    bl3 = false;
                } else if (!WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).toLowerCase(Locale.ROOT).contains(this.aWd().bNX)) {
                    bl3 = false;
                }
            }
            if (!bl3) {
                this.bNS.f(n2, n3, 16, 16, this.aWt().searchNoMatchOverlay);
            }
        }
        return this.bNS.C(n5, n6, n4, n4);
    }

    public void aWg() {
        Vg vg2 = db.minecraft.UP().YF().abj();
        this.bNS.pushState();
        this.bNS.fY(false);
        this.bNS.fV(false);
        db.iW.s(0.0f, 0.0f, 100.0f);
        String string = null;
        int n2 = this.aWo().aWy();
        if (n2 != -1) {
            vg2 = vg2.aaL();
            vg2.cQ(n2);
            if (vg2.getStackSize() == 0) {
                vg2.cQ(1);
                string = "" + (Object)((Object)WY.YELLOW) + "0";
            }
        }
        this.bNS.d(vg2, this.aWr().kY() - 8, this.aWr().kZ() - 8);
        if (string != null) {
            int n3 = this.aWr().kY() + 9 - this.bNS.cq(string);
            int n4 = this.aWr().kZ() + 1;
            db.iW.s(0.0f, 0.0f, 60.0f);
            this.bNS.b(string, n3, n4, true);
            db.iW.s(0.0f, 0.0f, -60.0f);
        }
        this.bNS.aWe();
    }
}

