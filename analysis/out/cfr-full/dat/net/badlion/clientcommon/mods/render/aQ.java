/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.collect.ImmutableList;
import java.io.File;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import net.badlion.a.Ae;
import net.badlion.a.Ay;
import net.badlion.a.CF;
import net.badlion.a.CI;
import net.badlion.a.Cs;
import net.badlion.a.Ct;
import net.badlion.a.Cu;
import net.badlion.a.Cx;
import net.badlion.a.Cz;
import net.badlion.a.Fr;
import net.badlion.a.II;
import net.badlion.a.IR;
import net.badlion.a.JV;
import net.badlion.a.Kp;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.WC;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xw;
import net.badlion.a.YJ;
import net.badlion.a.YM;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zn;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.nd;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;
import net.badlion.clientcommon.util.F;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ap;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.lwjgl.opengl.GL11;

public class aq
extends Ys {
    public static final int cbc = 16;
    public static final int cbd = 64;
    private static final Preset cbe = new Preset("blc/crosshair/crosshair1.png");
    private static final ImmutableList<Preset> cbf = ImmutableList.builder().add((Object)cbe).addAll(aq.bdY()).build();
    private static final long cbg = TimeUnit.SECONDS.toMillis(20L);
    @aBP
    private final MutableDouble widthS = new MutableDouble(5.0);
    @aBP
    public float width;
    @aBP
    private final MutableDouble heightS = new MutableDouble(5.0);
    @aBP
    public float height;
    @aBP
    private final MutableDouble gapS = new MutableDouble(0.0);
    @aBP
    public float gap;
    @aBP
    private final MutableDouble thicknessS = new MutableDouble(2.0);
    @aBP
    public float thickness;
    @aBP
    public final MutableDouble outlineThickness = new MutableDouble(1.0);
    @aBP
    public final MutableDouble dotSize = new MutableDouble(1.0);
    @aBP
    public final MutableDouble multiplier = new MutableDouble(1.0);
    @aBP
    private final az visibleHideGui = new az(true);
    @aBP
    private final az visibleDebugScreen = new az(true);
    @aBP
    private final az visibleSpectatorMode = new az(true);
    @aBP
    private final az visibleThirdPerson = new az(false);
    @aBP
    private final az highlightPlayer = new az(false);
    @aBP
    private final az highlightHostile = new az(false);
    @aBP
    private final az highlightPassive = new az(false);
    @aBP
    private final az dynamicBow = new az(false);
    @aBP
    private final az dynamicAttack = new az(false);
    @aBP
    public final az outline = new az(true);
    @aBP
    public final az dotOutline = new az(false);
    @aBP
    public final az dot = new az(false);
    @aBP
    public final az vanillaBlendering = new az(false);
    @aBP
    public aCN crosshairColor = new aCN(-15732736);
    @aBP
    private aCN playerColor = new aCN(-16777216);
    @aBP
    private aCN hostileColor = new aCN(-16777216);
    @aBP
    private aCN passiveColor = new aCN(-16777216);
    @aBP
    public aCN outlineColor = new aCN(-16777216);
    @aBP
    public aCN dotColor = new aCN(-16777216);
    @aBP
    private aCN shiftColor = new aCN(-261373, false);
    @aBP
    private final MutableDouble shiftThreshold = new MutableDouble(4.5);
    @aBP
    public b selected = b.CROSS;
    @aBP
    public a dotType = a.CIRCLE;
    @aBP
    public final MutableBoolean useGuiModScale = new MutableBoolean(false);
    @aBX(bpW="3.10")
    @aBP
    private net.badlion.clientcommon.mods.render.crosshair.a mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
    @aBX(bpW="3.10")
    @aBP
    private final aCN presetColor = new aCN(-1);
    @aBX(bpW="3.10")
    @aBP
    private Preset preset = cbe;
    @aBP
    private final List<Preset> savedPresets = new ArrayList<Preset>();
    @aBP
    private final Set<Preset> favourites = new HashSet<Preset>();
    @aBP
    private final Set<Preset> favouritesSaved = new HashSet<Preset>();
    @aBX(bpW="3.10")
    @aBP
    private net.badlion.clientcommon.mods.render.crosshair.b scale = net.badlion.clientcommon.mods.render.crosshair.b.AUTO;
    @aBX(bpW="3.10")
    @aBP
    private final MutableDouble bonusScale = new MutableDouble(0.0);
    @aBX(bpW="3.10")
    @aBP
    private final MutableBoolean presetVanillaBlending = new MutableBoolean(false);
    @aBX(bpW="4.0")
    @aBP
    private String currentCanvasCrosshair;
    @aBX(bpW="4.0")
    @aBP
    private int canvasSize = 16;
    @aBX(bpW="4.0")
    @aBP
    private aCN pencilColor = new aCN(-1);
    @aBX(bpW="4.0")
    @aBP
    private Cs.a mirrorType = Cs.a.NONE;
    private transient Ct aaN;
    private transient Ct.a cbh;
    @aBP
    private boolean migratedBlending = false;
    private transient aCN caB;
    private final transient aCN cbi = new aCN(-1, false);
    private transient long cbj = -1L;
    public transient boolean cbk = false;

    private static List<Preset> bdY() {
        ArrayList<Preset> arrayList = new ArrayList<Preset>();
        int n2 = 2;
        while (aq.class.getResource("/assets/minecraft/blc/crosshair/crosshair" + n2 + ".png") != null) {
            arrayList.add(new Preset("blc/crosshair/crosshair" + n2 + ".png"));
            ++n2;
        }
        return arrayList;
    }

    public aq() {
        super(LC.cW("Crosshair"), LC.cW("Customize your in-game crosshair"), false, Yv.POPULAR, Yv.PVP);
        this.iconDimension = new aU(76, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931700-Crosshair-Mod");
        this.names.addAll(Arrays.asList("Reticle", "+", "Aim"));
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        if (this.selected == null) {
            this.selected = b.CROSS;
        }
        if (this.mode == null) {
            this.mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
        }
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
        this.width = this.widthS.floatValue();
        this.height = this.heightS.floatValue();
        this.gap = this.gapS.floatValue();
        this.thickness = this.thicknessS.floatValue();
        if (!this.migratedBlending) {
            this.migratedBlending = true;
            this.presetColor.setEnabled(!this.presetVanillaBlending.booleanValue());
            this.crosshairColor.setEnabled(!this.vanillaBlendering.booleanValue());
        }
        az az2 = db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5();
        if (this.visibleThirdPerson.getValue() != az2.getValue()) {
            az2.setValue(this.visibleThirdPerson.getValue());
        }
        this.aaN = new Ct(this);
        this.aaN.CV();
        if (this.currentCanvasCrosshair != null) {
            this.cbh = this.aaN.CZ().get(this.currentCanvasCrosshair);
        }
        if (this.cbh == null) {
            this.currentCanvasCrosshair = null;
        }
    }

    @Override
    public void reset() {
        this.crosshairColor = new aCN(-16711936);
        this.playerColor = new aCN(-16777216);
        this.hostileColor = new aCN(-16777216);
        this.passiveColor = new aCN(-16777216);
        this.outlineColor = new aCN(-16777216);
        this.dotColor = new aCN(-16777216);
        this.shiftColor = new aCN(-261373, false);
        this.selected = b.CROSS;
        this.visibleDebugScreen.setValue(true);
        this.visibleSpectatorMode.setValue(true);
        this.visibleThirdPerson.setValue(false);
        db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(false);
        this.highlightPlayer.setValue(false);
        this.highlightHostile.setValue(false);
        this.highlightPassive.setValue(false);
        this.dynamicBow.setValue(false);
        this.dynamicAttack.setValue(false);
        this.outline.setValue(true);
        this.dotOutline.setValue(false);
        this.dot.setValue(false);
        this.vanillaBlendering.setValue(false);
        this.dotType = a.CIRCLE;
        this.dotSize.setValue(1.0);
        this.width = 5.0f;
        this.widthS.setValue(5.0);
        this.height = 5.0f;
        this.heightS.setValue(5.0);
        this.gap = 0.0f;
        this.gapS.setValue(0.0);
        this.thickness = 2.0f;
        this.thicknessS.setValue(2.0);
        this.outlineThickness.setValue(1.0);
        this.multiplier.setValue(1.0);
        this.shiftThreshold.setValue(4.5);
        this.useGuiModScale.setValue(false);
        this.mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
        this.presetColor.setEnabled(true);
        this.presetColor.setColor(-1);
        this.presetColor.d(aCN.a.STATIC);
        this.preset = cbe;
        this.scale = net.badlion.clientcommon.mods.render.crosshair.b.AUTO;
        this.bonusScale.setValue(0.0);
        this.favourites.clear();
        this.favouritesSaved.clear();
        this.savedPresets.clear();
        this.presetVanillaBlending.setValue(false);
        this.cbj = -1L;
        this.visibleHideGui.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        if (this.mode.isPreset()) {
            return this.cfr_renamed_0(f2);
        }
        switch (this.mode) {
            case CUSTOM: {
                return this.dp(f2);
            }
            case PRESET: {
                return this.cfr_renamed_0(f2);
            }
            case CANVAS: {
                return this.dn(f2);
            }
        }
        throw new UnsupportedOperationException("Unsupported mode " + (Object)((Object)this.mode));
    }

    private void a(float f2, YQ yQ2) {
        yQ2.b(LC.b("Mode", new Object[0]), new Cx(f2, this.mode, a2 -> {
            this.mode = a2;
            this.refreshSettingsPage();
        }));
    }

    public Map<String, Map<zu<?>, String>> dn(float f2) {
        boolean bl2;
        Object object;
        YO yO2 = new YO(this, f2);
        this.a(f2, yO2.a(YJ.NONE));
        YQ yQ2 = yO2.a(YJ.NONE);
        int[] nArray = null;
        if (this.cbh != null) {
            this.canvasSize = this.cbh.getWidth();
            object = this.cbh.Db();
            nArray = new int[((int[])object).length];
            System.arraycopy(object, 0, nArray, 0, ((int[])object).length);
        }
        object = (Cs)new Cs(this.canvasSize, this.canvasSize, nArray, this.pencilColor, this.aaN, this::bel, this).R(18.0f);
        Cz cz2 = new Cz(() -> this.c((Cs)object));
        ((zu)object).d(cz2);
        yQ2.K((zu<?>)object);
        float f3 = f2;
        float f4 = -32.0f;
        boolean bl3 = bl2 = db.getInstance().fu().hl() != nd.CENTER;
        if (bl2) {
            f3 += 295.0f;
            f4 = -24.0f;
        }
        Fr fr2 = new Fr(f3 - 295.0f);
        fr2.d(new zu[]{(zu)new Ze<Integer>(LC.b("Canvas size", new Object[0]), Integer.valueOf(this.canvasSize), this.bdZ(), arg_0 -> this.a((Cs)object, arg_0), n2 -> n2 + "x").a(this, f3 - 295.0f).getValue(), (zu)new Ze<Cs.a>(LC.b("Mirror", new Object[0]), this.mirrorType, Cs.a.VALUES, a2 -> {
            this.mirrorType = a2;
        }, Cs.a::getNameName).a(this, f3 - 295.0f).getValue(), (zu)new Zj(LC.b("Pencil Color", new Object[0]), this.pencilColor).aoK().a(this, f3 - 295.0f).getValue(), ((zt)((zt)((zt)((zt)new zt().R(8.0f)).a(new Kp(f3 - 295.0f + f4), new Kp(40.0f))).a(new JV(zw.b.ROW, zw.c.FLEX_END))).Bb()).d(new zu[]{nArray != null ? ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d((zu)((Ae)new Ae(gP.vt).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b("New", new Object[0]), new String[0]))).f(() -> this.b((Cs)object)) : null, ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d((zu)((Ae)new Ae(gP.vJ).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b("Save", new Object[0]), new String[0]))).f(() -> this.a((Cs)object)), nArray != null ? ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d((zu)((Ae)new Ae(gP.vk).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b("Delete", new Object[0]), new String[0]))).f(() -> {
            this.aaN.a(this.cbh);
            this.bec();
        }) : null, ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d((zu)((Ae)new Ae(gP.vd).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b("Open Folder", new Object[0]), new String[0]))).f(() -> {
            File file = this.aaN.CY();
            if (file != null) {
                db.minecraft.k(file);
            }
        })})});
        yQ2.K(fr2);
        Map<String, Ct.a> map = this.aaN.CZ();
        if (!map.isEmpty()) {
            YQ yQ3 = yO2.fg(LC.cW("Saved Crosshairs"));
            zt zt2 = (zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_START))).h(f2 - 20.0f, 1.0f, f2, Float.MAX_VALUE);
            yQ3.K(zt2);
            for (Ct.a a3 : map.values()) {
                zt2.y((zu<?>)((Ay)((Ay)((Ay)new Ay().y((zu)((Ae)new Ae(a3.getKey()).p(64.0f, 64.0f)).m(4.0f, 4.0f))).p(72.0f, 72.0f)).i(8.0f, 2.0f, 8.0f, 8.0f)).f(() -> this.a(a3, (Cs)object)));
            }
        }
        return yO2.r(this);
    }

    private Integer[] bdZ() {
        int n2 = (int)(1.0 + XG.log2(64.0) - XG.log2(16.0));
        Integer[] integerArray = new Integer[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            integerArray[i2] = (int)Math.pow(2.0, (double)i2 + XG.log2(16.0));
        }
        return integerArray;
    }

    public Map<String, Map<zu<?>, String>> cfr_renamed_0(float f2) {
        YO yO2 = new YO(this, f2);
        this.a(f2, yO2.a(YJ.NONE));
        if (db.eX()) {
            yO2.a(YJ.NONE).K(new Cu(false, false));
        }
        if (this.preset != null && this.preset.getSnapshot() == null) {
            yO2.a(YJ.GENERAL).a(new Zj(LC.b("Color", new Object[0]), this.presetColor).aoK().a(new MutableBoolean(this.presetColor.isEnabled()), (Boolean bl2) -> this.presetVanillaBlending.setValue(!this.presetColor.isEnabled())), new Zn(LC.b("Scale", new Object[0]), LC.b("Use slider for extra scaling", new Object[0]), this.bonusScale, -0.5f, 0.5f, 0.01f).a(this.scale).N((net.badlion.clientcommon.mods.render.crosshair.b b2) -> {
                this.scale = b2;
            }));
        }
        yO2.fg(LC.cW("Presets")).b(LC.b("Presets", new Object[0]), new CF(this, f2, this.favourites, (List<Preset>)cbf, preset -> {
            this.preset = preset;
        }));
        if (!this.savedPresets.isEmpty()) {
            yO2.fg(LC.cW("Saved Presets")).K(new CF(this, f2, this.favouritesSaved, this.savedPresets, preset -> {
                this.preset = preset;
            }));
        }
        return yO2.r(this);
    }

    public Map<String, Map<zu<?>, String>> dp(float f3) {
        YO yO2 = new YO(this, f3);
        this.a(f3, yO2.a(YJ.NONE));
        YQ yQ2 = yO2.a(db.eX() ? YJ.NONE : YJ.GENERAL);
        boolean bl3 = db.eX();
        if (bl3) {
            yQ2.K(new Cu(true, true));
        }
        YQ yQ3 = yO2.a(YJ.ADVANCED);
        yQ2.a(bl3 ? null : new Zh(LC.b("Gui Mod Crosshair Scale", new Object[0]), this.useGuiModScale), bl3 ? null : new Zh(LC.b("Crosshair Dot Outline", new Object[0]), this.dotOutline), new Ze<b>(LC.b("Crosshair Type", new Object[0]), this.selected, b.values(), b2 -> {
            this.selected = b2;
        }), bl3 ? null : new Ze<a>(LC.b("Dot Type", new Object[0]), this.dotType, a.values(), a2 -> {
            this.dotType = a2;
        }), new Zl(LC.b("Width", new Object[0]), (iq2, f2) -> {
            this.width = f2;
            this.widthS.setValue((double)f2);
        }, this.widthS.floatValue(), 1.0f, 40.0f, 1.0f), new Zl(LC.b("Height", new Object[0]), (iq2, f2) -> {
            this.height = f2;
            this.heightS.setValue((double)f2);
        }, this.heightS.floatValue(), 1.0f, 40.0f, 1.0f), new Zl(LC.b("Gap", new Object[0]), (iq2, f2) -> {
            this.gap = f2;
            this.gapS.setValue((double)f2);
        }, this.gapS.floatValue(), 0.0f, 40.0f, 1.0f), new Zl(LC.b("Thickness", new Object[0]), (iq2, f2) -> {
            this.thickness = f2;
            this.thicknessS.setValue((double)f2);
        }, this.thicknessS.floatValue(), 1.0f, 10.0f, 1.0f));
        if (!bl3) {
            yQ2.a(new YN[]{new Zl(LC.b("Dot Size", new Object[0]), this.dotSize, 1.0f, 10.0f, 1.0f)});
            yO2.a(YJ.COLOR).a(new Zj(LC.b("Crosshair", new Object[0]), this.crosshairColor).aoK().a(new MutableBoolean(this.crosshairColor.isEnabled()), (Boolean bl2) -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())), new Zs(LC.b("Outline", new Object[0]), this.outlineColor, this.outline).aoK(), new Zs(LC.b("Dot", new Object[0]), this.dotColor, this.dot).aoK());
        }
        if (bl3) {
            yQ2.a(new Zj(LC.b("Color", new Object[0]), this.crosshairColor).aoK().a(new MutableBoolean(this.crosshairColor.isEnabled()), (Boolean bl2) -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())), new Zs(LC.b("Outline", new Object[0]), this.outlineColor).aoK().a(this.outline, (Boolean bl2) -> this.refreshSettingsPage()), !this.outlineColor.isEnabled() ? null : new Zl(LC.b("Outline Size", new Object[0]), this.outlineThickness, 1.0f, 10.0f, 1.0f), new Zs(LC.b("Dot", new Object[0]), this.dotColor).aoK().a(this.dot, (Boolean bl2) -> this.refreshSettingsPage()), !this.dotColor.isEnabled() ? null : new Zl(LC.b("Dot Size", new Object[0]), this.dotSize, 1.0f, 10.0f, 1.0f));
            nd nd2 = db.getInstance().fu().hl();
            float f4 = nd2 != nd.CENTER ? f3 : f3 / 2.0f - 36.0f;
            Fr fr2 = new Fr(f4);
            Iterator<YM> iterator = yQ2.getElements().iterator();
            while (iterator.hasNext()) {
                YM yM2 = iterator.next();
                if (!(yM2 instanceof YN)) continue;
                iterator.remove();
                zu zu2 = (zu)yM2.a(this, f4).getValue();
                fr2.G(zu2);
            }
            yQ2.K(fr2);
        }
        yQ3.a(!bl3 ? null : new Ze<a>(LC.b("Dot Type", new Object[0]), this.dotType, a.values(), a2 -> {
            this.dotType = a2;
        }), !bl3 ? null : new Zh(LC.b("Gui Mod Crosshair Scale", new Object[0]), this.useGuiModScale), !bl3 ? null : new Zh(LC.b("Crosshair Dot Outline", new Object[0]), this.dotOutline), new Zh(LC.b("Show in Third Person", new Object[0]), this.visibleThirdPerson, mutableBoolean -> db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(mutableBoolean.getValue())), new Zh(LC.b("Highlight Hostile Mobs", new Object[0]), this.highlightHostile), new Zh(LC.b("Highlight Passive Mobs", new Object[0]), this.highlightPassive), new Zh(LC.b("Highlight Players", new Object[0]), this.highlightPlayer), new Zh(LC.b("Visible in Debug Screen", new Object[0]), this.visibleDebugScreen), new Zh(LC.b("Visible in Spectator Mode", new Object[0]), this.visibleSpectatorMode), new Zh(LC.b("Visible in Hide GUI", new Object[0]), this.visibleHideGui), new Zh(LC.b("Dynamic Bow Animation", new Object[0]), this.dynamicBow), new Zh(LC.b("Dynamic Attack Animation", new Object[0]), this.dynamicAttack), bl3 ? null : new Zh(LC.b("Vanilla Blending", new Object[0]), LC.b("Makes the crosshair color change depending on what you are looking at.", new Object[0]), this.vanillaBlendering), new Zs(LC.b("Health Color Shift", new Object[0]), this.shiftColor).aoK(), new Zj(LC.b("Player Color", new Object[0]), this.playerColor).aoK(), new Zj(LC.b("Hostile Color", new Object[0]), this.hostileColor).aoK(), new Zj(LC.b("Passive Color", new Object[0]), this.passiveColor).aoK(), bl3 ? null : new Zl(LC.b("Outline Thickness", new Object[0]), this.outlineThickness, 1.0f, 10.0f, 1.0f), new Zl(LC.b("Size Multiplier", new Object[0]), this.multiplier, 1.0f, 4.0f, 1.0f), new Zl(LC.b("Health Color Shift Threshold", new Object[0]), this.shiftThreshold, 0.5f, 9.5f, 1.0f));
        this.crosshairColor.init();
        this.playerColor.init();
        this.hostileColor.init();
        this.passiveColor.init();
        this.outlineColor.init();
        this.dotColor.init();
        this.shiftColor.init();
        return yO2.r(this);
    }

    public void bea() {
        qk qk2 = new qk(LC.b("Save to Presets", new Object[0]), LC.b("Are you sure you want to save this crosshair to Presets?", new Object[0]), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), bl2 -> {
            if (bl2.booleanValue()) {
                long l2 = System.currentTimeMillis() - this.cbj;
                if (l2 < cbg) {
                    l2 = (long)Math.ceil((double)(cbg - l2) / 1000.0);
                    db.getInstance().fJ().a(new aHI().lM(LC.b("Crosshair", new Object[0])).lN(LC.b("Please wait {0} seconds before saving another crosshair to Presets", l2)).a(aHH.a.ERROR).byS());
                    return;
                }
                PresetSnapshot presetSnapshot = new PresetSnapshot(this.selected, this.dotType, this.widthS.floatValue(), this.heightS.floatValue(), this.gapS.floatValue(), this.thicknessS.floatValue(), this.outlineThickness.floatValue(), this.dotSize.floatValue(), this.multiplier.floatValue(), this.outline.booleanValue(), this.dot.booleanValue(), this.dotOutline.booleanValue(), this.useGuiModScale.booleanValue(), this.crosshairColor.brk(), this.outlineColor.brk(), this.dotColor.brk());
                Preset preset = new Preset(String.valueOf(presetSnapshot.hashCode()), presetSnapshot);
                if (this.savedPresets.contains(preset)) {
                    db.getInstance().fJ().a(new aHI().lM(LC.b("Crosshair", new Object[0])).lN(LC.b("You already have that crosshair saved in Presets!", new Object[0])).a(aHH.a.ERROR).byS());
                    return;
                }
                this.savedPresets.add(preset);
                this.cbj = System.currentTimeMillis();
            }
        });
        db.getInstance().fI().a((yM)qk2, true);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            if (this.isEnabled()) {
                if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && db.minecraft.getGameSettings().ahf() > 0) {
                    return;
                }
                this.a(false, false, null);
                db.iW.ci(1.0f);
            }
        } else if (event instanceof fT) {
            this.crosshairColor.awq();
            if (this.shiftColor.isEnabled()) {
                this.shiftColor.awq();
            }
            this.playerColor.awq();
            this.hostileColor.awq();
            this.passiveColor.awq();
            this.outlineColor.awq();
            this.dotColor.awq();
            this.presetColor.awq();
            for (Preset preset : this.savedPresets) {
                if (preset.getSnapshot() == null) continue;
                preset.getSnapshot().tickColors();
            }
        }
        super.onEvent(event);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(boolean bl2, boolean bl3, PresetSnapshot presetSnapshot) {
        boolean bl4;
        if (this.mode == net.badlion.clientcommon.mods.render.crosshair.a.CANVAS && this.currentCanvasCrosshair != null) {
            this.beb();
            return;
        }
        boolean bl5 = bl4 = this.mode.isPreset() && this.preset != null;
        if (bl4 && presetSnapshot == null && this.preset.getSnapshot() == null) {
            this.gm(bl2 && !bl3);
            return;
        }
        PresetSnapshot presetSnapshot2 = presetSnapshot != null ? presetSnapshot : (bl4 ? this.preset.getSnapshot() : null);
        boolean bl6 = this.vanillaBlendering.booleanValue();
        if (presetSnapshot2 != null) {
            presetSnapshot2.apply(this);
            if (bl2 && bl3) {
                this.thickness /= 2.0f;
                this.thickness = Math.max(2.0f, this.thickness);
                this.outlineThickness.setValue((double)(this.outlineThickness.floatValue() / 2.0f));
                this.vanillaBlendering.setValue(false);
            } else {
                this.vanillaBlendering.setValue(this.presetVanillaBlending.booleanValue());
            }
        }
        double d2 = this.multiplier.doubleValue();
        try {
            if (bl2 && !bl3) {
                this.multiplier.setValue(1.0);
            }
            this.gl(bl2);
        }
        finally {
            this.multiplier.setValue(d2);
            if (presetSnapshot2 != null) {
                presetSnapshot2.restore(this);
                this.vanillaBlendering.setValue(bl6);
            }
        }
    }

    public void gl(boolean bl2) {
        boolean bl3;
        boolean bl4;
        aaW aaW2;
        cb cb2 = new cb();
        float f2 = this.multiplier.floatValue();
        if (db.getInstance().fr().is1_17AndUp()) {
            f2 /= (float)cb2.getScaleFactor();
        }
        if (this.useGuiModScale.booleanValue() && (aaW2 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod()).isEnabled()) {
            f2 *= (float)F.ig(aaW2.aqg());
            if (aaW2.aqh() != 0.0) {
                f2 = (float)((double)f2 + (double)f2 * aaW2.aqh());
            }
        }
        float f3 = (float)db.minecraft.UH() / 2.0f;
        float f4 = (float)db.minecraft.UI() / 2.0f;
        if (this.thickness % 2.0f != 0.0f) {
            if (f3 % 2.0f == 0.0f) {
                f3 += 1.0f;
            }
            if (f4 % 2.0f == 0.0f) {
                f4 -= 1.0f;
            }
        }
        if (bl2) {
            f3 = 0.0f;
            f4 = 0.0f;
            f2 = 1.0f;
        }
        db.iW.aes();
        boolean bl5 = bl4 = db.minecraft.getGameSettings().ahf() > 0;
        if (this.vanillaBlendering.isTrue() && (!bl4 || this.visibleThirdPerson.getValue().booleanValue())) {
            db.iW.adZ();
            db.iW.o(775, 769, 1, 0);
        }
        boolean bl6 = bl3 = this.isEnabled() && (bl4 && this.visibleThirdPerson.getValue() != false || !bl4 && (!db.minecraft.getGameSettings().isHideGUI() || this.visibleHideGui.getValue() != false));
        if (bl2 || bl3) {
            float f5;
            Object object;
            Object object2;
            float f6 = 1.0f / (float)cb.bCT();
            if (!bl2 && !db.getInstance().fr().is1_17AndUp()) {
                aF.glPushMatrix();
                aF.identity();
                aF.glScaled(f6, f6, 1.0);
                aF.glTranslatef(0.0f, 0.0f, -2000.0f);
            } else if (bl2) {
                aF.glPushMatrix();
            }
            if (!bl2 && db.minecraft.getGameSettings().isHideGUI()) {
                object2 = ap.bBm();
                GL11.glClear((int)256);
                aF.matrixMode(5889);
                aF.identity();
                aF.glOrtho(0.0f, (float)object2[0], (float)object2[1], 0.0f, 1000.0f, 3000.0f);
                aF.matrixMode(5888);
                aF.identity();
                db.iW.s(0.0f, 0.0f, -2000.0f);
            }
            this.caB = this.shiftColor.isEnabled() && this.gameInstance.UP().Xs() < this.shiftThreshold.floatValue() * 2.0f ? this.shiftColor : this.crosshairColor;
            object2 = this.caB.Ay();
            float f7 = this.gap;
            Xw xw2 = db.minecraft.UU();
            if (!bl2 && xw2 != null && xw2.ajU() == Xw.a.ENTITY) {
                object = xw2.ajV();
                if (object.Wz() && this.highlightPlayer.getValue().booleanValue() && !object.zM()) {
                    object2 = this.playerColor.Ay();
                } else if (object.WA()) {
                    if (this.highlightHostile.getValue().booleanValue() && object.WC() && !object.zM()) {
                        object2 = this.hostileColor.Ay();
                    } else if (this.highlightPassive.getValue().booleanValue() && !object.zM()) {
                        object2 = this.passiveColor.Ay();
                    }
                }
            }
            if (!bl2) {
                float f8;
                if (!db.minecraft.UP().YD().isEmpty() && this.dynamicBow.getValue().booleanValue() && db.minecraft.UP().YD().kC().aaa() && db.minecraft.UP().YH() > 0) {
                    object = db.minecraft.UP().YD();
                    f5 = db.minecraft.UP().YH();
                    if (!db.getInstance().fr().is1_14AndUp()) {
                        f5 = (float)object.kC().a((Vg)object, db.minecraft.UP()) - f5;
                    }
                    if ((f5 /= 20.0f) > 1.0f) {
                        f5 = 1.0f;
                    }
                    f7 = this.gap + (float)((int)((1.0f - f5) * (this.gap + 5.0f) * 2.0f));
                } else if (this.dynamicAttack.getValue().booleanValue() && (f8 = db.minecraft.UP().cf(db.minecraft.UR().ake())) != 0.0f) {
                    f7 = this.gap + (float)((int)((1.0f - f8) * (this.gap + 5.0f) * 2.0f));
                }
            }
            if (bl2 || !db.minecraft.getGameSettings().ahg() || db.minecraft.getGameSettings().ahg() && this.visibleDebugScreen.getValue().booleanValue()) {
                if (!bl2 && db.getInstance().fr().is1_17AndUp()) {
                    f3 = (float)cb2.bCO() / 2.0f;
                    f4 = (float)cb2.bCP() / 2.0f;
                }
                if (this.dot.getValue().booleanValue() && this.selected != b.DOT && this.selected != b.CIRCLE_DOT) {
                    U u2 = this.dotColor.Ay();
                    if (this.vanillaBlendering.isTrue()) {
                        u2 = W.ij(-1);
                        db.iW.adZ();
                        db.iW.o(775, 769, 1, 0);
                    }
                    f5 = f2 * this.dotSize.floatValue();
                    float f9 = f3 - f5 / 2.0f;
                    float f10 = f4 - f5 / 2.0f;
                    float f11 = f3 + f5 / 2.0f;
                    float f12 = f4 + f5 / 2.0f;
                    if (this.dotType == a.SQUARE) {
                        if (this.dotOutline.booleanValue()) {
                            ap.e(f9 - this.outlineThickness.floatValue(), f10 - this.outlineThickness.floatValue(), f11 + this.outlineThickness.floatValue(), f12 + this.outlineThickness.floatValue(), this.outlineColor.Ay(), this.vanillaBlendering.isTrue());
                        }
                        ap.e(f9, f10, f11, f12, u2, this.vanillaBlendering.isTrue());
                    } else {
                        db.iW.adZ();
                        if (bl2) {
                            f5 *= this.multiplier.floatValue();
                        }
                        if (db.getInstance().fr().is1_17AndUp()) {
                            float f13;
                            float f14;
                            int n2;
                            float f15 = f9 + (f11 - f9) / 2.0f;
                            float f16 = f10 + (f12 - f10) / 2.0f;
                            if (!bl2 && this.thickness % 2.0f != 0.0f && this.multiplier.intValue() == 1) {
                                f15 -= 0.25f * f2;
                                f16 += 0.25f * f2;
                            }
                            int n3 = 30;
                            if (this.dotOutline.booleanValue()) {
                                db.ja.a(6, Wf.a.POSITION_COLOR);
                                db.ja.A(f15, f4, -1.0).p(this.outlineColor.Ay().getRed(), this.outlineColor.Ay().getGreen(), this.outlineColor.Ay().getBlue(), this.outlineColor.Ay().getAlpha()).endVertex();
                                for (n2 = 0; n2 <= n3; ++n2) {
                                    f14 = (float)((double)f15 + (double)((f5 + this.outlineThickness.floatValue() * 2.0f) / 2.0f) * XG.sin((double)(n2 * 2) * Math.PI / (double)n3));
                                    f13 = (float)((double)f16 + (double)((f5 + this.outlineThickness.floatValue() * 2.0f) / 2.0f) * XG.cos((double)(n2 * 2) * Math.PI / (double)n3));
                                    db.ja.A(f14, f13, -1.0).p(this.outlineColor.Ay().getRed(), this.outlineColor.Ay().getGreen(), this.outlineColor.Ay().getBlue(), this.outlineColor.Ay().getAlpha()).endVertex();
                                }
                                db.ja.RH();
                            }
                            db.ja.a(6, Wf.a.POSITION_COLOR);
                            db.ja.A(f15, f4, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                            for (n2 = 0; n2 <= n3; ++n2) {
                                f14 = (float)((double)f15 + (double)(f5 / 2.0f) * XG.sin((double)(n2 * 2) * Math.PI / (double)n3));
                                f13 = (float)((double)f16 + (double)(f5 / 2.0f) * XG.cos((double)(n2 * 2) * Math.PI / (double)n3));
                                db.ja.A(f14, f13, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                            }
                            db.ja.RH();
                        } else {
                            float f17 = 0.0f;
                            if (!bl2 && this.thickness % 2.0f != 0.0f) {
                                f17 = -0.5f / f2;
                            }
                            float[] fArray = new float[]{f9 + (f11 - f9) / 2.0f + f17, f10 + (f12 - f10) / 2.0f};
                            if (this.dotOutline.booleanValue()) {
                                ap.b(fArray, f5 + this.outlineThickness.floatValue() * 3.14f, this.outlineColor.Ay(), false, this.vanillaBlendering.isTrue());
                            }
                            ap.b(fArray, f5, u2, false, this.vanillaBlendering.isTrue());
                        }
                    }
                }
                switch (this.selected) {
                    case CIRCLE: {
                        this.b(f3, f4, f2, f7, (U)object2, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case SQUARE: {
                        this.c(f3, f4, f2, f7, (U)object2, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case ARROW: {
                        this.d(f3, f4, f2, f7, (U)object2, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case CROSS: {
                        this.a(f3, f4, f2, f7, (U)object2, false, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case X: {
                        this.a(f3, f4, f2, f7, (U)object2, true, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case DOT: {
                        this.a(f3, f4, f2, (U)object2, this.vanillaBlendering.isTrue(), false);
                        break;
                    }
                    case CIRCLE_DOT: {
                        this.a(f3, f4, f2, (U)object2, this.vanillaBlendering.isTrue(), true);
                        break;
                    }
                    case TRIANGLE: {
                        this.a(f3, f4, f2, f7, (U)object2, this.vanillaBlendering.isTrue());
                    }
                }
            }
            if (bl2 || !db.getInstance().fr().is1_17AndUp()) {
                aF.glPopMatrix();
            }
        }
        if (this.vanillaBlendering.isTrue()) {
            db.iW.aea();
        }
        db.iW.aet();
    }

    private void a(float f2, float f3, float f4, float f5, U u2, boolean bl2) {
        U u3 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u2 = W.ij(-1);
            u3 = W.ij(-1);
        }
        FloatBuffer floatBuffer = db.je.createDirectFloatBuffer(16);
        db.iW.g(2850, floatBuffer);
        int n2 = (int)floatBuffer.get(1);
        float f6 = this.width * f4;
        float f7 = this.height * f4;
        float f8 = Math.min((float)n2, this.thickness * f4 * 2.0f);
        float f9 = Math.min((float)n2, this.outlineThickness.floatValue() * f4 * 2.0f);
        float f10 = (f5 *= f4) / 2.0f + f6 / 2.0f;
        float f11 = f5 + f7;
        float f12 = (float)Math.atan(f11 / f10);
        float f13 = (float)Math.cos(f12 / 2.0f) * f8 / 2.0f;
        float f14 = (float)Math.cos(f12 / 2.0f) * f9 / 2.0f;
        float f15 = f13 + f14;
        float f16 = f8 / 2.0f + f9 / 2.0f;
        float f17 = f8 / 4.0f + f9 / 4.0f;
        float[] fArray = new float[]{f2, f3 - f5 - f7 / 2.0f, f2 - f5 - f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 - f5 - f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 + f5 + f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 + f5 + f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2, f3 - f5 - f7 / 2.0f};
        if (this.bee()) {
            ap.b(fArray, f8, this.caB);
        } else {
            ap.a(fArray, f8, u2, true, bl2);
        }
        if (f8 - 1.0f > 0.0f && !this.bee()) {
            ap.b(new float[]{f2, f3 - f5 - f7 / 2.0f, f2 - f5 - f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 + f5 + f6 / 2.0f, f3 + f5 + f7 / 2.0f}, f8 - 1.0f, u2, true, bl2);
        }
        if (this.outline.getValue().booleanValue()) {
            ap.a(new float[]{f2 - f5 - f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f + f17, f2 + f5 + f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f + f17, f2 + f5 + f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f + f17, f2, f3 - f5 - f7 / 2.0f - f16, f2 - f5 - f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f + f17, f2, f3 - f5 - f7 / 2.0f - f16}, f9, u3, true, bl2);
            ap.a(new float[]{f2 - f5 - f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f - f17, f2 + f5 + f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f - f17, f2 + f5 + f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f - f17, f2, f3 - f5 - f7 / 2.0f + f16, f2 - f5 - f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f - f17, f2, f3 - f5 - f7 / 2.0f + f16}, f9, u3, true, bl2);
            if (f9 - 1.0f > 0.0f) {
                ap.b(new float[]{f2 - f5 - f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f + f17, f2 + f5 + f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f + f17, f2, f3 - f5 - f7 / 2.0f - f16}, f9 - 1.0f, u3, true, bl2);
                ap.b(new float[]{f2 - f5 - f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f - f17, f2 + f5 + f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f - f17, f2, f3 - f5 - f7 / 2.0f + f16}, f9 - 1.0f, u3, true, bl2);
            }
        }
    }

    private void a(float f2, float f3, float f4, U u2, boolean bl2, boolean bl3) {
        U u3 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u2 = W.ij(-1);
            u3 = W.ij(-1);
        }
        if (bl3) {
            float f5 = 4.0f + 3.0f * this.multiplier.floatValue() + (this.width + this.height) / 2.0f;
            if (this.outline.booleanValue()) {
                ap.b(new float[]{f2, f3}, f5 + this.outlineThickness.floatValue(), u3, true, bl2);
            }
            if (this.bee()) {
                float f6 = 1.0f;
                if (db.getInstance().fr().is1_17AndUp()) {
                    f6 = cb.bCT();
                }
                float f7 = f5 / 2.0f / f6;
                ap.e(f2, f3, f7, f7 - 0.01f, this.caB);
            } else if (db.getInstance().fr().is1_17AndUp()) {
                float f8 = f5 / 2.0f / (float)cb.bCT();
                gI.b(f2 - f8, f3 - f8, f8 * 2.0f, f8 * 2.0f, f8, this.caB);
            } else {
                ap.b(new float[]{f2, f3}, f5, u2, true, bl2);
            }
        } else {
            float f9 = this.width / 2.0f * f4;
            float f10 = this.height / 2.0f * f4;
            if (this.bee()) {
                ap.d(f2 - f9, f3 - f10, f2 + f9 + 1.0f, f3 + f10 + 1.0f, this.caB);
            } else {
                ap.e(f2 - f9, f3 - f10, f2 + f9 + 1.0f, f3 + f10 + 1.0f, u2, bl2);
            }
            if (this.outline.booleanValue()) {
                ap.b(f2 - f9 - 1.0f, f3 - f10 - 1.0f, f2 + f9 + 1.0f, f3 + f10 + 1.0f, u3, this.outlineThickness.floatValue() * f4, bl2);
            }
        }
    }

    private void a(float f2, float f3, float f4, float f5, U u2, boolean bl2, boolean bl3) {
        U u3 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u2 = W.ij(-1);
            u3 = W.ij(-1);
        }
        if (bl2) {
            db.iW.aes();
            db.iW.s(f2 - 0.5f, f3, 0.0f);
            db.iW.A(45.0f, 0.0f, 0.0f, 1.0f);
            f2 = 0.0f;
            f3 = 0.0f;
        }
        float f6 = this.thickness / 2.0f * f4;
        float f7 = (this.outline.booleanValue() ? this.outlineThickness.floatValue() : 0.0f) * f4;
        float f8 = f5 * f4 + f6 + f7;
        float f9 = this.width * f4;
        float f10 = this.height * f4;
        this.a(f8 + f2, -f6 + f3, f8 + f9 + f2, f6 + f3, u2, bl3, f7, u3);
        this.a(-f8 - f9 + f2, -f6 + f3, -f8 + f2, f6 + f3, u2, bl3, f7, u3);
        this.a(-f6 + f2, f8 + f3, f6 + f2, f8 + f10 + f3, u2, bl3, f7, u3);
        this.a(-f6 + f2, -f8 - f10 + f3, f6 + f2, -f8 + f3, u2, bl3, f7, u3);
        if (bl2) {
            db.iW.aet();
        }
    }

    private void a(float f2, float f3, float f4, float f5, U u2, boolean bl2, float f6, U u3) {
        if (this.bee()) {
            ap.d(f2, f3, f4, f5, this.caB);
        } else {
            ap.e(f2, f3, f4, f5, u2, bl2);
        }
        if (f6 > 0.0f) {
            ap.e(f2 - f6, f3 - f6, f2, f5 + f6, u3, bl2);
            ap.e(f4 + f6, f3 - f6, f4, f5 + f6, u3, bl2);
            ap.e(f2, f5 + f6, f4, f5, u3, bl2);
            ap.e(f2, f3 - f6, f4, f3, u3, bl2);
        }
    }

    private void b(float f2, float f3, float f4, float f5, U u2, boolean bl2) {
        float f6 = this.thickness * f4;
        float f7 = this.outlineThickness.floatValue() * f4;
        f5 *= f4;
        U u3 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u2 = W.ij(-1);
            u3 = W.ij(-1);
        }
        FloatBuffer floatBuffer = db.je.createDirectFloatBuffer(16);
        db.iW.g(2850, floatBuffer);
        int n2 = (int)floatBuffer.get(1);
        if (f6 > (float)n2) {
            f6 = n2;
        }
        if (f7 > (float)n2) {
            f7 = n2;
        }
        if (this.bee()) {
            f6 = this.thickness * f4;
            ap.e(f2, f3, f5, f6, this.caB);
        } else {
            ap.b(f2, f3, f5, f6, u2, true, bl2);
        }
        if (this.outline.getValue().booleanValue()) {
            float f8 = (f6 + f7) / 3.0f;
            ap.b(f2, f3, f5 + f8, f7, u3, true, bl2);
            ap.b(f2, f3, f5 - f8, f7, u3, true, bl2);
        }
    }

    private void c(float f2, float f3, float f4, float f5, U u2, boolean bl2) {
        U u3 = this.outlineColor.Ay();
        f2 -= 0.5f;
        f3 -= 0.5f;
        float f6 = f4 * this.thickness;
        float f7 = f4 * this.outlineThickness.floatValue();
        f5 *= f4;
        if (this.vanillaBlendering.booleanValue()) {
            u2 = W.ij(-1);
            u3 = W.ij(-1);
        }
        if (this.outline.getValue().booleanValue()) {
            ap.a(f2 - f5 + 1.0f, f3 - f5 + 1.0f, f2 + f5 - 1.0f, f3 + f5 - 1.0f, u3, f7, bl2);
            ap.b(f2 - f5 - f6, f3 - f5 - f6, f2 + f5 + f6, f3 + f5 + f6, u3, f7, bl2);
        }
        if (this.bee()) {
            ap.d(f2 - f5 - f6 + 1.0f, f3 - f5 - f6 + 1.0f, f2 + f5 + f6, f3 - f5 + 1.0f, this.caB);
            ap.d(f2 - f5 - f6 + 1.0f, f3 + f5, f2 + f5 + f6, f3 + f5 + f6, this.caB);
            ap.d(f2 - f5 - f6 + 1.0f, f3 - f5 + 1.0f, f2 - f5 + 1.0f, f3 + f5, this.caB);
            ap.d(f2 + f5, f3 - f5 + 1.0f, f2 + f5 + f6, f3 + f5, this.caB);
        } else {
            ap.e(f2 - f5 - f6 + 1.0f, f3 - f5 - f6 + 1.0f, f2 + f5 + f6, f3 - f5 + 1.0f, u2, bl2);
            ap.e(f2 - f5 - f6 + 1.0f, f3 + f5, f2 + f5 + f6, f3 + f5 + f6, u2, bl2);
            ap.e(f2 - f5 - f6 + 1.0f, f3 - f5 + 1.0f, f2 - f5 + 1.0f, f3 + f5, u2, bl2);
            ap.e(f2 + f5, f3 - f5 + 1.0f, f2 + f5 + f6, f3 + f5, u2, bl2);
        }
        db.iW.ci(2.0f);
    }

    private void d(float f2, float f3, float f4, float f5, U u2, boolean bl2) {
        f5 = Math.max(1.0f, f5);
        int n2 = (int)(this.width * f4);
        int n3 = (int)(this.height * 2.0f * f4);
        U u3 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u2 = W.ij(-1);
            u3 = W.ij(-1);
        }
        float f6 = this.thickness * f4 * 2.0f;
        float f7 = this.outlineThickness.floatValue() * f4 * 2.0f;
        float f8 = f6 / 2.0f;
        float f9 = f7 / 2.0f;
        if (this.outline.getValue().booleanValue()) {
            ap.a(f2 - (float)n2 - f5, f3 + (float)n3 + f9, f2, f3 + f9, u3, bl2, f7);
            ap.a(f2, f3 + f9, f2 + (float)n2 + f5, f3 + (float)n3 + f9, u3, bl2, f7);
            ap.a(f2 - (float)n2 - f5, (f3 += f7 + f6) + (float)n3 + f9, f2, f3 + f9, u3, bl2, f7);
            ap.a(f2, f3 + f9, f2 + (float)n2 + f5, f3 + (float)n3 + f9, u3, bl2, f7);
            float f10 = (float)Math.atan2((f3 -= f6) + f9 - (f3 + (float)n3 + f9), f2 - (f2 - (float)n2 - f5));
            float f11 = (float)((double)f9 * Math.tan(f10));
            ap.a(f2 - (float)n2 - f5 - f9, f3 + (float)n3 + f8 - f11, f2 - (float)n2 - f5, f3 + (float)n3 + f8, u3, bl2, f7 * 2.0f + f6);
            ap.a(f2 + (float)n2 + f5, f3 + (float)n3 + f8, f2 + (float)n2 + f5 + f9, f3 + (float)n3 + f8 - f11, u3, bl2, f7 * 2.0f + f6);
        }
        ap.a(f2 - (float)n2 - f5, f3 + (float)n3 + f8, f2, f3 + f8, u2, bl2, f6);
        ap.a(f2, f3 + f8, f2 + (float)n2 + f5, f3 + (float)n3 + f8, u2, bl2, f6);
    }

    @aBP
    public static void renderDefaultCrosshair(int n2, int n3) {
        WC wC2 = db.minecraft.getGameSettings();
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && wC2.ahf() > 0) {
            return;
        }
        if (db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            return;
        }
        aaW.b b2 = aaW.d(aaW.c.CROSSHAIR);
        boolean bl2 = aaW.b(b2);
        if (bl2) {
            n2 = aaW.b(aaW.c.CROSSHAIR);
            n3 = aaW.c(aaW.c.CROSSHAIR);
            aF.glPushMatrix();
            aaW.a(aaW.c.CROSSHAIR);
        }
        db.minecraft.UT().k(n2 / 2 - 7, n3 / 2 - 7, 0, 0, 16, 16);
        if (bl2) {
            aaW.eG(true);
            aF.glPopMatrix();
        }
    }

    @aBP
    public static void renderDefaultCrosshair(int n2, int n3, BiConsumer<Integer, Integer> biConsumer) {
        WC wC2 = db.minecraft.getGameSettings();
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && wC2.ahf() > 0) {
            return;
        }
        if (db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            return;
        }
        aaW.b b2 = aaW.d(aaW.c.CROSSHAIR);
        boolean bl2 = aaW.b(b2);
        if (bl2) {
            n2 = aaW.b(aaW.c.CROSSHAIR);
            n3 = aaW.c(aaW.c.CROSSHAIR);
            aF.glPushMatrix();
            aaW.a(aaW.c.CROSSHAIR);
        }
        biConsumer.accept(n2, n3);
        if (bl2) {
            aaW.eG(true);
            aF.glPopMatrix();
        }
    }

    private void beb() {
        aF.glPushMatrix();
        int n2 = cb.bCU();
        int n3 = cb.bCW();
        int n4 = n2 / 2 - 7;
        int n5 = n3 / 2 - 7;
        boolean bl2 = this.presetVanillaBlending.booleanValue();
        db.iW.aem();
        db.jl.lZ(this.currentCanvasCrosshair);
        db.iW.adT();
        db.iW.adZ();
        if (bl2) {
            db.iW.o(775, 769, 1, 0);
        }
        W.a(U.cEf);
        db.iY.c(n4, n5, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
        W.a(U.cEf);
        db.iW.o(770, 771, 1, 0);
        db.iW.aea();
        aF.glPopMatrix();
    }

    private void gm(boolean bl2) {
        aF.glPushMatrix();
        double d2 = cb.bCV();
        double d3 = cb.bCX();
        double d4 = 1.0;
        double d5 = 0.0;
        double d6 = 0.0;
        if (!bl2) {
            switch (this.scale) {
                case AUTO: {
                    d4 = db.minecraft.getGameSettings().aho();
                    if (d4 != 0.0) break;
                    d4 = 4.0;
                    break;
                }
                case SMALL: {
                    d4 = 1.5;
                    break;
                }
                case MEDIUM: {
                    d4 = 2.0;
                    break;
                }
                case LARGE: {
                    d4 = 3.0;
                }
            }
            d4 += this.bonusScale.doubleValue() * d4;
            d5 = d2 / 2.0 - 8.0 * d4;
            d6 = d3 / 2.0 - 8.0 * d4;
        }
        boolean bl3 = this.presetVanillaBlending.booleanValue();
        U u2 = this.presetColor.Ay();
        db.iW.aem();
        db.minecraft.UM().q(this.preset.getTexture());
        db.iW.adT();
        db.iW.adZ();
        if (bl3) {
            u2 = U.cEf;
            db.iW.o(775, 769, 1, 0);
        }
        if (this.presetColor.brj() && !bl3) {
            db.iW.dg(7425);
            db.iW.z(d5, d6, 0.0);
            db.iW.y(d4, d4, 1.0);
            gI.a(0.0f, 0.0f, 0.0f, 0.0f, 16.0f, 16.0f, 16.0f, 16.0f, this.presetColor);
            db.iW.dg(7424);
        } else {
            W.a(u2);
            db.iW.z(d5, d6, 0.0);
            db.iW.y(d4, d4, 1.0);
            db.iY.c(0, 0, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            W.a(U.cEf);
        }
        db.iW.o(770, 771, 1, 0);
        db.iW.aea();
        aF.glPopMatrix();
    }

    public void b(Preset preset) {
        qk qk2 = new qk(LC.b("Delete Preset", new Object[0]), LC.b("Are you sure you want to delete this preset?", new Object[0]), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), bl2 -> {
            if (bl2.booleanValue()) {
                this.savedPresets.remove(preset);
                this.favouritesSaved.remove(preset);
                this.preset = (Preset)(this.savedPresets.isEmpty() ? cbf : this.savedPresets).get(0);
                db.getInstance().fI().e(db.getInstance().fI().Ac());
            }
        });
        db.getInstance().fI().a((yM)qk2, true);
    }

    public void bec() {
        this.currentCanvasCrosshair = null;
        this.cbh = null;
    }

    public void d(Ct.a a2) {
        this.currentCanvasCrosshair = a2.getKey();
        this.cbh = a2;
    }

    public Preset bed() {
        return this.preset;
    }

    public boolean bee() {
        return this.caB.bqU() == aCN.a.CHROMA && this.vanillaBlendering.isFalse();
    }

    public net.badlion.clientcommon.mods.render.crosshair.a bef() {
        return this.mode;
    }

    public net.badlion.clientcommon.mods.render.crosshair.b beg() {
        return this.scale;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public float beh() {
        return this.gap;
    }

    public MutableDouble bei() {
        return this.bonusScale;
    }

    public az bej() {
        return this.visibleThirdPerson;
    }

    public String bek() {
        return this.currentCanvasCrosshair;
    }

    public Cs.a bel() {
        return this.mirrorType;
    }

    private /* synthetic */ void a(Ct.a a2, Cs cs2) {
        String string = a2.getKey();
        Ct.a a3 = this.aaN.CZ().get(string);
        if (a3 != null) {
            this.d(a3);
            this.cbk = true;
            db.getInstance().fI().e(cs2.CU());
        }
    }

    private /* synthetic */ void a(Cs cs2) {
        try {
            if (this.cbh == null) {
                Ct.a a2 = this.aaN.c(cs2.CR(), cs2.CS(), cs2.CT());
                this.d(a2);
            } else {
                this.aaN.a(cs2.CR(), cs2.CS(), cs2.CT(), this.cbh);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private /* synthetic */ void b(Cs cs2) {
        this.bec();
        this.cbk = true;
        db.getInstance().fI().e(cs2.CU());
    }

    private /* synthetic */ void a(Cs cs2, Integer n2) {
        cs2.V(n2, n2);
        this.canvasSize = n2;
    }

    private /* synthetic */ void c(Cs cs2) {
        if (this.cbk) {
            this.cbk = false;
            return;
        }
        if (this.cbh != null && Arrays.equals(this.cbh.Db(), cs2.CR())) {
            return;
        }
        if (Arrays.stream(cs2.CR()).allMatch(n2 -> n2 == 0)) {
            return;
        }
        db.getInstance().fI().a((yM)new CI(() -> {
            try {
                if (this.cbh == null) {
                    Ct.a a2 = this.aaN.c(cs2.CR(), cs2.CS(), cs2.CT());
                    this.d(a2);
                } else {
                    this.aaN.a(cs2.CR(), cs2.CS(), cs2.CT(), this.cbh);
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }, () -> {}), true);
    }

    public static enum a {
        CIRCLE(LC.cW("Circle")),
        SQUARE(LC.cW("Square"));

        private final String displayName;

        private a(String string2) {
            this.displayName = string2;
        }

        public String toString() {
            return LC.translate(this.displayName, new Object[0]);
        }
    }

    public static enum b {
        CROSS(LC.cW("Cross")),
        CIRCLE(LC.cW("Circle")),
        ARROW(LC.cW("Arrow")),
        TRIANGLE(LC.cW("Triangle")),
        SQUARE(LC.cW("Square")),
        DOT(LC.cW("Dot")),
        CIRCLE_DOT(LC.cW("Circle Dot")),
        X("X"),
        NONE(LC.cW("None"));

        private final String displayName;

        private b(String string2) {
            this.displayName = string2;
        }

        public String toString() {
            return LC.translate(this.displayName, new Object[0]);
        }
    }
}

