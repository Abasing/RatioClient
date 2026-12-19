/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Pa;
import net.badlion.a.UP;
import net.badlion.a.Wa;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aAv;
import net.badlion.a.aAz;
import net.badlion.a.aBN;
import net.badlion.a.abM;
import net.badlion.a.db;
import net.badlion.a.fo;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.bi;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.joml.Vector3f;
import org.joml.Vector3fc;

@aBN
public class abL
extends Ys {
    private final MutableBoolean transparentPixels = new MutableBoolean(true);
    private final MutableBoolean showOthers = new MutableBoolean(true);
    private final MutableFloat renderDistance = new MutableFloat(4.0f);
    private final MutableBoolean showHead = new MutableBoolean(true);
    private final MutableBoolean showBody = new MutableBoolean(true);
    private final MutableBoolean showLeftArm = new MutableBoolean(true);
    private final MutableBoolean showRightArm = new MutableBoolean(true);
    private final MutableBoolean showLeftLeg = new MutableBoolean(true);
    private final MutableBoolean showRightLeg = new MutableBoolean(true);
    private final MutableBoolean fancyCompiling = new MutableBoolean(false);

    public abL() {
        super(LC.cW("3D Skins"), LC.cW("Compiles second skin layers to 3D models."), false, Yv.VISUAL);
        this.iconDimension = new aU(200, 200);
        this.forceAddMod = true;
        this.addModCredits(new Yu(LC.cW("Original concept by tr7zw")).a(Yu.a.GITHUB, "https://github.com/tr7zw"));
    }

    @Override
    public void init() {
        this.registerEvent(a.WORLD_SWITCH);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Transparent Pixels", new Object[0]), LC.b("If transparent pixels of the overlay layer should be modeled as well", new Object[0]), this.transparentPixels), new Zh(LC.b("Show Others", new Object[0]), LC.b("If the 3D overlay should be rendered for other players", new Object[0]), this.showOthers), new Zh(LC.b("Fancy Compiling", new Object[0]), LC.b("Fast compiling only builds essential parts, while fancy replaces the entire skin overlay at the cost of reducing performance. ", new Object[0]), this.fancyCompiling, new abM(this)), new Zl(LC.b("Render Distance", new Object[0]), LC.b("Distance in chunks 3D overlays should be rendered from", new Object[0]), this.renderDistance, 0.5f, 16.0f, 0.1f));
        yO2.fg(LC.b("Parts", new Object[0])).a(new Zh(LC.b("Head", new Object[0]), this.showHead), new Zh(LC.b("Body", new Object[0]), this.showBody), new Zh(LC.b("Left Arm", new Object[0]), this.showLeftArm), new Zh(LC.b("Right Arm", new Object[0]), this.showRightArm), new Zh(LC.b("Left Leg", new Object[0]), this.showLeftLeg), new Zh(LC.b("Right Leg", new Object[0]), this.showRightLeg));
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.transparentPixels.setValue(true);
        this.showOthers.setValue(true);
        this.renderDistance.setValue(4.0f);
        this.showHead.setValue(true);
        this.showBody.setValue(true);
        this.showLeftArm.setValue(true);
        this.showRightArm.setValue(true);
        this.showLeftLeg.setValue(true);
        this.showRightLeg.setValue(true);
        this.fancyCompiling.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        aAv aAv2 = db.getInstance().fc();
        if (event.getEventType() == a.WORLD_SWITCH && ((fo)event).kw() == db.minecraft.UP()) {
            aAv2.invalidateAll();
        }
    }

    @Override
    public String getForceReason() {
        return LC.b("This mod is not compatible with Shaders!", new Object[0]);
    }

    public aAz asb() {
        if (this.fancyCompiling.booleanValue()) {
            return aAz.FANCY;
        }
        return aAz.FAST;
    }

    public boolean f(UP uP2) {
        Vector3f vector3f;
        UP uP3 = db.minecraft.UP();
        float f2 = this.renderDistance.floatValue() * 16.0f;
        Vector3f vector3f2 = bi.N((float)uP3.lO(), (float)uP3.lP(), (float)uP3.lQ());
        return vector3f2.distanceSquared((Vector3fc)(vector3f = bi.N((float)uP2.lO(), (float)uP2.lP(), (float)uP2.lQ()))) <= f2 * f2;
    }

    public static boolean b(Wa.a a2) {
        abL abL2 = db.getInstance().getActiveModProfile().getSkinsMod();
        switch (a2) {
            case BIPED_HEADWEAR: {
                return abL2.showHead.booleanValue();
            }
            case PLAYER_BODY_WEAR: {
                return abL2.showBody.booleanValue();
            }
            case PLAYER_LEFT_ARMWEAR: {
                return abL2.showLeftArm.booleanValue();
            }
            case PLAYER_RIGHT_ARMWEAR: {
                return abL2.showRightArm.booleanValue();
            }
            case PLAYER_LEFT_LEGWEAR: {
                return abL2.showLeftLeg.booleanValue();
            }
            case PLAYER_RIGHT_LEGWEAR: {
                return abL2.showRightLeg.booleanValue();
            }
        }
        return false;
    }

    public static boolean g(UP uP2) {
        abL abL2 = db.getInstance().getActiveModProfile().getSkinsMod();
        if (!abL2.isEnabled()) {
            return false;
        }
        Pa pa2 = db.jA;
        boolean bl2 = pa2 != null && pa2.ei();
        boolean bl3 = db.iV.isPresent() && db.iV.get().Wa();
        return !bl2 && !bl3 && !uP2.zM() && (abL2.showOthers.booleanValue() || uP2.equals(db.minecraft.UP())) && abL2.f(uP2) && db.getInstance().fa().G(uP2.WI()) == null;
    }

    public static boolean asc() {
        abL abL2 = db.getInstance().getActiveModProfile().getSkinsMod();
        return abL2.isEnabled() && abL2.asb() == aAz.FANCY;
    }
}

