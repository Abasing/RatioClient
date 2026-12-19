/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.afB;
import net.badlion.a.afC;
import net.badlion.a.afz;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eV;
import net.badlion.a.fT;
import net.badlion.a.fU;
import net.badlion.a.fx;
import net.badlion.a.gP;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(bpW="3.5")
public class afx
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(afx.class);
    private static final File bbF = new File(db.minecraft.UE(), "config/oofmod/sounds");
    @aBP
    private final Map<afB, afC> killsoundSettings = new HashMap<afB, afC>();
    private final transient afz bbG = new afz();

    public afx() {
        super(LC.cW("OofMod"), LC.cW("Play custom sounds when you kill another player"), false, Yv.HYPIXEL, Yv.PVP);
        this.iconDimension = new aU(133, 128);
        this.addModCredits(new Yu(LC.cW("Created by powns")).a(Yu.a.YOUTUBE, "https://www.youtube.com/pownsdev").a(Yu.a.TWITTER, "https://twitter.com/P0WNS"));
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        if (!bbF.exists()) {
            bbF.mkdirs();
        }
        Arrays.stream(afB.values()).map(afC::new).forEach(afC2 -> this.killsoundSettings.putIfAbsent(afC2.axA(), (afC)afC2));
        this.killsoundSettings.values().forEach(afC::axH);
        this.registerEvent(a.CHAT_RECEIVED);
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.ENTITY_ADDED);
        this.registerEvent(a.PLAYER_HIT_ENTITY);
        this.registerEvent(a.TITLE_EVENT);
        super.init();
    }

    @Override
    public void reset() {
        this.killsoundSettings.values().forEach(afC::reset);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        this.killsoundSettings.values().forEach(afC::axH);
        YO yO2 = new YO(this, f3);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yQ2.a(LC.b("Open Sounds Folder", new Object[0]), () -> db.minecraft.k(bbF));
        for (Map.Entry<afB, afC> entry : this.killsoundSettings.entrySet()) {
            afB afB2 = entry.getKey();
            String string = afB2.getDisplayName();
            String string2 = afB2.getDescription();
            afC afC2 = entry.getValue();
            YQ yQ3 = yQ2.b(LC.b("{0} Sound Settings", string), gP.vT);
            if (string2 != null) {
                yQ3.fh(string2);
            }
            yQ3.a((YN<?, ?>)new Zh(LC.b("Enabled", new Object[0]), afC2.getEnabled()));
            String string3 = LC.b("Selected Sound File", new Object[0]);
            yQ3.a((YN<?, ?>)new Ze<String>(string3, afC2.axE(), this.axw().toArray(new String[0]), afC2::fU));
            yQ3.a((YN<?, ?>)new Zl(LC.b("{0} Sound Volume", string), (iq2, f2) -> afC2.axF().setValue(f2 - 20.0f), afC2.axF().floatValue() + 20.0f, 1.0f, 50.0f, 1.0f));
        }
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof eO) {
            this.bbG.c((eO)event);
        } else if (event instanceof fU) {
            this.bbG.a((fU)event);
        } else if (event instanceof fT) {
            this.bbG.atP();
        } else if (event instanceof eV) {
            this.bbG.a((eV)event);
        } else if (event instanceof fx) {
            this.bbG.a((fx)event);
        }
        super.onEvent(event);
    }

    public void a(afB afB2) {
        InputStream inputStream;
        afC afC2 = this.killsoundSettings.get((Object)afB2);
        if (afC2 == null) {
            LOGGER.info("Kill sound setting not found, this should not be possible!");
            return;
        }
        if (!afC2.getEnabled().getValue().booleanValue()) {
            return;
        }
        if (this.axw().isEmpty()) {
            inputStream = x.getResourceAsStream("assets/minecraft/sounds/oof.wav");
        } else {
            try {
                inputStream = afC2.axG();
            }
            catch (IOException iOException) {
                LOGGER.error("Could not open input stream", (Throwable)iOException);
                return;
            }
        }
        if (inputStream == null) {
            LOGGER.error("Could not find kill sound");
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(bufferedInputStream);){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            FloatControl floatControl = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            floatControl.setValue(afC2.axF().getValue().floatValue() - 30.0f);
            clip.start();
        }
    }

    public afz axv() {
        return this.bbG;
    }

    private List<String> axw() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("oof.wav");
        for (File file : bbF.listFiles()) {
            String string = file.getName();
            if (!string.endsWith(".wav") || arrayList.contains(string)) continue;
            arrayList.add(file.getName());
        }
        return arrayList;
    }

    public afC axx() {
        return this.killsoundSettings.get((Object)afB.PLAYER_KILL);
    }

    public afC axy() {
        return this.killsoundSettings.get((Object)afB.BEDWARS_WIN);
    }

    public static afx axz() {
        return db.getInstance().getActiveModProfile().getOofMod();
    }
}

