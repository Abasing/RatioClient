/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import net.badlion.a.LC;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.acw;
import net.badlion.a.ais;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.db;
import net.badlion.a.oE;
import net.badlion.clientcommon.util.ck;
import org.jetbrains.annotations.NotNull;

public class k {
    private static final long bkv = 3000L;
    private String bkw;
    private long bkx = System.currentTimeMillis();
    private int bky = 1;
    private long bkz = System.currentTimeMillis();
    private String bkA;

    public boolean a(Va va2, @NotNull Vg vg2) {
        if (!asw.isOnSkyblock()) {
            return false;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.aCC() && !asw.isInDungeon() && asy.c(va2)) {
            return this.F(vg2);
        }
        return false;
    }

    public boolean F(@NotNull Vg vg2) {
        String string;
        if (ais.bia.aVU() || db.getInstance().fI().p(oE.class)) {
            return false;
        }
        String string2 = string = !vg2.isEmpty() && vg2.aaG() ? vg2.getDisplayName() : "";
        if (!vg2.isEmpty() && this.a(vg2, false)) {
            if (this.bkw != null && this.bkw.equals(string) && System.currentTimeMillis() - this.bkx < 3000L && this.bky >= 2) {
                this.bkx = System.currentTimeMillis();
            } else {
                this.bky = this.bkw != null && this.bkw.equals(string) ? (System.currentTimeMillis() - this.bkx > 3000L ? 1 : ++this.bky) : 1;
                acw.a(false, "\u00a7c" + LC.b("Click/drop this item {0} more times if you really want to do this.", 3 - this.bky), new Object[0]).send();
                this.bkw = string;
                this.bkx = System.currentTimeMillis();
                return true;
            }
        }
        this.bkw = null;
        return false;
    }

    public boolean s(int n2, boolean bl2) {
        boolean bl3;
        String string;
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        Vg vg2 = db.minecraft.UP().YD();
        String string2 = string = !vg2.isEmpty() && vg2.aaG() ? vg2.getDisplayName() : "";
        if (!ais2.isEnabled()) {
            return false;
        }
        if (vg2.isEmpty()) {
            return true;
        }
        boolean bl4 = bl3 = asw.isInDungeon() && ais.bhD.isStarted();
        if (ais2.aCD() && asw.isOnSkyblock() && !bl3 && ais2.aDA().contains(n2) && (n2 >= 9 || bl2 && n2 >= 5)) {
            db.minecraft.a(ck.BASS, 0.5f);
            acw.a(false, "\u00a7c" + LC.b("This slot is locked.", new Object[0]), new Object[0]).send();
            return true;
        }
        if (bl3) {
            return false;
        }
        if (ais2.aCC() && asw.isOnSkyblock() && this.a(vg2, true)) {
            acw.a(false, "\u00a7c" + LC.b("Dropping was canceled because the item is rare or a tool.", new Object[0]), new Object[0]).send();
            return true;
        }
        if (!ais2.dropConfirmation.isTrue() || asw.isInDungeon() || !ais2.dropConfirmationInOtherGames.isTrue() && !asw.isOnSkyblock()) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (this.bkA != null && this.bkA.equals(string) && l2 - this.bkz < 3000L) {
            this.bkz = 0L;
            this.bkA = null;
            return false;
        }
        this.bkz = l2;
        this.bkA = string;
        acw.a(false, "\u00a7c" + LC.b("Confirm by dropping again!", new Object[0]), new Object[0]).send();
        return true;
    }

    private boolean a(@NotNull Vg vg2, boolean bl2) {
        boolean bl3;
        if (asw.isInDungeon()) {
            return false;
        }
        asF asF2 = asF.fromItem(vg2);
        boolean bl4 = bl3 = asF2 != null && asF2 != asF.COMMON && asF2 != asF.UNCOMMON;
        if (!bl2) {
            bl3 = bl3 && asF2 != asF.RARE;
        }
        return vg2.kC().aan() || bl3 || vg2.aaG() && vg2.getDisplayName().contains("Backpack");
    }

    public boolean a(Vg vg2, int n2, int n3, float f2, float f3, int n4, int n5) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.aCC() && asw.isOnSkyblock()) {
            boolean bl2 = f2 < (float)n2 || f3 < (float)n3 || f2 >= (float)(n2 + n4) || f3 >= (float)(n3 + n5);
            return bl2 && vg2 != null && ais.bhi.F(vg2);
        }
        return false;
    }
}

