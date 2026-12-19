/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vt;
import net.badlion.a.WY;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.axe;
import net.badlion.a.axh;
import net.badlion.a.db;
import net.badlion.a.l;
import net.badlion.clientcommon.util.A;
import net.badlion.clientcommon.util.bU;

public class axi
extends axh {
    @aBP
    private final aCN category = new aCN(-1);
    @aBP
    private final aCN gameVersion = new aCN(-1);
    @aBP
    private final aCN dimension = new aCN(-1);
    @aBP
    private final aCN biome = new aCN(-1);
    private final transient bU clE = new bU(4);

    public axi() {
        super("Info", l.TOP_LEFT, 10, 10, 200, 80);
    }

    @Override
    protected void a(alo<?> alo2) {
        alo2.b(new Zj(LC.b("Speedrun Category", new Object[0]), this.category).eA(true), new Zj(LC.b("Game Version", new Object[0]), this.gameVersion).eA(true), new Zj(LC.b("Dimension", new Object[0]), this.dimension).eA(true), new Zj(LC.b("Biome", new Object[0]), this.biome).eA(true));
    }

    @Override
    protected void eF(boolean bl2) {
        String string;
        boolean bl3;
        int n2 = 0;
        int n3 = 2;
        int n4 = 0;
        Vt vt2 = db.minecraft.UO();
        boolean bl4 = bl3 = this.blf().blc() != -1L;
        if (!this.blf().isRunning()) {
            string = bl3 ? (Object)((Object)WY.GREEN) + "Speedrun Completed!" : (Object)((Object)WY.RED) + "Speedrun Inactive";
            this.b(this.clE.iC(n4++), 2.0f, n3, string, aCN.afV);
            n2 = Math.max(n2, vt2.cq(string));
            n3 += 20;
        }
        if ((this.blf().isRunning() || bl3) && (this.category.isEnabled() || bl3)) {
            axe axe2 = this.blf().bkY();
            boolean bl5 = this.blf().bla().isTrue();
            string = axe2.toString();
            if (axe2 == axe.ANY && bl5) {
                string = string + " Glitchless";
            }
            this.b(this.clE.iC(n4++), 2.0f, n3, string, this.category);
            n2 = Math.max(n2, vt2.cq(string));
            string = axe2 != axe.ANY ? this.blf().bkZ().getShortName() + (bl5 ? "G" : "") : this.blf().bkZ().getName();
            this.b(this.clE.iC(n4++), 2.0f, n3 += 20, string, this.category);
            n2 = Math.max(n2, vt2.cq(string));
            n3 += 20;
        }
        if (this.gameVersion.isEnabled()) {
            string = db.getInstance().fr().toFormattedString();
            this.b(this.clE.iC(n4++), 2.0f, n3, string, this.gameVersion);
            n2 = Math.max(n2, vt2.cq(string));
            n3 += 20;
        }
        if (!bl3) {
            if (this.dimension.isEnabled()) {
                string = this.blg();
                this.b(this.clE.iC(n4++), 2.0f, n3, string, this.dimension);
                n2 = Math.max(n2, vt2.cq(string));
                n3 += 20;
            }
            if (this.biome.isEnabled()) {
                string = this.blh();
                this.b(this.clE.iC(n4++), 2.0f, n3, string, this.biome);
                n2 = Math.max(n2, vt2.cq(string));
                n3 += 20;
            }
        }
        this.clC = n2 * 2 + 5;
        this.clD = n3;
    }

    private String blg() {
        UP uP2 = db.minecraft.UP();
        switch (uP2.kA().ani()) {
            case UNKNOWN: {
                return "Dimension: " + (Object)((Object)WY.GRAY) + "Unknown??";
            }
            case NETHER: {
                return "Dimension: " + (Object)((Object)WY.RED) + "Nether";
            }
            case END: {
                return "Dimension: " + (Object)((Object)WY.DARK_PURPLE) + "End";
            }
        }
        return "Dimension: " + (Object)((Object)WY.GREEN) + "Overworld";
    }

    private String blh() {
        UP uP2 = db.minecraft.UP();
        int n2 = (int)uP2.lO();
        int n3 = (int)uP2.lP();
        int n4 = (int)uP2.lQ();
        String string = uP2.kA().R(n2, n3, n4);
        String string2 = uP2.kA().S(n2, n3, n4);
        WY wY2 = A.mm(string2);
        if (wY2 == null) {
            wY2 = WY.GRAY;
        }
        return "Biome: " + (Object)((Object)wY2) + string;
    }

    @Override
    public void reset() {
        super.reset();
        this.category.setColor(-1);
        this.category.setEnabled(true);
        this.gameVersion.setColor(-1);
        this.gameVersion.setEnabled(true);
        this.dimension.setColor(-1);
        this.dimension.setEnabled(true);
        this.biome.setColor(-1);
        this.biome.setEnabled(true);
    }
}

