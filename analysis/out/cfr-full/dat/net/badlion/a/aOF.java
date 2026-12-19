/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.KJ;
import net.badlion.a.LC;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiP;
import net.badlion.a.aog;
import net.badlion.a.aoj;
import net.badlion.a.aok;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fe;
import net.badlion.a.gI;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aof
extends aiP {
    private final transient KJ bDt = new KJ().l(3.0);
    private transient aok bDu;
    private transient a bDv;
    @aiM
    @aBP
    private MutableBoolean enabled = new MutableBoolean(true);

    private boolean aQY() {
        return "Quad Link Legacy - Wizardman".equals(asA.bbb().orElse(null));
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Rift Wizardman 4 In A Row Solver", new Object[0]), this.enabled);
    }

    @aiK(aDT=5)
    private void aQZ() {
        if (!this.aQY()) {
            this.bDv = null;
            this.bDu = null;
            return;
        }
        aok aok2 = this.aRa();
        if (aok2.equals(this.bDu) || this.bDu != null && this.bDu.aRj() > aok2.aRj()) {
            return;
        }
        this.bDu = aok2;
        this.bDv = null;
        if (this.bDu.aRj() % 2 == 0) {
            return;
        }
        db.jp.l(() -> {
            aoj aoj2 = new aoj();
            int n2 = aoj2.b(aok2);
            int n3 = aoj2.d(aok2);
            db.jp.m(() -> {
                if (Objects.equals(this.bDu, aok2)) {
                    this.bDv = new a(n3, n2, aok2.aRj(), null);
                }
            });
        });
    }

    private aok aRa() {
        aok aok2 = new aok();
        UZ uZ2 = asA.bba().orElse(null);
        Vg vg2 = uZ2.cJ(18);
        if (vg2.isEmpty()) {
            return aok2;
        }
        String string = WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).split(":")[0].split(" ")[0];
        for (int i2 = 0; i2 < 6; ++i2) {
            for (int i3 = 0; i3 < 7; ++i3) {
                Vg vg3 = uZ2.cJ(i3 + 46 - 9 * i2);
                if (vg3.isEmpty() || vg3.kC().aaB().orElse(null) == Vl.ITEM_FRAME || vg3.kC().aaB().orElse(null) == Vl.PAINTING) continue;
                String string2 = WY.getTextWithoutFormattingCodes(vg3.getDisplayName()).split(" ")[0];
                if (string.equals(string2)) {
                    aok2.gh(i3);
                    aok2.aRh();
                    continue;
                }
                aok2.aRh();
                aok2.gh(i3);
            }
        }
        aok2.aRh();
        return aok2;
    }

    @aiG
    private void c(fe fe2) {
        if (!this.aQY()) {
            return;
        }
        if (this.bDu == null) {
            return;
        }
        if (this.bDu.aRj() % 2 == 0) {
            this.bDt.cL("Wizardman's move!");
        } else if (this.bDv == null) {
            this.bDt.cL("Loading best move...");
        } else {
            this.bDt.cL(this.bDv.getString());
        }
        this.bDt.clearCache();
        this.bDt.r((float)db.minecraft.UJ() / 2.0f - this.bDt.getWidth() / 2.0f, (float)db.minecraft.UK() - this.bDt.getHeight() - 30.0f, -1.0f, -1.0f);
    }

    @Override
    public boolean isEnabled() {
        if (!super.isEnabled() || asw.getCurrentLocation() != asw.WIZARDMAN_BUREAU || this.enabled.isFalse()) {
            return false;
        }
        if (!this.aQY()) {
            this.bDv = null;
            this.bDu = null;
            return false;
        }
        return true;
    }

    public void a(int n2, float f2, float f3, Vg vg2) {
        if (!this.isEnabled() || this.bDv == null) {
            return;
        }
        int n3 = n2 % 9;
        int n4 = n2 / 9;
        if (n3 == this.bDv.aRc() + 1 && n4 <= 6) {
            gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, aCN.bAK);
        }
    }

    private static class a {
        private final int bDw;
        private final int bDx;
        private final int bDy;

        private a(int n2, int n3, int n4) {
            this.bDw = n2;
            this.bDx = n3;
            this.bDy = n4;
        }

        public int aRb() {
            return this.bDw;
        }

        public int aRc() {
            return this.bDx;
        }

        public String getString() {
            if (this.bDw == 0) {
                return "Draw (if no blunder)";
            }
            int n2 = 22 - Math.abs(this.bDw) - this.bDy / 2;
            if (this.bDw > 0) {
                return "Player win in " + n2 + " moves!";
            }
            return "Wizardman win in " + n2 + " moves!";
        }

        /* synthetic */ a(int n2, int n3, int n4, aog aog2) {
            this(n2, n3, n4);
        }
    }
}

