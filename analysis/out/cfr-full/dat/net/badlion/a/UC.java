/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.LC;
import net.badlion.a.agO;
import net.badlion.a.ud;
import net.badlion.a.ue;
import net.badlion.a.uf;
import net.badlion.a.ug;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class uc
extends ug<agO> {
    private static final Logger LOGGER = LogManager.getLogger(uc.class);
    private EI<?> OB;
    private EI<?> OC;
    private EI<?> OD;
    private EI<?> OE;
    private EI<?> OF;
    private EI<?> OG;
    private EI<?> OH;
    private EI<?> OI;

    public uc(agO agO2) {
        super(LC.b("Edit Marker", new Object[0]), agO2);
    }

    @Override
    public Collection<zu<?>> wI() {
        zu[] zuArray = new zu[8];
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Name", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OB = (EI)new EI("", ((agO)this.value).getName()).bT("replay-edit-popup-entry-partial");
        zuArray2[1] = this.OB;
        zuArray[0] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray2);
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Time Index", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OC = (EI)new EI("", String.valueOf(((agO)this.value).getTime())).bT("replay-edit-popup-entry-partial");
        zuArray3[1] = this.OC;
        zuArray[1] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray3);
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(LC.b("X Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OD = (EI)new EI("", String.valueOf(((agO)this.value).getX())).bT("replay-edit-popup-entry-partial");
        zuArray4[1] = this.OD;
        zuArray[2] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray4);
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = new Ah(LC.b("Y Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OE = (EI)new EI("", String.valueOf(((agO)this.value).getY())).bT("replay-edit-popup-entry-partial");
        zuArray5[1] = this.OE;
        zuArray[3] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray5);
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = new Ah(LC.b("Z Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OF = (EI)new EI("", String.valueOf(((agO)this.value).lg())).bT("replay-edit-popup-entry-partial");
        zuArray6[1] = this.OF;
        zuArray[4] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray6);
        zu[] zuArray7 = new zu[2];
        zuArray7[0] = new Ah(LC.b("Camera Yaw", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OG = (EI)new EI("", String.valueOf(((agO)this.value).getYaw())).bT("replay-edit-popup-entry-partial");
        zuArray7[1] = this.OG;
        zuArray[5] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray7);
        zu[] zuArray8 = new zu[2];
        zuArray8[0] = new Ah(LC.b("Camera Pitch", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OH = (EI)new EI("", String.valueOf(((agO)this.value).getPitch())).bT("replay-edit-popup-entry-partial");
        zuArray8[1] = this.OH;
        zuArray[6] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray8);
        zu[] zuArray9 = new zu[2];
        zuArray9[0] = new Ah(LC.b("Camera Roll", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OI = (EI)new EI("", String.valueOf(((agO)this.value).aAz())).bT("replay-edit-popup-entry-partial");
        zuArray9[1] = this.OI;
        zuArray[7] = ((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray9);
        return Arrays.asList(zuArray);
    }

    @Override
    public Collection<zu<?>> wJ() {
        return Arrays.asList(((AO)new AO(LC.b("Remove", new Object[0])).f(new ud(this))).bT("replay-edit-popup-button"), ((AO)new AO(LC.b("Go To", new Object[0])).f(new ue(this))).bT("replay-edit-popup-button"), ((AO)new AO(LC.b("Save", new Object[0])).f(new uf(this))).bT("replay-edit-popup-button"));
    }

    @Override
    public void save() {
        try {
            ((agO)this.value).setName(this.OB.Eg().DU());
            ((agO)this.value).eW(Integer.parseInt(this.OC.Eg().DU()));
            ((agO)this.value).B(Double.parseDouble(this.OD.Eg().DU()));
            ((agO)this.value).C(Double.parseDouble(this.OE.Eg().DU()));
            ((agO)this.value).D(Double.parseDouble(this.OF.Eg().DU()));
            ((agO)this.value).cQ(Float.parseFloat(this.OG.Eg().DU()));
            ((agO)this.value).setPitch(Float.parseFloat(this.OH.Eg().DU()));
            ((agO)this.value).cR(Float.parseFloat(this.OI.Eg().DU()));
        }
        catch (Exception exception) {
            LOGGER.warn("Something went wrong trying to save an event marker!", (Throwable)exception);
        }
    }
}

