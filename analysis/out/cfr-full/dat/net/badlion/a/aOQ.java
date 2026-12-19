/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.UI;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.aoU;
import net.badlion.a.asw;
import net.badlion.a.db;

public abstract class aoq
extends aiP {
    protected Optional<UI> aGR() {
        if (!ais.bhF.aGQ() || ais.bhF.aGJ() != aoU.RIFTSTALKER_BLOODFIEND) {
            return Optional.empty();
        }
        return ais.bhF.aGR();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && asw.isInTheRift() && asw.getCurrentRiftArea() == asw.a.STILLGORE_CHATEAU;
    }

    protected Stream<String> aRr() {
        return this.P(0.2, 2.0, 1.0).map(UI::WN);
    }

    protected Stream<UI> P(double d2, double d3, double d4) {
        return this.Q(d2, d3, d4).filter(uI2 -> uI2.WL() && uI2.WM() && uI2.WN() != null);
    }

    protected Stream<UI> Q(double d2, double d3, double d4) {
        if (!ais.bhF.aGQ() || ais.bhF.aGJ() != aoU.RIFTSTALKER_BLOODFIEND) {
            return Stream.empty();
        }
        UI uI2 = ais.bhF.aGS().orElse(null);
        if (uI2 == null) {
            return Stream.empty();
        }
        double d5 = uI2.lO() - d2 / 2.0;
        double d6 = uI2.lP() - d3;
        double d7 = uI2.lQ() - d2 / 2.0;
        double d8 = d3 + d4;
        return db.minecraft.kA().e(d5, d6, d7, d5 + d2, d6 + d8, d7 + d2).stream();
    }
}

