/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Strings
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.base.Strings;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zn;
import net.badlion.a.Zp;
import net.badlion.a.Zs;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.F;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class aaU
extends Ys {
    @aBP
    private final MutableInt scale = new MutableInt(0);
    @aBP
    private final MutableDouble bonusScaling = new MutableDouble(0.0);
    @aBP
    private final MutableBoolean renderOverMods = new MutableBoolean(false);
    @aBP
    private final gm showKeyBind = new gm(Xv.a.KEY_F3, false, false, false);
    @aBP
    private gm.a keybindMode = gm.a.TOGGLE;
    @aBP
    private final Map<a, c> sectionOptionsMap = new EnumMap<a, c>(a.class);
    @aBP
    private final c globalOptions = new c();
    @aBP
    private gb renderMode = gb.TEXT;
    private static final c aUa = new c();
    private final transient Map<Integer, MutableInt> aUb = new HashMap<Integer, MutableInt>();
    private final transient Map<Integer, MutableInt> aUc = new HashMap<Integer, MutableInt>();
    private transient List<String> aUd;
    private transient List<String> aUe;
    private transient boolean aUf;

    public aaU() {
        super(LC.cW("F3 Menu"), LC.cW("Adds configurability to the F3 menu."), false, new Yv[0]);
        for (a a2 : a.VALUES) {
            this.sectionOptionsMap.put(a2, new c());
        }
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event instanceof fC) {
            if (this.renderMode == gb.GRAPHICS) {
                for (c c2 : this.sectionOptionsMap.values()) {
                    c2.backgroundColor.awq();
                    c2.textColor.awq();
                }
            } else {
                this.globalOptions.backgroundColor.awq();
                this.globalOptions.textColor.awq();
            }
        }
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("F3 Menu", new Object[0]), LC.b("Toggle", new Object[0]), this.showKeyBind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (!this.isEnabled()) {
                return false;
            }
            this.aUf = bl2;
            if (this.keybindMode == gm.a.HOLD) {
                db.minecraft.getGameSettings().dZ((boolean)bl2);
            } else if (!bl2.booleanValue()) {
                db.minecraft.getGameSettings().dZ(!db.minecraft.getGameSettings().ahg());
            }
            return true;
        })));
    }

    @Override
    public void reset() {
        this.scale.setValue(0);
        this.bonusScaling.setValue(0.0);
        this.renderOverMods.setValue(false);
        this.showKeyBind.reset();
        this.keybindMode = gm.a.TOGGLE;
        for (c c2 : this.sectionOptionsMap.values()) {
            c2.reset();
        }
        this.globalOptions.reset();
    }

    public void apT() {
        this.a(this.aUd, b.LEFT, true);
        this.a(this.aUe, b.RIGHT, true);
    }

    public void a(List<String> list, b b2, boolean bl2) {
        if (list == null) {
            return;
        }
        if (this.apU() && !bl2) {
            if (b2 == b.LEFT) {
                this.aUd = list;
            } else {
                this.aUe = list;
            }
            return;
        }
        if (this.keybindMode == gm.a.HOLD && !this.aUf) {
            return;
        }
        F f2 = new F(this.bonusScaling.getValue(), this.scale.getValue());
        float f3 = (float)f2.bAG();
        aF.matrixMode(5889);
        aF.glPushMatrix();
        aF.identity();
        aF.glOrtho(0.0f, (float)f2.bAG(), (float)f2.bAF(), 0.0f, 1000.0f, 3000.0f);
        aF.matrixMode(5888);
        aF.glPushMatrix();
        if (db.getInstance().fr().is1_20AndUp()) {
            aF.glTranslated(0.0, 0.0, 9000.0);
        }
        if (this.apU()) {
            aF.identity();
            if (db.getInstance().fr().legacyGL()) {
                aF.glTranslated(0.0, 0.0, -1000.0);
            } else if (db.getInstance().fr().is1_20AndUp()) {
                aF.glTranslated(0.0, 0.0, 10000.0);
            } else {
                aF.glTranslated(0.0, 0.0, 1000.0);
            }
        }
        int n2 = 0;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            int n3;
            c c2;
            String string = list.get(i2);
            if (Strings.isNullOrEmpty((String)string)) {
                ++n2;
                continue;
            }
            a a2 = aaU.fm(string);
            c c3 = c2 = this.renderMode == gb.GRAPHICS ? this.sectionOptionsMap.get((Object)a2) : this.globalOptions;
            if (c2 == null) {
                c2 = aUa;
            }
            if (!c2.renderSection.getValue().booleanValue()) continue;
            int n4 = db.minecraft.UO().abU();
            int n5 = db.minecraft.UO().cq(string);
            int n6 = 2 + n4 * n2;
            int n7 = n3 = b2 == b.LEFT ? 1 : (int)f3 - 3 - n5;
            if (c2.renderBackground.getValue().booleanValue()) {
                gI.a((float)n3, (float)(n6 - 1), (float)(2 + n5 + 1), (float)n4, c2.backgroundColor);
            }
            db.minecraft.UO().a(string, n3 + 1, n6, c2.textColor, (boolean)c2.textShadow.getValue());
            ++n2;
        }
        aF.glPopMatrix();
        aF.matrixMode(5889);
        aF.glPopMatrix();
        if (db.getInstance().fr() == aBS.v1_12 || db.getInstance().fr() == aBS.v1_16_5) {
            aF.matrixMode(5888);
        }
        db.iW.matrixMode(5888);
        if (b2 == b.LEFT) {
            this.aUd = null;
        } else {
            this.aUe = null;
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zn(LC.b("Hotbar Scale", new Object[0]), this.bonusScaling, -0.5f, 0.5f, 0.01f).a(net.badlion.clientcommon.mods.render.crosshair.b.values()[this.scale.getValue()]).N(b2 -> this.scale.setValue(b2.ordinal())), new Zh(LC.b("Render Over Mods", new Object[0]), this.renderOverMods), new Zp(LC.b("Show Menu Keybind", new Object[0]), this.showKeyBind), new Ze<gm.a>(LC.b("Keybind Mode", new Object[0]), this.keybindMode, gm.a.values(), a2 -> {
            this.keybindMode = a2;
        }, gm.a::getNiceName), new Ze<gb>(LC.b("Render Mode", new Object[0]), this.renderMode, gb.values(), gb2 -> {
            this.renderMode = gb2;
            this.refreshSettingsPage();
        }, gb::getNiceName));
        if (this.renderMode == gb.GRAPHICS) {
            YQ yQ2 = yO2.fg("Sections");
            for (Map.Entry<a, c> entry : this.sectionOptionsMap.entrySet()) {
                c c2 = entry.getValue();
                a a3 = entry.getKey();
                yQ2.a(new YN[]{new alo((YN)new Zh(a3.niceName, c2.renderSection, this.refreshSettingsPageCallback()), a3.name(), this::refreshSettingsPage).b(new Zs(LC.cW("Background Color"), c2.backgroundColor, c2.renderBackground), new Zj(LC.cW("Text color"), c2.textColor), new Zh(LC.cW("Text Shadow"), c2.textShadow))});
            }
        } else {
            YQ yQ3 = yO2.fg("Render");
            yQ3.a(new Zs(LC.cW("Background Color"), this.globalOptions.backgroundColor, this.globalOptions.renderBackground), new Zj(LC.cW("Text color"), this.globalOptions.textColor), new Zh(LC.cW("Text Shadow"), this.globalOptions.textShadow));
        }
        return yO2.r(this);
    }

    public static a fm(String string) {
        if (string.contains("fps")) {
            return a.FPS;
        }
        for (a a2 : a.NON_EMPTY_VALUES) {
            if (!string.startsWith(a2.start)) continue;
            return a2;
        }
        return null;
    }

    public boolean apU() {
        return this.renderOverMods.getValue();
    }

    public static enum a {
        VERSION("Minecraft", LC.cW("Show Minecraft Version")),
        FPS("", LC.cW("Show FPS")),
        INTEGRATED_SERVER("Integrated server", LC.cW("Show Integrated Server")),
        C("C:", LC.cW("Show chunks information (C:)")),
        E("E:", LC.cW("Show rendered entities information (E:)")),
        P("P:", LC.cW("Show particle information (P:)")),
        CHUNKS("Chunks", LC.cW("Show chunk information (Chunks[C/S])")),
        COORDINATES("XYZ:", LC.cW("Show Coordinates")),
        BLOCK("Block:", LC.cW("Show block coordinates")),
        CHUNK("Chunk:", LC.cW("Show chunk location")),
        FACING("Facing:", LC.cW("Show Facing")),
        CLIENT_LIGHT("Client Light:", LC.cW("Show client light")),
        CH("CH S:", LC.cW("Show client heightmaps (CH)")),
        SH("SH S:", LC.cW("Show server heightmaps (SH)")),
        BIOME("Biome:", LC.cW("Show current biome")),
        LOCAL_DIFFICULTY("Local Difficulty:", LC.cW("Show difficulty")),
        BLENDING("Blending:", LC.cW("Show blending")),
        NOISE_ROUTER("NoiseRouter", LC.cW("Show noise values")),
        BIOME_BUILDER("Biome builder", LC.cW("Show categories noise values")),
        SC("SC:", LC.cW("Show loaded entities information (SC:)")),
        SOUNDS("Sounds", LC.cW("Show sounds")),
        DEBUG_CHARTS("Debug charts:", LC.cW("Show debug charts")),
        SKINS_LOADED("Skins Loaded:", LC.cW("Show skins loaded"));

        public final String start;
        public final String niceName;
        public static final a[] VALUES;
        public static final a[] NON_EMPTY_VALUES;

        private a(String string2, String string3) {
            this.start = string2;
            this.niceName = string3;
        }

        static {
            VALUES = a.values();
            NON_EMPTY_VALUES = (a[])Arrays.stream(VALUES).filter(a2 -> !a2.start.isEmpty()).toArray(a[]::new);
        }
    }

    public static enum b {
        LEFT,
        RIGHT;

    }

    @aBN
    public static class c {
        public aCN backgroundColor = new aCN(-1873784752);
        public aCN textColor = new aCN(aCN.afV.Ay());
        public MutableBoolean renderSection = new MutableBoolean(true);
        public MutableBoolean renderBackground = new MutableBoolean(true);
        public MutableBoolean textShadow = new MutableBoolean(false);

        public void reset() {
            this.backgroundColor = new aCN(-1873784752);
            this.textColor = new aCN(aCN.afV.Ay());
            this.renderSection.setValue(true);
            this.renderBackground.setValue(true);
            this.textShadow.setValue(false);
        }
    }
}

