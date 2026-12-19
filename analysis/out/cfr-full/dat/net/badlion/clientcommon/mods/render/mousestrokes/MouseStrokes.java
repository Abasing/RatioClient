/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import java.util.ArrayList;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.b;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.mods.render.aY;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.dq;
import net.badlion.clientcommon.mods.render.mousestrokes.a;
import net.badlion.clientcommon.mods.render.mousestrokes.c;
import net.badlion.clientcommon.mods.render.mousestrokes.d;
import net.badlion.clientcommon.mods.render.mousestrokes.e;
import net.badlion.clientcommon.mods.render.mousestrokes.f;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBX(bpW="3.6")
public class MouseStrokes
extends aO<a> {
    @aBP
    private final MutableDouble sensitivity = new MutableDouble(7.0);
    @aBP
    private final aCN color = new aCN(-1);
    @aBP
    private final MutableDouble scale = new MutableDouble(4.0);
    @aBP
    private final MutableBoolean cps = new MutableBoolean(false);
    @aBP
    private final aCN cpsClickColor = new aCN(-2130706433);
    @aBP
    private final MutableBoolean middleDot = new MutableBoolean(true);
    @aBP
    private final aCN middleDotColor = new aCN(-65536);
    @aBP
    private dO graphicModeSettings = new dO();
    @aBP
    private DotType dotType = DotType.DOT;
    private transient net.badlion.a.f ckM = null;
    private final transient cx<MutableBoolean> Pk = new c(this);

    public MouseStrokes() {
        super(LC.cW("Mouse Strokes"), LC.cW("Display your mouse movement on screen"), false, Yv.PVP);
        this.iconDimension = new aU(128, 128);
    }

    @Override
    public void init() {
        if (this.childMods.isEmpty()) {
            this.addChild(new a(Type.TRACKER));
            this.addChild(new a(Type.LMB));
            this.addChild(new a(Type.RMB));
        }
        this.childMods.stream().filter(a2 -> a2.mz() == null).findAny().ifPresent(a2 -> {
            this.box = null;
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            net.badlion.a.f f2 = yl2.getBoxForName(this.getName());
            yl2.removeBox(f2);
            this.box = this.createDefaultBox();
            if (this.box != null) {
                this.box.setIdentifier(this.getName());
            }
        });
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.dotType = DotType.DOT;
        this.sensitivity.setValue(7.0);
        this.color.setColor(-1);
        this.color.d(aCN.a.STATIC);
        this.scale.setValue(4.0);
        this.cps.setValue(false);
        this.cpsClickColor.setColor(-2130706433);
        this.cpsClickColor.d(aCN.a.STATIC);
        this.middleDot.setValue(true);
        this.middleDotColor.setColor(-65536);
        this.middleDotColor.d(aCN.a.STATIC);
        this.graphicModeSettings = db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
        super.reset();
    }

    @Override
    public h createDefaultBox() {
        Object object;
        Object object2;
        ArrayList<i> arrayList = new ArrayList<i>();
        float f2 = this.cps.booleanValue() ? 120.0f : 90.0f;
        i i2 = new i(0.0f, 0.0f, 1.0f, 90.0f / f2);
        bF bF2 = (bF)this.childMods.get(0);
        i2.setIdentifier(bF2.getBoxId());
        bF2.g(i2);
        arrayList.add(i2);
        bF2.a(aY.LEFT);
        bF2.a(dq.TOP);
        if (this.cps.booleanValue()) {
            object2 = new i(0.0f, 91.0f / f2, 0.495f, 29.0f / f2);
            bF bF3 = (bF)this.childMods.get(1);
            ((i)object2).setIdentifier(bF3.getBoxId());
            bF3.g((net.badlion.a.f)object2);
            arrayList.add((i)object2);
            bF3.a(aY.LEFT);
            bF3.a(dq.TOP);
            i i3 = new i(0.505f, 91.0f / f2, 0.495f, 29.0f / f2);
            object = (bF)this.childMods.get(2);
            i3.setIdentifier(((bF)object).getBoxId());
            ((bF)object).g(i3);
            arrayList.add(i3);
            ((bF)object).a(aY.LEFT);
            ((bF)object).a(dq.TOP);
        }
        object2 = l.TOP_RIGHT;
        float f3 = 0.8430913f;
        float f4 = 0.0055555557f;
        if (this.ckM != null) {
            object2 = this.ckM.getQuadrant();
            f3 = this.ckM.getXPercentage();
            f4 = this.ckM.getYPercentage();
            this.ckM = null;
        }
        object = new h(arrayList, (l)((Object)object2), f3, f4, 130.0f, (int)f2, 1920, 1080);
        ((b)object).setIdentifier(this.getBoxId());
        ((h)object).setEditable(false);
        return object;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Mouse Buttons", new Object[0]), this.cps, this.Pk), new Zh(LC.b("Draw Middle Dot", new Object[0]), this.middleDot), db.eX() ? null : new Zh(LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp()), db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), db.eX() ? null : new Zh(LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new e(this)), new Ze<DotType>(LC.b("Dot Type", new Object[0]), this.dotType, DotType.values(), new f(this)), new Zl(LC.b("Sensitivity", new Object[0]), this.sensitivity, 1.0f, 30.0f, 0.1f), new Zl(LC.b("Scale", new Object[0]), this.scale, 1.0f, 8.0f, 0.1f), new Zl(LC.b("Border Width", new Object[0]), new d(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f), new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo(), mutableBoolean -> {
            for (a a2 : this.childMods) {
                a2.getGraphicModeSettings().jo().setValue(mutableBoolean.booleanValue());
            }
        }));
        yO2.a(YJ.COLOR).a(new Zs(LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoL(), new Zs(LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoL(), new Zj(LC.b("Dot", new Object[0]), this.color), new Zj(LC.b("Middle Dot", new Object[0]), this.middleDotColor), new Zj(LC.b("Text", new Object[0]), this.graphicModeSettings.ji()), new Zj(LC.b("Mouse Button Click", new Object[0]), this.cpsClickColor));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.color.awq();
            this.cpsClickColor.awq();
            this.middleDotColor.awq();
        }
        super.onEvent(event);
    }

    public DotType bku() {
        return this.dotType;
    }

    protected MutableDouble bkv() {
        return this.sensitivity;
    }

    protected aCN bkw() {
        return this.color;
    }

    protected float getScale() {
        return this.scale.floatValue();
    }

    protected boolean bkx() {
        return this.cps.booleanValue();
    }

    protected aCN bky() {
        return this.cpsClickColor;
    }

    protected boolean bkz() {
        return this.middleDot.booleanValue();
    }

    protected aCN bkA() {
        return this.middleDotColor;
    }

    protected dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    static /* synthetic */ net.badlion.a.f a(MouseStrokes mouseStrokes) {
        return mouseStrokes.box;
    }

    static /* synthetic */ net.badlion.a.f a(MouseStrokes mouseStrokes, net.badlion.a.f f2) {
        mouseStrokes.ckM = f2;
        return mouseStrokes.ckM;
    }

    static /* synthetic */ net.badlion.a.f b(MouseStrokes mouseStrokes, net.badlion.a.f f2) {
        mouseStrokes.box = f2;
        return mouseStrokes.box;
    }

    static /* synthetic */ net.badlion.a.f b(MouseStrokes mouseStrokes) {
        return mouseStrokes.box;
    }

    static /* synthetic */ DotType a(MouseStrokes mouseStrokes, DotType dotType) {
        mouseStrokes.dotType = dotType;
        return mouseStrokes.dotType;
    }

    static /* synthetic */ dO c(MouseStrokes mouseStrokes) {
        return mouseStrokes.graphicModeSettings;
    }

    @aBP
    public static enum DotType {
        DOT(LC.cW("Dot")),
        SNAKE(LC.cW("Snake"));

        String niceName;

        private DotType(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }
    }

    @aBP
    public static enum Type {
        TRACKER,
        LMB,
        RMB;

    }
}

