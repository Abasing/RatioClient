/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.io.Files;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.imageio.ImageIO;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.VV;
import net.badlion.a.Vw;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.afR;
import net.badlion.a.afX;
import net.badlion.a.agB;
import net.badlion.a.agC;
import net.badlion.a.agD;
import net.badlion.a.age;
import net.badlion.a.agg;
import net.badlion.a.agh;
import net.badlion.a.agi;
import net.badlion.a.agj;
import net.badlion.a.agk;
import net.badlion.a.agl;
import net.badlion.a.agm;
import net.badlion.a.agn;
import net.badlion.a.ago;
import net.badlion.a.agp;
import net.badlion.a.agq;
import net.badlion.a.agr;
import net.badlion.a.ags;
import net.badlion.a.agt;
import net.badlion.a.agx;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahL;
import net.badlion.a.ahU;
import net.badlion.a.ahX;
import net.badlion.a.aiG;
import net.badlion.a.aic;
import net.badlion.a.aid;
import net.badlion.a.aij;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.gI;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.l;
import net.badlion.a.tx;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.co;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class agf
extends bF {
    public static final String bdv = LC.cW("ReplayMod");
    private static final WJ bdw = db.jd.dY("blc/textures/slideout/replay/world-marker.png");
    private static final WJ bdx = db.jd.dY("blc/textures/slideout/replay/recording.png");
    private static final WJ bdy = db.jd.dY("blc/textures/slideout/replay/recording-paused.png");
    public static final Logger LOGGER = LogManager.getLogger(agf.class);
    public static final agD bdz = new agD();
    private final transient agx bdA = new agx();
    private final transient agB Np;
    private static final List<gn> bdB = new LinkedList<gn>();
    public static HashMap<tx, List<co<Yq>>> bdC = new HashMap();
    public static boolean bdD;
    @aBP
    private MutableBoolean showWhenRecording = new MutableBoolean(true);
    @aBP
    private MutableBoolean rememberHiddenPlayers = new MutableBoolean(true);
    @aBP
    private MutableBoolean autoStartRecording = new MutableBoolean(false);
    @aBP
    private MutableBoolean showPath = new MutableBoolean(true);
    @aBP
    private MutableBoolean showPathDirection = new MutableBoolean(true);
    @aBP
    private MutableBoolean dontShowVideoRendered = new MutableBoolean(false);
    @aBP
    private MutableBoolean showNameTags = new MutableBoolean(true);
    @aBP
    private aCN recordingIconColor = new aCN(-16777216);
    @aBP
    private aic.a videoEncoderPreset = aic.a.MP4_HIGH;
    @aBP
    private MutableInt videoHeight = new MutableInt(-1);
    @aBP
    private MutableInt videoWidth = new MutableInt(-1);
    @aBP
    private MutableInt videoBitrate = new MutableInt(10000);
    @aBP
    private MutableInt videoFrameRate = new MutableInt(60);
    @aBP
    private String videoOutputDir = new File(db.minecraft.UE(), "replay_videos/").getAbsolutePath();
    @aBP
    private MutableBoolean useCustomCommand = new MutableBoolean(false);
    @aBP
    private MutableBoolean forceChunkLoading = new MutableBoolean(false);
    @aBP
    private String customCommand = "Enter custom command";
    @aBP
    private Xv.a startStopRecordingKeybind = Xv.a.KEY_P;
    @aBP
    private Xv.a eventMarkerKeybind = Xv.a.KEY_M;
    @aBP
    private Xv.a thumbnailKeybind = Xv.a.KEY_N;
    @aBP
    private Xv.a clearKeyframesKeybind = Xv.a.KEY_C;
    @aBP
    private Xv.a openKeyframePresetsKeybind = Xv.a.KEY_X;
    @aBP
    private Xv.a pauseKeybind = Xv.a.KEY_P;
    @aBP
    private Xv.a playerOverviewKeybind = Xv.a.KEY_B;
    @aBP
    private Xv.a quickModeKeybind = Xv.a.KEY_Q;
    @aBP
    private Xv.a settingsKeybind = Xv.a.KEY_UNKNOWN;
    @aBP
    private Xv.a resetCameraTiltKeybind = Xv.a.KEY_K;
    @aBP
    private Xv.a rollClockwiseKeybind = Xv.a.KEY_L;
    @aBP
    private Xv.a rollCounterclockwiseKeybind = Xv.a.KEY_J;
    @aBP
    private Xv.a timelineSyncKeybind = Xv.a.KEY_V;
    @aBP
    private Xv.a lightingToggleKeybind = Xv.a.KEY_Z;
    @aBP
    private Xv.a pathToggleKeybind = Xv.a.KEY_H;
    @aBP
    private Xv.a pathDirectionToggleKeybind = Xv.a.KEY_I;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private gm startStopRecordingKeybinding = new gm(Xv.a.KEY_P, false, false, false);
    @aBP
    private gm eventMarkerKeybinding = new gm(Xv.a.KEY_M, false, false, false);
    @aBP
    private gm thumbnailKeybinding = new gm(Xv.a.KEY_N, false, false, false);
    @aBP
    private gm clearKeyframesKeybinding = new gm(Xv.a.KEY_C, false, false, false);
    @aBP
    private gm openKeyframePresetsKeybinding = new gm(Xv.a.KEY_X, false, false, false);
    @aBP
    private gm pauseKeybinding = new gm(Xv.a.KEY_P, false, false, false);
    @aBP
    private gm playerOverviewKeybinding = new gm(Xv.a.KEY_B, false, false, false);
    @aBP
    private gm quickModeKeybinding = new gm(Xv.a.KEY_Q, false, false, false);
    @aBP
    private gm settingsKeybinding = new gm();
    @aBP
    private gm effectsKeyBinding = new gm(Xv.a.KEY_SEMICOLON, false, false, false);
    @aBP
    private gm resetCameraTiltKeybinding = new gm(Xv.a.KEY_K, false, false, false);
    @aBP
    private gm rollClockwiseKeybinding = new gm(Xv.a.KEY_L, false, false, false);
    @aBP
    private gm rollCounterclockwiseKeybinding = new gm(Xv.a.KEY_J, false, false, false);
    @aBP
    private gm timelineSyncKeybinding = new gm(Xv.a.KEY_V, false, false, false);
    @aBP
    private gm lightingToggleKeybinding = new gm(Xv.a.KEY_Z, false, false, false);
    @aBP
    private gm pathToggleKeybinding = new gm(Xv.a.KEY_H, false, false, false);
    @aBP
    private gm pathDirectionToggleKeybinding = new gm(Xv.a.KEY_I, false, false, false);
    @aBP
    private gm pauseRecordingKeybind = new gm(Xv.a.KEY_N, false, false, false);
    @aBP
    private gm deleteKeyframesKeybind = new gm(Xv.a.KEY_DELETE, false, false, false);
    private final transient List<gm> bdE = new ArrayList<gm>();
    private transient boolean cx;
    private transient boolean bdF;

    public agf() {
        super(LC.cW("Replay"), LC.cW("Allows you to record your game from a third-person perspective"), false, Yv.POPULAR);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013916260-Replay-Mod");
        this.iconDimension = new aU(104, 59);
        this.names.add("Camera");
        this.h(new b(l.TOP_LEFT, 0.0203f, 0.0861f, 60.0f, 34.0f, 1920, 1080));
        this.Np = new agB(new aid());
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.startStopRecordingKeybinding.b(this.startStopRecordingKeybind);
            this.eventMarkerKeybinding.b(this.eventMarkerKeybind);
            this.thumbnailKeybinding.b(this.thumbnailKeybind);
            this.clearKeyframesKeybinding.b(this.clearKeyframesKeybind);
            this.openKeyframePresetsKeybinding.b(this.openKeyframePresetsKeybind);
            this.pauseKeybinding.b(this.pauseKeybind);
            this.playerOverviewKeybinding.b(this.playerOverviewKeybind);
            this.quickModeKeybinding.b(this.quickModeKeybind);
            this.settingsKeybinding.b(this.settingsKeybind);
            this.resetCameraTiltKeybinding.b(this.resetCameraTiltKeybind);
            this.rollClockwiseKeybinding.b(this.rollClockwiseKeybind);
            this.rollCounterclockwiseKeybinding.b(this.rollCounterclockwiseKeybind);
            this.timelineSyncKeybinding.b(this.timelineSyncKeybind);
            this.lightingToggleKeybinding.b(this.lightingToggleKeybind);
            this.pathToggleKeybinding.b(this.pathToggleKeybind);
            this.pathDirectionToggleKeybinding.b(this.pathDirectionToggleKeybind);
            this.migratedKeys = true;
        }
        this.startStopRecordingKeybinding.c(Xv.a.KEY_P);
        this.eventMarkerKeybinding.c(Xv.a.KEY_M);
        this.thumbnailKeybinding.c(Xv.a.KEY_N);
        this.clearKeyframesKeybinding.c(Xv.a.KEY_C);
        this.openKeyframePresetsKeybinding.c(Xv.a.KEY_X);
        this.pauseKeybinding.c(Xv.a.KEY_P);
        this.playerOverviewKeybinding.c(Xv.a.KEY_B);
        this.quickModeKeybinding.c(Xv.a.KEY_Q);
        this.resetCameraTiltKeybinding.c(Xv.a.KEY_K);
        this.rollClockwiseKeybinding.c(Xv.a.KEY_L);
        this.rollCounterclockwiseKeybinding.c(Xv.a.KEY_J);
        this.timelineSyncKeybinding.c(Xv.a.KEY_V);
        this.lightingToggleKeybinding.c(Xv.a.KEY_Z);
        this.pathToggleKeybinding.c(Xv.a.KEY_H);
        this.pathDirectionToggleKeybinding.c(Xv.a.KEY_I);
        this.effectsKeyBinding.c(Xv.a.KEY_SEMICOLON);
        this.pauseRecordingKeybind.c(Xv.a.KEY_N);
        this.deleteKeyframesKeybind.c(Xv.a.KEY_DELETE);
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Replay", new Object[0]), LC.b("Start / Stop Recording", new Object[0]), this.startStopRecordingKeybinding, new agg(this)));
        yr2.a(new gn(LC.b("ReplayMod", new Object[0]), LC.b("Pause Recording", new Object[0]), this.pauseRecordingKeybind, new agm(this)));
        yr2.a(new gn(LC.b("ReplayMod", new Object[0]), LC.b("Delete Keyframes", new Object[0]), this.deleteKeyframesKeybind, new agn(this)));
    }

    public agB azn() {
        return this.Np;
    }

    public aid azo() {
        return this.Np.azo();
    }

    public void x(long l2) {
        if (this.Np.running) {
            this.Np.stop();
        } else {
            this.Np.y(l2);
        }
    }

    @Override
    public void init() {
        this.registerEvent(a.WORLD_RENDER);
        this.registerEvent(a.TICK_EVENT);
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        bdC.clear();
        ArrayList arrayList = new ArrayList(5);
        ArrayList arrayList2 = new ArrayList(5);
        ArrayList arrayList3 = new ArrayList(4);
        this.a(arrayList, yl2.getTimeChanger());
        this.a(arrayList, yl2.getWeatherChanger());
        this.a(arrayList, yl2.getPackTweaks());
        this.a(arrayList, yl2.getClearGlass());
        this.a(arrayList, yl2.getFullbright());
        bdC.put(tx.ENVIRONMENT, arrayList);
        this.a(arrayList2, yl2.getBedColorChanger());
        this.a(arrayList2, yl2.getHeightLimitBlockOverlay());
        this.a(arrayList2, yl2.getHitboxes());
        this.a(arrayList2, yl2.getParticles());
        this.a(arrayList2, yl2.getColorSaturation());
        this.a(arrayList2, yl2.getChunkBorders());
        bdC.put(tx.VISUAL, arrayList2);
        this.a(arrayList3, yl2.getNameTags());
        this.a(arrayList3, yl2.getEnchantGlint());
        this.a(arrayList3, yl2.getHitColor());
        this.a(arrayList3, yl2.getItemPhysic());
        bdC.put(tx.PLAYER, arrayList3);
        if (db.getInstance().fC() != null && db.getInstance().fC().ayv()) {
            this.azq();
        }
        this.bdE.addAll(Arrays.asList(this.startStopRecordingKeybinding, this.eventMarkerKeybinding, this.thumbnailKeybinding, this.clearKeyframesKeybinding, this.openKeyframePresetsKeybinding, this.pauseKeybinding, this.playerOverviewKeybinding, this.quickModeKeybinding, this.resetCameraTiltKeybinding, this.rollClockwiseKeybinding, this.rollCounterclockwiseKeybinding, this.timelineSyncKeybinding, this.lightingToggleKeybinding, this.pathToggleKeybinding, this.pathDirectionToggleKeybinding, this.effectsKeyBinding, this.deleteKeyframesKeybind));
        for (gm gm2 : this.bdE) {
            if (gm2 == this.startStopRecordingKeybinding) continue;
            gm2.H(true);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.showWhenRecording.setValue(true);
        this.rememberHiddenPlayers.setValue(true);
        this.autoStartRecording.setValue(false);
        this.showPath.setValue(true);
        this.showPathDirection.setValue(true);
        this.dontShowVideoRendered.setValue(false);
        this.showNameTags.setValue(true);
        this.recordingIconColor.setColor(-16777216);
        this.azp();
        for (gm gm2 : this.bdE) {
            gm2.reset();
        }
        this.pauseRecordingKeybind.reset();
        super.reset();
    }

    public void azp() {
        this.videoEncoderPreset = aic.a.MP4_HIGH;
        this.videoHeight.setValue(db.minecraft.UI());
        this.videoWidth.setValue(db.minecraft.UH());
        this.videoBitrate.setValue(10000);
        this.videoFrameRate.setValue((Number)60.0);
        this.videoOutputDir = new File(db.minecraft.UE(), "replay_videos/").getAbsolutePath();
        this.useCustomCommand.setValue(false);
        this.gd("");
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zp(LC.b("Start / Stop Recording", new Object[0]), this.startStopRecordingKeybinding), new Zp(LC.b("Pause Recording", new Object[0]), this.pauseRecordingKeybind), new Zh(LC.b("Auto Recording Start", new Object[0]), LC.b("Start recording every time you join a server.", new Object[0]), this.autoStartRecording), new Zh(LC.b("Show Recording Icon", new Object[0]), LC.b("Show the in-game camera icon when recording.", new Object[0]), this.showWhenRecording), new Zh(LC.b("Remember Hidden Players", new Object[0]), this.rememberHiddenPlayers), new Zh(LC.b("Don't Show \"Video Rendered\" Dialog", new Object[0]), this.dontShowVideoRendered), new Zh(LC.b("Show Name Tags", new Object[0]), this.showNameTags));
        yO2.a(YJ.COLOR).a(new YN[]{new Zj(LC.b("Recording Icon", new Object[0]), this.recordingIconColor).aoK()});
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        afR afR2 = db.getInstance().fC();
        if (afR2.ayv() && afR2.dH()) {
            object = bdC.values().iterator();
            while (object.hasNext()) {
                List<co<Yq>> list = object.next();
                for (co<Yq> co2 : list) {
                    Yq yq2 = co2.get();
                    if (yq2 == null || !yq2.isEnabled() || yq2.isForceDisabled() || !yq2.isEventRegistered(event.getEventType())) continue;
                    dt.w("mod-" + yq2.getDescriptor() + "_replay");
                    for (aiG.a a2 : aiG.a.VALUES) {
                        yq2.onEvent(event, a2);
                    }
                    dt.x("mod-" + yq2.getDescriptor() + "_replay");
                }
            }
        }
        if (event instanceof fY) {
            if (this.showPath.isTrue() && !this.azn().running) {
                this.azs();
            }
            if ((object = afR2.wr().aBO()) != null && afR2.ayu() == aij.PLAYBACK) {
                ((ahU)object).aBG();
            }
        } else if (event instanceof fC) {
            this.recordingIconColor.awq();
            if ((db.getInstance().fC().isRecording() || this.isPaused()) && this.showWhenRecording.isTrue() || ((fC)event).lw()) {
                this.aDY();
                db.iW.adT();
                db.iW.adZ();
                db.iW.aem();
                db.jl.a(this.isPaused() ? bdy : bdx);
                db.iW.dg(7425);
                gI.a(0.0f, 0.0f, 0.0f, 0.0f, 60.0f, 34.0f, this.recordingIconColor);
                db.iW.dg(7424);
                this.aDZ();
            }
        } else if (event instanceof fT) {
            if (!db.minecraft.Vs() && afR2.isRecording()) {
                afR2.ayr().tick();
            }
            if ((object = afR2.wr().aBO()) != null && afR2.ayu() == aij.PLAYBACK) {
                ((ahU)object).tick();
            }
            afX.a(db.minecraft);
        }
    }

    public void azq() {
        this.azr();
        gn gn2 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Roll Counterclockwise", new Object[0]), this.rollCounterclockwiseKeybinding, new ago(this));
        db.jI.a(gn2);
        bdB.add(gn2);
        gn gn3 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Roll Clockwise", new Object[0]), this.rollClockwiseKeybinding, new agp(this));
        db.jI.a(gn3);
        bdB.add(gn3);
        gn gn4 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Reset Camera Tilt", new Object[0]), this.resetCameraTiltKeybinding, new agq(this));
        db.jI.a(gn4);
        bdB.add(gn4);
        gn gn5 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Capture Thumbnail", new Object[0]), this.thumbnailKeybinding, new agr(this));
        db.jI.a(gn5);
        bdB.add(gn5);
        gn gn6 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Replay Mod Settings", new Object[0]), this.settingsKeybinding, new ags(this));
        db.jI.a(gn6);
        bdB.add(gn6);
        gn gn7 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Replay Effects Menu", new Object[0]), this.effectsKeyBinding, new agt(this));
        db.jI.a(gn7);
        bdB.add(gn7);
        gn gn8 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Toggle Lighting", new Object[0]), this.lightingToggleKeybinding, new agh(this));
        db.jI.a(gn8);
        bdB.add(gn8);
        gn gn9 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Play/Pause Replay", new Object[0]), this.pauseKeybinding, new agi(this));
        db.jI.a(gn9);
        bdB.add(gn9);
        gn gn10 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Toggle Path Preview", new Object[0]), this.pathToggleKeybinding, new agj(this));
        db.jI.a(gn10);
        bdB.add(gn10);
        gn gn11 = new gn(LC.b("ReplayMod", new Object[0]), LC.b("Toggle Path Directions", new Object[0]), this.pathDirectionToggleKeybinding, new agk(this));
        db.jI.a(gn11);
        bdB.add(gn11);
        gn gn12 = new gn(LC.b("ReplayMod", new Object[0]), LC.cW("Synchronize Timeline"), this.timelineSyncKeybinding, null);
        db.jI.a(gn12);
        bdB.add(gn12);
    }

    public void azr() {
        if (!bdB.isEmpty()) {
            db.jI.e(bdB);
            bdB.clear();
        }
    }

    private void azs() {
        age age2 = db.getInstance().fC().ayj();
        if (age2 == null) {
            return;
        }
        agC agC2 = age2.azl();
        ahE ahE2 = agC2.aAo();
        if (ahE2.aAX().isEmpty()) {
            return;
        }
        Vw vw2 = db.minecraft.getRenderManager();
        Wf wf2 = db.ja;
        double d2 = vw2.acs();
        double d3 = vw2.act();
        double d4 = vw2.acu();
        db.iW.aen();
        db.iW.adZ();
        GL11.glLineWidth((float)3.0f);
        GL11.glEnable((int)2848);
        wf2.a(1, Wf.a.POSITION_COLOR);
        ahD ahD2 = null;
        for (ahD ahD3 : ahE2.aAX()) {
            if (ahD2 != null) {
                int n2;
                int n3 = ahD2.d(agD.bdZ).orElse(0);
                if (n3 != (n2 = ahD3.d(agD.bdZ).orElse(0).intValue())) {
                    ahD2 = ahD3;
                    continue;
                }
                double d5 = 0.0;
                double d6 = 0.0;
                double d7 = 0.0;
                for (int i2 = 0; i2 <= 20; ++i2) {
                    float f2 = (float)ahD2.getTime() + (float)(ahD3.getTime() - ahD2.getTime()) * ((float)i2 / 20.0f);
                    agC2.a((long)f2, this.bdA);
                    double d8 = this.bdA.bdK.bdI.x - d2;
                    double d9 = this.bdA.bdK.bdI.y - d3;
                    double d10 = this.bdA.bdK.bdI.z - d4;
                    if (i2 > 0) {
                        wf2.A(d5, d6, d7);
                        wf2.B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        wf2.A(d8, d9, d10);
                        wf2.B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                    }
                    if (this.showPathDirection.isTrue() && i2 > 0 && i2 % 2 == 0) {
                        Vector3d vector3d = new Vector3d(d8 - d5, d9 - d6, d10 - d7);
                        Vector3d vector3d2 = vector3d.normalize(new Vector3d());
                        Vector3d vector3d3 = vector3d2.cross(d8, d9 - 1.65, d10, new Vector3d()).normalize();
                        Vector3d vector3d4 = new Vector3d(d8 - vector3d.x() / 2.0, d9 - vector3d.y() / 2.0, d10 - vector3d.z() / 2.0);
                        Vector3d vector3d5 = vector3d4.sub((Vector3dc)vector3d2.mul(0.25));
                        Vector3d vector3d6 = vector3d5.add((Vector3dc)vector3d3.mul(0.15));
                        Vector3d vector3d7 = vector3d5.sub((Vector3dc)vector3d3.mul(0.15));
                        wf2.A(vector3d4.x, vector3d4.y, vector3d4.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        wf2.A(vector3d7.x, vector3d7.y, vector3d7.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        wf2.A(vector3d4.x, vector3d4.y, vector3d4.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        wf2.A(vector3d6.x, vector3d6.y, vector3d6.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                    }
                    d5 = d8;
                    d6 = d9;
                    d7 = d10;
                }
            }
            ahD2 = ahD3;
            if (!this.showPathDirection.isTrue() || ahD3.d(agD.bdV) == null || !ahD3.d(agD.bdV).isPresent() || ahD3.d(agD.bdW) == null || !ahD3.d(agD.bdW).isPresent()) continue;
            float f3 = ahD3.d(agD.bdW).get().aAc();
            float f4 = ahD3.d(agD.bdW).get().aAd();
            Vector3dc vector3dc = XG.M(f4, f3);
            double d11 = ahD3.d(agD.bdV).get().x - d2;
            double d12 = ahD3.d(agD.bdV).get().y - d3;
            double d13 = ahD3.d(agD.bdV).get().z - d4;
            wf2.A(d11, d12, d13);
            wf2.B(0.0f, 0.0f, 1.0f, 0.6f).endVertex();
            wf2.A(d11 + vector3dc.x(), d12 + vector3dc.y(), d13 + vector3dc.z());
            wf2.B(0.0f, 0.0f, 1.0f, 0.6f).endVertex();
        }
        wf2.RH();
        db.iW.aem();
        GL11.glLineWidth((float)1.0f);
        db.iW.adZ();
        for (ahD ahD3 : ahE2.aAX()) {
            Set<ahL> set = ahD3.aAV();
            if (!set.contains(agD.bdW) || !set.contains(agD.bdV)) continue;
            Vector3d vector3d = ahD3.d(agD.bdV).get();
            db.iW.aes();
            db.iW.z(vector3d.x - d2, vector3d.y - d3, vector3d.z - d4);
            db.iW.A(-vw2.getPlayerViewY(), 0.0f, 1.0f, 0.0f);
            db.iW.A(vw2.getPlayerViewX(), 1.0f, 0.0f, 0.0f);
            db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
            db.iW.r(0.027777778f, 0.027777778f, 0.027777778f);
            db.jl.a(bdw);
            db.iY.c(-9, -9, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
            db.iW.aet();
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable((int)2848);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void azt() {
        boolean bl2 = db.minecraft.getGameSettings().isHideGUI();
        try {
            BufferedImage bufferedImage;
            int n2 = db.minecraft.UH();
            int n3 = db.minecraft.UI();
            db.minecraft.getGameSettings().dY(true);
            db.iW.aes();
            db.iW.clear(16640);
            VV vV2 = db.minecraft.Vv();
            vV2.dL(true);
            db.iW.aem();
            db.minecraft.Va().ch(db.minecraft.UR().ake());
            vV2.LN();
            db.iW.aet();
            db.iW.aes();
            vV2.aV(n2, n3);
            db.iW.aet();
            File file = Files.createTempDir();
            try {
                bdD = true;
                db.minecraft.Vw().a(file, "replay_mod_tmp_screen", n2, n3, vV2, false);
                bufferedImage = ImageIO.read(new File(new File(file, "screenshots"), "replay_mod_tmp_screen"));
            }
            finally {
                file.delete();
                bdD = false;
            }
            int n4 = bufferedImage.getWidth();
            int n5 = bufferedImage.getHeight();
            double d2 = Math.max((double)n2 / (double)n4, (double)n3 / (double)n5);
            int n6 = Math.min(Math.max(0, (int)((double)n2 / d2)), n4);
            int n7 = Math.min(Math.max(0, (int)((double)n3 / d2)), n5);
            int n8 = (n4 - n6) / 2;
            int n9 = (n5 - n7) / 2;
            BufferedImage bufferedImage2 = new BufferedImage(1280, 720, 5);
            Graphics2D graphics2D = bufferedImage2.createGraphics();
            graphics2D.drawImage(bufferedImage, 0, 0, 1280, 720, n8, n9, n8 + n6, n9 + n7, null);
            graphics2D.dispose();
            db.getInstance().fC().bcp.aAD().j(bufferedImage2);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Screenshot", new Object[0])).lN(LC.b("Thumbnail has been successfully saved", new Object[0])).a(aHH.a.SUCCESS).aC(3000L).byS());
        }
        catch (Throwable throwable) {
            LOGGER.warn("Failed to save thumbnail : " + throwable.getMessage(), throwable);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Screenshot", new Object[0])).lN(LC.b("Thumbnail could not be saved", new Object[0])).a(aHH.a.ERROR).aC(3000L).byS());
        }
        finally {
            db.minecraft.getGameSettings().dY(bl2);
        }
    }

    private void a(List list, Yq yq2) {
        list.add(new agl(this, yq2));
    }

    public MutableBoolean azu() {
        return this.rememberHiddenPlayers;
    }

    public MutableBoolean azv() {
        return this.autoStartRecording;
    }

    public MutableBoolean azw() {
        return this.dontShowVideoRendered;
    }

    public MutableBoolean azx() {
        return this.showNameTags;
    }

    public MutableBoolean azy() {
        return this.useCustomCommand;
    }

    public MutableBoolean azz() {
        return this.forceChunkLoading;
    }

    public String azA() {
        return this.customCommand;
    }

    public void gd(String string) {
        this.customCommand = string;
    }

    public aic.a azB() {
        return this.videoEncoderPreset;
    }

    public void c(aic.a a2) {
        this.videoEncoderPreset = a2;
    }

    public MutableInt azC() {
        if (this.videoHeight.getValue() == -1) {
            this.videoHeight.setValue(db.minecraft.UI());
        }
        this.videoHeight.setValue(this.videoHeight.getValue() - this.videoHeight.getValue() % 2);
        return this.videoHeight;
    }

    public MutableInt azD() {
        if (this.videoWidth.getValue() == -1) {
            this.videoWidth.setValue(db.minecraft.UH());
        }
        this.videoWidth.setValue(this.videoWidth.getValue() - this.videoWidth.getValue() % 2);
        return this.videoWidth;
    }

    public MutableInt azE() {
        return this.videoBitrate;
    }

    public MutableInt azF() {
        return this.videoFrameRate;
    }

    public String azG() {
        return this.videoOutputDir;
    }

    public void ge(String string) {
        this.videoOutputDir = string;
    }

    public gm azH() {
        return this.eventMarkerKeybinding;
    }

    public gm azI() {
        return this.thumbnailKeybinding;
    }

    public gm azJ() {
        return this.clearKeyframesKeybinding;
    }

    public gm azK() {
        return this.openKeyframePresetsKeybinding;
    }

    public gm azL() {
        return this.pauseKeybinding;
    }

    public gm azM() {
        return this.playerOverviewKeybinding;
    }

    public gm azN() {
        return this.quickModeKeybinding;
    }

    public gm azO() {
        return this.settingsKeybinding;
    }

    public gm azP() {
        return this.effectsKeyBinding;
    }

    public gm azQ() {
        return this.resetCameraTiltKeybinding;
    }

    public gm azR() {
        return this.rollClockwiseKeybinding;
    }

    public gm azS() {
        return this.rollCounterclockwiseKeybinding;
    }

    public gm azT() {
        return this.timelineSyncKeybinding;
    }

    public gm azU() {
        return this.lightingToggleKeybinding;
    }

    public gm azV() {
        return this.pathToggleKeybinding;
    }

    public gm azW() {
        return this.pathDirectionToggleKeybinding;
    }

    public gm azX() {
        return this.deleteKeyframesKeybind;
    }

    @aBP
    public static boolean shouldRenderNameTags() {
        if (!db.getInstance().getWrapper().getActiveModProfile().getReplay().isEnabled()) {
            return true;
        }
        if (db.getInstance().fC().ayv()) {
            return db.getInstance().getWrapper().getActiveModProfile().getReplay().showNameTags.isTrue();
        }
        return true;
    }

    public static boolean D(Object object) {
        return object instanceof ahX && !((ahX)object).dK();
    }

    @Override
    public boolean isForceDisabled() {
        return super.isForceDisabled();
    }

    public boolean azY() {
        afR afR2 = db.getInstance().fC();
        if (this.isEnabled() && !afR2.ayv()) {
            if (!this.isPaused() && !afR2.isRecording()) {
                return false;
            }
            this.bdF = this.cx;
            boolean bl2 = this.cx = !this.bdF;
            if (afR2.isRecording() && this.cx && db.minecraft.kA() != null) {
                afR2.stopRecording();
            } else {
                afR2.startRecording();
            }
            return true;
        }
        return false;
    }

    public boolean isPaused() {
        return this.cx;
    }

    public boolean azZ() {
        return this.bdF;
    }

    public static boolean aAa() {
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (yl2 == null) {
            return false;
        }
        agf agf2 = yl2.getReplay();
        agB agB2 = agf2.azn();
        if (!agB2.bdL.isRecording()) {
            return false;
        }
        if (agf2.azz().isTrue()) {
            return true;
        }
        return agB2.frames == 0;
    }

    static /* synthetic */ void a(agf agf2) {
        agf2.azt();
    }

    static /* synthetic */ MutableBoolean b(agf agf2) {
        return agf2.showPath;
    }

    static /* synthetic */ MutableBoolean c(agf agf2) {
        return agf2.showPathDirection;
    }
}

