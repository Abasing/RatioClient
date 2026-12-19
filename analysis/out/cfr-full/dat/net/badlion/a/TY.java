/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.regex.Pattern;
import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.EW;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.agS;
import net.badlion.a.tA;
import net.badlion.a.tB;
import net.badlion.a.tC;
import net.badlion.a.tD;
import net.badlion.a.tz;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class ty
extends zu<ty> {
    private static final Pattern PATTERN = Pattern.compile("[0-9]{1,2}:[0-9]{1,2}");
    private static final EW Og = new EW(PATTERN.toString(), new tz());
    private final agS Oh;

    public ty(agS agS2, String string) {
        this.Oh = agS2;
        this.bT("replay-effects-effect-element");
        this.d(new zu[]{new Ah(string).bT("replay-effects-effect-text-title"), new Ah(LC.b("Start: ", new Object[0])).bT("replay-effects-effect-text"), ((zu)((EI)new EI(agS2.start.toString(), Og).z(new tA(this))).ck(this.format(this.Oh.start.longValue()))).bT("replay-effects-effect-input"), new Ah(LC.b("End: ", new Object[0])).bT("replay-effects-effect-text"), ((EI)((zu)new EI(agS2.end.toString(), Og).z(new tB(this))).bT("replay-effects-effect-input")).ck(this.format(this.Oh.end.longValue()))});
    }

    public zt a(String string, MutableDouble mutableDouble, float f2, float f3, float f4) {
        zu[] zuArray = new zu[3];
        zuArray[0] = new Ah(string).bT("replay-effects-effect-slider-text");
        Ah ah2 = (Ah)new Ah(mutableDouble.toString()).bT("replay-effects-effect-slider-value-text");
        zuArray[1] = ah2;
        zuArray[2] = ((Iw)((Iw)((Iw)new Iw(mutableDouble).a(new tC(this, mutableDouble, ah2))).bT("replay-effects-effect-slider")).D(f2, f3)).aM(f4);
        return (zt)((zt)new zt().bT("replay-effects-effect-slider-container")).d(zuArray);
    }

    public ty wF() {
        this.d(new zu[]{((AO)new AO(LC.b("Add Effect", new Object[0])).bT("replay-effects-effect-button")).f(new tD(this))});
        return this;
    }

    private long bt(String string) {
        String[] stringArray = string.split(":");
        String string2 = stringArray[0];
        String string3 = stringArray[1];
        long l2 = Long.parseLong(string2) * 60000L;
        long l3 = Long.parseLong(string3) * 1000L;
        return l2 + l3;
    }

    private String format(long l2) {
        long l3 = l2 / 1000L / 60L;
        long l4 = l2 / 1000L % 60L;
        String string = Long.toString(l4);
        String string2 = string.length() >= 2 ? string.substring(0, 2) : "0" + string;
        return l3 + ":" + string2;
    }

    static /* synthetic */ Pattern wG() {
        return PATTERN;
    }

    static /* synthetic */ long a(ty ty2, String string) {
        return ty2.bt(string);
    }

    static /* synthetic */ agS a(ty ty2) {
        return ty2.Oh;
    }
}

