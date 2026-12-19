/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.Ah;
import net.badlion.a.EE;
import net.badlion.a.EI;
import net.badlion.a.EJ;
import net.badlion.a.EP;
import net.badlion.a.Hr;
import net.badlion.a.LC;
import net.badlion.a.agw;
import net.badlion.a.ahU;
import net.badlion.a.aia;
import net.badlion.a.aib;
import net.badlion.a.uo;
import net.badlion.a.up;
import net.badlion.a.uq;
import net.badlion.a.ur;
import net.badlion.a.us;
import net.badlion.a.ut;
import net.badlion.a.uu;
import net.badlion.a.uv;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class un
extends uv<aib> {
    private long currentTime;
    private long Oe;
    private DateFormat OZ = new SimpleDateFormat("mm:ss");
    private EI<?> Pa;
    private Hr Pb;
    private Hr Pc;
    private Hr Pd;
    private Hr Pe;
    private EJ Pf;
    private EE<?> Pg;
    private EE<?> Ph;
    private EE<?> Pi;
    private EE<?> Pj;
    private final cx<String> Pk = new uo(this);

    public un(long l2, long l3) {
        super(LC.b("Create Circle Preset", new Object[0]));
        this.currentTime = l2;
        this.Oe = l3;
        this.setup();
    }

    @Override
    public Collection<zu<?>> wI() {
        agw agw2 = this.wt();
        zu[] zuArray = new zu[10];
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Duration (seconds)", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pa = (EI)((zu)((EI)new EI("", String.valueOf(5.0)).z(this.Pk)).c(EP.aff)).bT("replay-edit-popup-entry-partial");
        zuArray2[1] = this.Pa;
        zuArray[0] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray2);
        this.Pb = ((Hr)((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Starting time", new Object[0]), null).a(new uq(this))).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, (float)this.Oe / 1000.0f)).aN((float)this.currentTime / 1000.0f)).p(new up(this));
        zuArray[1] = this.Pb;
        this.Pc = ((Hr)((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Radius", new Object[0]), null).a(new ur(this))).bT("replay-edit-popup-entry")).aM(0.1f)).D(1.0f, 50.0f)).aN(5.0f)).a(new DecimalFormat("0.00"));
        zuArray[2] = this.Pc;
        this.Pd = ((Hr)((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Start rotation", new Object[0]), null).a(new us(this))).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, 360.0f)).aN(0.0f)).a(new DecimalFormat("0.00"));
        zuArray[3] = this.Pd;
        this.Pe = ((Hr)((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Rotation amount", new Object[0]), null).a(new ut(this))).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, 360.0f)).aN(360.0f)).a(new DecimalFormat("0.00"));
        zuArray[4] = this.Pe;
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Frame count", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pf = (EJ)new EJ(null, new uu(this)).cl(String.valueOf(10)).g(1).h(100).bT("replay-edit-popup-entry-partial");
        zuArray3[1] = this.Pf;
        zuArray[5] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray3);
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(LC.b("X Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pg = (EE)new EE(agw2.bdI.x, this.Pk).bT("replay-edit-popup-entry-partial");
        zuArray4[1] = this.Pg;
        zuArray[6] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray4);
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = new Ah(LC.b("Y Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Ph = (EE)new EE(agw2.bdI.y, this.Pk).bT("replay-edit-popup-entry-partial");
        zuArray5[1] = this.Ph;
        zuArray[7] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray5);
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = new Ah(LC.b("Z Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pi = (EE)new EE(agw2.bdI.z, this.Pk).bT("replay-edit-popup-entry-partial");
        zuArray6[1] = this.Pi;
        zuArray[8] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray6);
        zu[] zuArray7 = new zu[2];
        zuArray7[0] = new Ah(LC.b("Pitch", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pj = (EE)new EE(0.0, this.Pk).bT("replay-edit-popup-entry-partial");
        zuArray7[1] = this.Pj;
        zuArray[9] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray7);
        return Arrays.asList(zuArray);
    }

    protected aib wO() {
        try {
            long l2 = (long)(Double.parseDouble(this.Pa.Eg().DU()) * 1000.0);
            long l3 = this.Pb.getLongValue();
            double d2 = this.Pc.getValue();
            float f2 = this.Pd.getValue();
            float f3 = this.Pe.getValue();
            int n2 = this.Pf.getValue();
            double d3 = Double.parseDouble(this.Pg.Eg().DU());
            double d4 = Double.parseDouble(this.Ph.Eg().DU());
            double d5 = Double.parseDouble(this.Pi.Eg().DU());
            float f4 = Float.parseFloat(this.Pj.Eg().DU());
            agw agw2 = new agw(d3, d4, d5, 0.0f, f4, ahU.aBC());
            return new aib(l3, l3 + l2, agw2, d2, f2, f3, n2);
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    protected /* synthetic */ aia wP() {
        return this.wO();
    }

    static /* synthetic */ Hr a(un un2) {
        return un2.Pb;
    }

    static /* synthetic */ DateFormat b(un un2) {
        return un2.OZ;
    }
}

