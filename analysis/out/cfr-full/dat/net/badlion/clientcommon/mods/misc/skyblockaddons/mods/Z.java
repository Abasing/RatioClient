/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.abS;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.gb;
import net.badlion.a.l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class Z
extends ait {
    @aBP
    public final MutableBoolean showLobbyDayUnder30 = new MutableBoolean(true);
    private final transient MutableInt bIW = new MutableInt(-1);

    public Z() {
        super("LobbyDay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.a(gb.GRAPHICS);
        this.h(new b(l.MIDDLE_LEFT, 0.0234f, 0.5f, 130.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    protected void eF(boolean bl2) {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return;
        }
        Pair<Double, Xl> pair = Z.aUy();
        if (pair.getA() > 30.0 && this.showLobbyDayUnder30.isTrue() && !bl2) {
            return;
        }
        boolean bl3 = this.graphicModeSettings.iG().getValue() != false || !db.jn.Mm() || bl2;
        this.fd(bl3);
        this.a(this.bIW, pair.getB());
        this.fe(bl3);
        super.eF(bl2);
    }

    @NotNull
    public static Pair<Double, Xl> aUy() {
        long l2 = abS.asi();
        double d2 = (double)l2 / 20.0 / 60.0 / 20.0;
        String string = String.valueOf(C.e(d2, 2));
        return Pair.of(d2, ab.a(ab.a("Day", WY.GOLD), ab.a("> ", WY.GRAY), ab.a(string, WY.WHITE)));
    }

    @Override
    public void reset() {
        this.showLobbyDayUnder30.setValue(true);
        super.reset();
    }

    @Override
    public String aDP() {
        return LC.b("Show Current Lobby Day", new Object[0]);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableLobbyDay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableLobbyDay.setValue(false);
        super.setDisabled();
    }
}

