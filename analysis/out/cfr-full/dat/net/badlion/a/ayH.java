/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.Aw;
import net.badlion.a.FH;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.YR;
import net.badlion.a.Yq;
import net.badlion.a.gP;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ayH
extends YN<ayH, MutableBoolean> {
    private final MutableBoolean aSn;
    private final zu<?> coc;
    private final Runnable cod;
    private final Runnable coe;

    public ayH(String string, MutableBoolean mutableBoolean, zu<?> zu2, Runnable runnable, Runnable runnable2) {
        super(string);
        this.aSn = mutableBoolean;
        this.coc = zu2;
        this.cod = runnable;
        this.coe = runnable2;
    }

    @Override
    public zu<?> a(YR yR2, Yq yq2, float f2) {
        FH fH2 = new FH(f2, this.getName(), this.getDescription(), new Aw(this.aSn, mutableBoolean -> this.cod.run()));
        if (this.coc != null) {
            fH2.y(this.coc);
        }
        fH2.y((zu<?>)((AC)((AC)new AC(gP.yw).f(this.coe::run)).c(this.coc == null ? "waypoint-group-list-rendermode" : "", "waypoint-group-list-button-elm")).y(((II)((II)new II(LC.b("Click to reset to default!", new Object[0]), "modoption").a(IJ.a.MOUSE_RIGHT)).cI(true)).cB(true)));
        return fH2;
    }
}

