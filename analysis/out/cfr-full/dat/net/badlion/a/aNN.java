/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UJ;
import net.badlion.a.UP;
import net.badlion.a.UV;
import net.badlion.a.UZ;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.aiW;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.amR;
import net.badlion.a.amy;
import net.badlion.a.aqf;
import net.badlion.a.asA;
import net.badlion.a.asC;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.fR;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class ann
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(ann.class);
    private static final List<String> bAJ = Arrays.asList("Antique Remedies", "Tiger Plushie", "Turtle Shelmet", "Minos Relic", "Chimera", "Daedalus Stick", "Washed-up Souvenir");
    private static final aCN bAK = new aCN(-16711936);
    private static final aCN bAL = new aCN(1694564096);
    private static final List<Pair<String, Vector3d>> bAM = Lists.newArrayList((Object[])new Pair[]{Pair.of("castle", new Vector3d(-250.0, 130.0, 45.0)), Pair.of("da", new Vector3d(91.0, 75.0, 176.0)), Pair.of("museum", new Vector3d(-75.0, 76.0, 80.0)), Pair.of("hub", new Vector3d(-2.0, 70.0, -69.0))});
    private static final Set<String> bAN = bAM.stream().map(Pair::getA).collect(Collectors.toSet());
    private final List<Pair<Long, Vector3d>> bAO = new ArrayList<Pair<Long, Vector3d>>();
    private final Map<Xk, b> bAP = new HashMap<Xk, b>();
    private transient b bAQ;
    private transient d bAR;
    private final transient List<a> bAS = new ArrayList<a>();
    private transient Vector3d bAT = null;
    private transient Vector3d bAU = null;
    private transient long bAV = 0L;
    private final transient Map<UI, Pair<Integer, Float>> bAW = new HashMap<UI, Pair<Integer, Float>>();
    private final transient asC<UI> bAX = new asC(1);
    private final Map<String, Set<String>> bAY = new HashMap<String, Set<String>>();
    private transient long bAZ = 0L;
    private transient float bBa;
    @aiG
    private final ajZ.a bBb = new ajZ.a().aHW().ab(Arrays.asList("You died", "You were killed")).a(ake.STARTS_WITH).a((aka2, matcher) -> this.fG(true));
    @aiG
    private final ajZ.a bBc = new ajZ.a().aHW().a(ake.STARTS_WITH, "You dug out a Griffin Burrow! (").a((aka2, matcher) -> this.fG(false));
    @aiG
    private final ajZ.a bBd = new ajZ.a().aHW().a(ake.CONTAINS, "You dug out ").a((aka2, matcher) -> {
        if (!aka2.bqz.contains("Griffin")) {
            this.aPM();
        }
    });
    @aiG
    private final ajZ.a bBe = new ajZ.a().aHW().a(ake.EQUALS, "You finished the Griffin burrow chain! (4/4)").a((aka2, matcher) -> this.fG(false));

    private void M(double d2, double d3, double d4) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!ais2.isEnabled() || !ais2.mythologicalRitualShowBurrowInChat.isTrue() && !ais2.mythologicalRitualPingNearbyParticles.isTrue()) {
            return;
        }
        if (!asw.isOnSkyblock() || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInHub()) {
            return;
        }
        if (!ais.bhL.a(amy.c.MYTHOLOGICAL_RITUAL)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        Iterator<Pair<Long, Vector3d>> iterator = this.bAO.iterator();
        while (iterator.hasNext()) {
            Pair<Long, Vector3d> pair = iterator.next();
            if (pair.getA() < l2) {
                iterator.remove();
                continue;
            }
            double d5 = pair.getB().x - d2;
            double d6 = pair.getB().y - d3;
            double d7 = pair.getB().z - d4;
            double d8 = d5 * d5 + d6 * d6 + d7 * d7;
            if (!(d8 < 100.0)) continue;
            return;
        }
        this.bAO.add(Pair.of(l2 + 30000L, new Vector3d(d2, d3, d4)));
        if (ais2.mythologicalRitualShowBurrowInChat.isTrue()) {
            db.minecraft.UP().f(ab.a(LC.b("Burrow nearby!", new Object[0]), WY.AQUA));
        }
        if (ais2.mythologicalRitualPingNearbyParticles.isTrue()) {
            this.e("/assets/skyblockaddons/sounds/foundburrow.wav", ais2.mythologicalRitualSoundVolume.floatValue());
        }
    }

    @aiG
    private void d(ft ft2) {
        Xk xk2;
        b b2;
        if (!asw.isOnSkyblock() || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInHub()) {
            return;
        }
        UJ uJ2 = ft2.lq();
        if (uJ2.XX() || uJ2.XZ() && db.getInstance().fr().is1_14AndUp() && (double)uJ2.Yc() > 0.5 && (double)uJ2.Yd() > 0.5 && (double)uJ2.Ye() > 0.5) {
            double d2 = 0.3;
            if (db.getInstance().fr().is1_14AndUp()) {
                d2 = 0.1;
            }
            if (uJ2.lP() % 1.0 < 0.05 || uJ2.lP() % 1.0 > 0.07 || !XG.F(Math.abs(uJ2.lO()) % 1.0, 0.5, d2) || !XG.F(Math.abs(uJ2.lQ()) % 1.0, 0.5, d2)) {
                return;
            }
            Xk xk3 = db.minecraft.Vr().T((int)Math.floor(uJ2.lO()), (int)Math.floor(uJ2.lP()) - 1, (int)Math.floor(uJ2.lQ()));
            b b3 = this.bAP.get(xk3);
            if (b3 != null) {
                if (!uJ2.XZ()) {
                    b3.c(uJ2);
                }
                Xk xk4 = db.minecraft.Vr().T((int)Math.floor(uJ2.lO()), (int)Math.floor(uJ2.lP()), (int)Math.floor(uJ2.lQ()));
                if (!b3.bBj && asA.I(xk4)) {
                    b3.bBj = true;
                    this.M(b3.bjB.getX(), b3.bjB.getY(), b3.bjB.getZ());
                }
            } else if (System.currentTimeMillis() > this.bAV) {
                this.bAP.put(xk3, new b(xk3));
            }
        }
        if ((uJ2.XZ() || uJ2.XY()) && (b2 = this.bAP.get(xk2 = db.minecraft.Vr().T((int)Math.floor(uJ2.lO()), (int)Math.floor(uJ2.lP()) - 1, (int)Math.floor(uJ2.lQ())))) != null) {
            b2.c(uJ2);
        }
        if (uJ2.XY() && (db.getInstance().fr().is1_12AndUp() || uJ2.Yc() == 1.0f && uJ2.Yd() == 0.0f && uJ2.Ye() == 0.0f) && this.bAR != null) {
            a a2 = new a(this.bAR, uJ2.lO(), uJ2.lP(), uJ2.lQ());
            this.bAS.add(a2);
            this.bAR = null;
            this.aPK();
        }
    }

    private void aPK() {
        Vector3d vector3d;
        if (this.bAS.size() < 2) {
            return;
        }
        a a2 = this.bAS.get(0);
        a a3 = this.bAS.get(this.bAS.size() - 1);
        double d2 = (a3.bBg.bBl - a2.bBg.bBl) / (double)this.bAS.size();
        double d3 = Math.E / d2;
        a a4 = this.bAS.get(this.bAS.size() - 2);
        Vector3d vector3d2 = new Vector3d(a4.x, a4.y, a4.z);
        this.bAU = vector3d = new Vector3d(a3.x, a3.y, a3.z).sub((Vector3dc)vector3d2).normalize(d3 - this.bAT.distance((Vector3dc)vector3d2)).add((Vector3dc)vector3d2);
    }

    @aiG
    private void d(fY fY2) {
        Map.Entry<UI, Pair<Integer, Float>> entry2;
        Iterator<b> iterator;
        if (!asw.isOnSkyblock() || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInHub()) {
            return;
        }
        float f2 = db.minecraft.UR().ake();
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (this.bAU != null && ais2.mythologicalRitualShowGuess.isTrue()) {
            iterator = db.minecraft.UP();
            Vector3d object2 = new Vector3d(iterator.lO(), this.bAU.get(1), iterator.lQ());
            entry2 = this.aPN().map(string -> "\u00a77 (/warp " + string + ")").orElse("");
            int n2 = Math.min(255, 100 + (int)object2.distanceSquared((Vector3dc)this.bAU));
            ci.a(new Vector3d(-0.5, 0.0, -0.5).add((Vector3dc)this.bAU), new aCN(1.0f, 1.0f, 0.0f, (float)n2 / 255.0f), true, true, f2);
            ci.a(this.bAU, (Object)((Object)WY.YELLOW) + "Guess!" + (String)((Object)entry2), false, true, false, true, f2);
        }
        if (ais2.mythologicalRitualGiaShield.isTrue()) {
            iterator = new ArrayList();
            for (Map.Entry<UI, Pair<Integer, Float>> entry2 : this.bAW.entrySet()) {
                if (XG.F(entry2.getValue().getB().floatValue(), 0.0, 0.1) && ((UI)entry2.getKey()).Xs() > 100000.0f) {
                    iterator.add((b)entry2.getKey());
                }
                WY wY2 = (Integer)((Pair)entry2.getValue()).getA() == 0 ? WY.GREEN : ((Integer)((Pair)entry2.getValue()).getA() < 3 ? WY.YELLOW : WY.RED);
                double d2 = ((UI)entry2.getKey()).Xu() + (((UI)entry2.getKey()).lO() - ((UI)entry2.getKey()).Xu()) * (double)f2;
                double d3 = ((UI)entry2.getKey()).Xv() + (((UI)entry2.getKey()).lP() - ((UI)entry2.getKey()).Xv()) * (double)f2;
                double d4 = ((UI)entry2.getKey()).Xw() + (((UI)entry2.getKey()).lQ() - ((UI)entry2.getKey()).Xw()) * (double)f2;
                ci.a(d2, d3 + 2.0, d4, wY2.toString() + ((Pair)entry2.getValue()).getA() + " hits", false, true, false, true, f2);
            }
            Iterator iterator2 = iterator.iterator();
            while (iterator2.hasNext()) {
                entry2 = (UI)iterator2.next();
                this.bAW.compute((UI)((Object)entry2), (arg_0, arg_1) -> ann.a((UI)((Object)entry2), arg_0, arg_1));
            }
        }
        if (ais2.mythologicalRitualShowWaypoints.isFalse()) {
            return;
        }
        for (b b2 : this.bAP.values()) {
            b2.dh(f2);
        }
    }

    @aiG
    private void b(fR fR2) {
        UI uI2;
        d d2;
        if (!asw.isOnSkyblock() || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInHub()) {
            return;
        }
        if ((fR2.lM().equals("random.anvil_land") || fR2.lM().equals("block.anvil.land")) && fR2.lR() == 0.8f) {
            if (fR2.lS() == this.bBa) {
                return;
            }
            this.bBa = fR2.lS();
            d2 = new Vector3d(fR2.lO(), fR2.lP(), fR2.lQ());
            uI2 = null;
            double d3 = 625.0;
            for (UI uI3 : this.bAW.keySet()) {
                double d4 = d2.distance(uI3.lO(), uI3.lP(), uI3.lQ());
                if (!(d4 < d3)) continue;
                d3 = d4;
                uI2 = uI3;
            }
            if (uI2 != null) {
                Pair<Integer, Float> pair = this.bAW.get(uI2);
                int n2 = (Integer)pair.getA();
                if (--n2 == -1) {
                    n2 = uI2.Xs() > ((Float)pair.getB()).floatValue() * 2.0f / 3.0f ? 5 : (uI2.Xs() > ((Float)pair.getB()).floatValue() / 3.0f ? 6 : 7);
                }
                this.bAW.put(uI2, Pair.of(n2, pair.getB()));
            }
        }
        if (!fR2.lM().equals("note.harp") && !fR2.lM().equals("block.note_block.harp") && !fR2.lM().equals("block.note.harp") || fR2.lR() != 1.0f) {
            return;
        }
        this.bAR = d2 = new d(fR2);
        if (this.bAS.size() > 0 && System.currentTimeMillis() - this.bAS.get((int)(this.bAS.size() - 1)).timestamp > 500L) {
            this.bAS.clear();
        }
        if (this.bAS.size() > 0 && d2.bBl < this.bAS.get((int)(this.bAS.size() - 1)).bBg.bBl) {
            this.bAS.clear();
        }
        if (this.bAS.size() == 0) {
            Vector3d vector3d;
            uI2 = db.minecraft.UP();
            this.bAT = vector3d = new Vector3d(uI2.lO(), uI2.lP(), uI2.lQ());
        }
    }

    @aiG
    private void b(eV eV2) {
        if (!asw.isOnSkyblock() || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInHub()) {
            return;
        }
        UI uI2 = eV2.kw();
        if (uI2.Xp() && !this.bAW.containsKey(uI2)) {
            this.bAW.put(uI2, Pair.of(5, Float.valueOf(0.0f)));
            this.bBa = 0.0f;
        }
        this.bAX.add(uI2);
    }

    public void a(ais ais2, List<amR> list) {
        if (!ais2.isEnabled()) {
            return;
        }
        for (amR amR2 : list) {
            String string = amR2.getDisplayName();
            for (String string2 : bAJ) {
                if (!string.contains(string2)) continue;
                this.a(ais2, amR2);
            }
        }
    }

    @aiG
    private void f(fT fT2) {
        if (asw.isOnSkyblock()) {
            this.aPL();
        }
        if (!asw.isOnSkyblock() || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInHub() || db.minecraft.kA() == null) {
            return;
        }
        ArrayList<Xk> arrayList = new ArrayList<Xk>();
        for (Map.Entry<Xk, b> object2 : this.bAP.entrySet()) {
            if (!object2.getValue().aEk()) continue;
            arrayList.add(object2.getKey());
        }
        for (Xk xk2 : arrayList) {
            this.bAP.remove(xk2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (UI uI2 : this.bAW.keySet()) {
            boolean bl2 = false;
            for (UI uI3 : db.minecraft.kA().e(uI2.lO() - 1.0, uI2.lP(), uI2.lQ() - 1.0, uI2.lO() + 1.0, uI2.lP() + 5.0, uI2.lQ() + 1.0)) {
                if (uI3.WN() == null || !uI3.WN().contains("Deep Sea Protector")) continue;
                bl2 = true;
                break;
            }
            if (!uI2.isDead() && !bl2) continue;
            arrayList2.add(uI2);
        }
        Iterator iterator = arrayList2.iterator();
        while (iterator.hasNext()) {
            UI uI2;
            uI2 = (UI)iterator.next();
            this.bAW.remove(uI2);
        }
        for (UI uI2 : this.bAX.bbf()) {
            String string;
            if (!uI2.WM() || !(string = uI2.WN()).toLowerCase(Locale.ROOT).contains("inquis") || string.contains("'") || !(uI2.f(db.minecraft.UP()) < 49.0)) continue;
            boolean bl3 = false;
            for (b b2 : this.bAP.values()) {
                if (!(uI2.a(b2.bjB) < 36.0)) continue;
                bl3 = true;
            }
            if (!bl3) continue;
            ais.bhX.b(b.b.INQUISITOR);
        }
    }

    private void aPL() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        Va va2 = uP2.Zb();
        if (!(va2 instanceof UZ)) {
            return;
        }
        UZ uZ2 = (UZ)va2;
        String string2 = WY.getTextWithoutFormattingCodes(uZ2.ZQ());
        if (!"Hub Warps".equals(string2)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (l2 - this.bAZ < 500L) {
            return;
        }
        this.bAZ = l2;
        for (Vg vg2 : uZ2.getContents()) {
            String string3;
            String string4;
            List<String> list;
            if (vg2.isEmpty() || (list = vg2.dB(false)).size() <= 1 || !(string4 = WY.getTextWithoutFormattingCodes(list.get(1))).startsWith("/warp ") || !bAN.contains(string3 = string4.replace("/warp ", "")) || !list.stream().anyMatch(string -> WY.getTextWithoutFormattingCodes(string).contains("Click to warp!"))) continue;
            this.aPO().add(string3);
        }
    }

    private void fG(boolean bl2) {
        if (bl2 && this.bAQ != null) {
            this.bAP.remove(this.bAQ.bjB);
            this.bAQ = null;
            return;
        }
        this.bAV = System.currentTimeMillis() + 1000L;
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        double d2 = uP2.lO();
        double d3 = uP2.lP();
        double d4 = uP2.lQ();
        double d5 = 100.0;
        b b2 = null;
        for (b b3 : this.bAP.values()) {
            double d6 = b3.N(d2, d3, d4);
            if (!(d6 < d5)) continue;
            d5 = d6;
            b2 = b3;
        }
        if (b2 != null) {
            this.bAP.remove(b2.bjB);
        }
    }

    private void aPM() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        double d2 = uP2.lO();
        double d3 = uP2.lP();
        double d4 = uP2.lQ();
        for (b b2 : this.bAP.values()) {
            if (!(b2.N(d2, d3, d4) <= 100.0)) continue;
            this.bAQ = b2;
        }
    }

    public void aEO() {
        this.bAO.clear();
        this.bAP.clear();
        this.bAU = null;
        this.bAW.clear();
        this.bAS.clear();
    }

    private void a(ais ais2, amR amR2) {
        if (ais2.mythologicalRitualAnnounceMythosLoot.isTrue()) {
            this.e("/assets/skyblockaddons/sounds/rareloot.wav", ais2.mythologicalRitualSoundVolume.floatValue());
            db.minecraft.UP().f(ab.mp(LC.b("RARE DROP! {0}", amR2.getDisplayName())).a(WY.GOLD, 2));
        }
    }

    private void e(String string, float f2) {
        InputStream inputStream = ann.class.getResourceAsStream(string);
        if (inputStream == null) {
            LOGGER.warn("Failed to play sound " + string + ": not found");
            return;
        }
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(inputStream);){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            FloatControl floatControl = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            floatControl.setValue(f2 - 30.0f);
            clip.start();
        }
        catch (Exception exception) {
            LOGGER.warn("Failed to play sound " + string + ": " + exception.getMessage(), (Throwable)exception);
        }
    }

    private Optional<String> aPN() {
        if (db.minecraft.UP() == null || this.bAU == null) {
            return Optional.empty();
        }
        Vector3d vector3d = db.minecraft.UP().Zm();
        String string = null;
        double d2 = vector3d.distanceSquared((Vector3dc)this.bAU) - 2500.0;
        for (Pair<String, Vector3d> pair : bAM) {
            double d3;
            if (!this.aPO().contains(pair.getA()) || !((d3 = this.bAU.distanceSquared((Vector3dc)pair.getB())) < d2)) continue;
            string = pair.getA();
            d2 = d3;
        }
        return Optional.ofNullable(string);
    }

    private Set<String> aPO() {
        return this.bAY.computeIfAbsent(asw.getProfileName(), string -> new HashSet());
    }

    public void aPP() {
        if (this.aPO().isEmpty()) {
            this.aPQ();
            return;
        }
        Optional<String> optional = this.aPN();
        if (!optional.isPresent()) {
            return;
        }
        if (db.minecraft.UP() == null) {
            return;
        }
        db.minecraft.UP().dP("/warp " + optional.get());
    }

    private void aPQ() {
        Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}To use the warp to nearest keybind, we need to find what warps are unlocked, {2}CLICK HERE{1} to do this!", new Object[]{WY.AQUA, WY.GREEN, WY.YELLOW, WY.GREEN}));
        xl2.b(UV.a.RUN_COMMAND, aiW.F(aqf::aqQ));
        db.minecraft.UP().f(xl2);
    }

    private static /* synthetic */ Pair a(UI uI2, UI uI3, Pair pair) {
        return Pair.of(pair.getA(), Float.valueOf(uI2.Xs()));
    }

    public class a {
        public long timestamp = System.currentTimeMillis();
        public d bBg;
        public double x;
        public double y;
        public double z;

        public a(d d2, double d3, double d4, double d5) {
            this.bBg = d2;
            this.x = d3;
            this.y = d4;
            this.z = d5;
        }
    }

    public static class d {
        private final double bBl;
        private final double x;
        private final double y;
        private final double z;

        public d(fR fR2) {
            this.bBl = fR2.lS();
            this.x = fR2.lO();
            this.y = fR2.lP();
            this.z = fR2.lQ();
        }
    }

    public static class b {
        public Xk bjB;
        public c bBi;
        public boolean bBj = false;
        private long bBk;

        public b(Xk xk2) {
            this.bjB = xk2;
            this.bBi = null;
            this.bBk = System.currentTimeMillis();
        }

        public boolean aEk() {
            return System.currentTimeMillis() - this.bBk > 30000L;
        }

        public double y(Xk xk2) {
            return this.N(xk2.getX(), xk2.getY(), xk2.getZ());
        }

        public double N(double d2, double d3, double d4) {
            double d5 = d2 - (double)this.bjB.getX();
            double d6 = d3 - (double)this.bjB.getY();
            double d7 = d4 - (double)this.bjB.getZ();
            return d5 * d5 + d6 * d6 + d7 * d7;
        }

        public void dh(float f2) {
            if (!this.bBj) {
                return;
            }
            ci.a(this.bjB, bAK, 3.0f, true, f2);
            ci.a(this.bjB, bAL, true, true, f2);
            String string = "Unknown";
            if (this.bBi != null) {
                switch (this.bBi) {
                    case START: {
                        string = "Start";
                        break;
                    }
                    case MOB: {
                        string = "Mob";
                        break;
                    }
                    case TREASURE: {
                        string = "Treasure";
                    }
                }
            }
            Vw vw2 = db.minecraft.getRenderManager();
            double d2 = (double)this.bjB.getX() + 0.5;
            double d3 = (double)this.bjB.getY() + 1.5;
            double d4 = (double)this.bjB.getZ() + 0.5;
            double d5 = (double)this.bjB.getX() + 0.5 - vw2.acs();
            double d6 = (double)this.bjB.getY() + 0.5 - vw2.act();
            double d7 = (double)this.bjB.getZ() + 0.5 - vw2.acu();
            double d8 = Math.sqrt(d5 * d5 + d6 * d6 + d7 * d7);
            String string2 = (int)d8 + "m\u00a7r";
            String string3 = string + " [" + string2 + "]";
            ci.a(d2, d3, d4, string3, false, true, false, true, f2);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            b b2 = (b)object;
            return this.bjB.equals(b2.bjB);
        }

        public int hashCode() {
            return Objects.hash(this.bjB);
        }

        public void c(UJ uJ2) {
            this.bBk = System.currentTimeMillis();
            if (this.bBi != null) {
                return;
            }
            if (uJ2.XZ()) {
                if (XG.F(uJ2.Yc(), 0.23, 0.1) && XG.F(uJ2.Yd(), 0.55, 0.1) && XG.F(uJ2.Ye(), 0.7, 0.1)) {
                    this.bBi = c.START;
                }
                if (XG.F(uJ2.Yc(), 0.75, 0.1) && XG.F(uJ2.Yd(), 0.7, 0.1) && XG.F(uJ2.Ye(), 0.7, 0.1)) {
                    this.bBi = c.MOB;
                }
            }
            if (uJ2.XY()) {
                this.bBi = c.TREASURE;
            }
        }
    }

    public static enum c {
        MOB,
        TREASURE,
        START;

    }
}

