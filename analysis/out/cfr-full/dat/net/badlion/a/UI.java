/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.Ah;
import net.badlion.a.Dz;
import net.badlion.a.EI;
import net.badlion.a.LC;
import net.badlion.a.XT;
import net.badlion.a.agC;
import net.badlion.a.agD;
import net.badlion.a.agu;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahG;
import net.badlion.a.aht;
import net.badlion.a.ahv;
import net.badlion.a.ahw;
import net.badlion.a.ahy;
import net.badlion.a.ahz;
import net.badlion.a.uh;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class ui
extends uh {
    private static final Logger LOGGER = LogManager.getLogger(ui.class);
    private EI<?> OD;
    private EI<?> OE;
    private EI<?> OF;
    private EI<?> OG;
    private EI<?> OH;
    private EI<?> OI;
    private Dz<XT> OO;
    public Dz<String> OP;

    public ui(float f2, agC agC2, ahE ahE2, ahD ahD2) {
        super(LC.b("Edit Position Keyframe", new Object[0]), f2, agC2, ahE2, ahD2);
        ahG ahG2 = this.OL.a(this.OM, ahD2);
        if (ahG2 != null) {
            ahy ahy2 = ahG2.aBd();
            this.OP.i(this.a(ahy2));
        }
    }

    @Override
    public Collection<zu<?>> wI() {
        Collection<zu<?>> collection = super.wI();
        Vector3d vector3d = new Vector3d((Vector3dc)((ahD)this.value).d(agD.bdV).get());
        agu agu2 = new agu((Vector3fc)((ahD)this.value).d(agD.bdW).get());
        Integer n2 = ((ahD)this.value).d(agD.bdZ).orElse(0);
        zt[] ztArray = new zt[8];
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ah(LC.b("X Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OD = (EI)new EI("", String.valueOf(vector3d.x)).bT("replay-edit-popup-entry-partial");
        zuArray[1] = this.OD;
        ztArray[0] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray);
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Y Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OE = (EI)new EI("", String.valueOf(vector3d.y)).bT("replay-edit-popup-entry-partial");
        zuArray2[1] = this.OE;
        ztArray[1] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray2);
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Z Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OF = (EI)new EI("", String.valueOf(vector3d.z)).bT("replay-edit-popup-entry-partial");
        zuArray3[1] = this.OF;
        ztArray[2] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray3);
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(LC.b("Camera Yaw", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OG = (EI)new EI("", String.valueOf(agu2.aAc())).bT("replay-edit-popup-entry-partial");
        zuArray4[1] = this.OG;
        ztArray[3] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray4);
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = new Ah(LC.b("Camera Pitch", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OH = (EI)new EI("", String.valueOf(agu2.aAd())).bT("replay-edit-popup-entry-partial");
        zuArray5[1] = this.OH;
        ztArray[4] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray5);
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = new Ah(LC.b("Camera Roll", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OI = (EI)new EI("", String.valueOf(agu2.aAe())).bT("replay-edit-popup-entry-partial");
        zuArray6[1] = this.OI;
        ztArray[5] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray6);
        zu[] zuArray7 = new zu[2];
        zuArray7[0] = new Ah(LC.b("Dimension", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OO = (Dz)new Dz<XT>(XT.fromMinecraftId(n2), XT.values()).bT("replay-edit-popup-entry-partial");
        zuArray7[1] = this.OO;
        ztArray[6] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray7);
        zu[] zuArray8 = new zu[2];
        zuArray8[0] = new Ah(LC.b("Interpolation", new Object[0])).bT("replay-edit-popup-entry-text");
        this.OP = (Dz)new Dz<String>("Linear", new String[]{"Linear", "Cubic Spline", "Catmull-Rom Spline"}).bT("replay-edit-popup-entry-partial");
        zuArray8[1] = this.OP;
        ztArray[7] = (zt)((zt)new zt().bT("replay-edit-popup-entry")).d(zuArray8);
        collection.addAll(Arrays.asList(ztArray));
        return collection;
    }

    @Override
    public void save() {
        Vector3d vector3d = new Vector3d((Vector3dc)((ahD)this.value).d(agD.bdV).get());
        agu agu2 = new agu((Vector3fc)((ahD)this.value).d(agD.bdW).get());
        Integer n2 = ((ahD)this.value).d(agD.bdZ).orElse(0);
        try {
            vector3d.x = Double.parseDouble(this.OD.Eg().getText());
            vector3d.y = Double.parseDouble(this.OE.Eg().getText());
            vector3d.z = Double.parseDouble(this.OF.Eg().getText());
            agu2.cQ(Float.parseFloat(this.OG.Eg().getText()));
            agu2.setPitch(Float.parseFloat(this.OH.Eg().getText()));
            agu2.cR(Float.parseFloat(this.OI.Eg().getText()));
            n2 = ((XT)((Object)this.OO.getSelectedValue())).getId();
        }
        catch (Exception exception) {
            LOGGER.warn("Something went wrong trying to save a position keyframe!", (Throwable)exception);
        }
        ((ahD)this.value).b(agD.bdV, vector3d);
        ((ahD)this.value).b(agD.bdW, agu2);
        ((ahD)this.value).b(agD.bdZ, n2);
        aht aht2 = ((String)this.OP.getSelectedValue()).equalsIgnoreCase("Cubic Spline") ? new ahw() : (((String)this.OP.getSelectedValue()).equalsIgnoreCase("Catmull-Rom Spline") ? new ahv(0.5) : new ahz());
        aht2.f(agD.bdV);
        aht2.f(agD.bdW);
        ahG ahG2 = this.OL.a(this.OM, (ahD)this.value);
        if (ahG2 != null) {
            this.OL.a(ahG2, aht2);
        }
        super.save();
        this.OL.a(this.OM);
        this.OM.aAZ();
    }

    private String a(ahy ahy2) {
        if (ahy2 instanceof ahw) {
            return "Cubic Spline";
        }
        if (ahy2 instanceof ahv) {
            return "Catmull-Rom Spline";
        }
        return "Linear";
    }
}

