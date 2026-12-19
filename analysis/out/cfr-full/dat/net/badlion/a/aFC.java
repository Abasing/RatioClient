/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import net.badlion.a.aBP;
import net.badlion.a.afB;
import net.badlion.a.db;
import net.badlion.clientcommon.util.x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afC {
    private static final Logger LOGGER = LogManager.getLogger(afC.class);
    @aBP
    private final MutableBoolean enabled = new MutableBoolean(true);
    @aBP
    private final MutableFloat soundVolume = new MutableFloat(-10.0f);
    @aBP
    private String selectedKillSoundName = "";
    @aBP
    private afB hitType;
    private transient File bbQ;

    public afC() {
        this(null);
    }

    public afC(afB afB2) {
        if (afB2 != null) {
            this.hitType = afB2;
        }
        this.fV(this.selectedKillSoundName);
    }

    public String axE() {
        return this.selectedKillSoundName;
    }

    public void fU(String string) {
        this.selectedKillSoundName = string;
        this.fV(string);
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public MutableFloat axF() {
        return this.soundVolume;
    }

    public InputStream axG() {
        File file = this.bbQ;
        if (file != null) {
            try {
                return new FileInputStream(file);
            }
            catch (IOException iOException) {
                this.selectedKillSoundName = "oof.wav";
                this.bbQ = null;
                throw iOException;
            }
        }
        try {
            return x.getResourceAsStream("assets/minecraft/sounds/oof.wav");
        }
        catch (Exception exception) {
            LOGGER.error(exception.getMessage(), (Throwable)exception);
            return null;
        }
    }

    public afB axA() {
        return this.hitType;
    }

    public void reset() {
        this.enabled.setValue(true);
        this.soundVolume.setValue(-10.0f);
        this.fV("");
    }

    public void axH() {
        this.fV(this.selectedKillSoundName);
    }

    private void fV(String string) {
        if (string.isEmpty()) {
            string = "oof.wav";
            this.selectedKillSoundName = "oof.wav";
        }
        String string2 = "config/oofmod/sounds/" + string;
        File file = new File(db.minecraft.UE(), string2);
        if (!file.exists() || string.equals("oof.wav")) {
            this.selectedKillSoundName = "oof.wav";
            this.bbQ = null;
            return;
        }
        this.bbQ = new File(db.minecraft.UE(), string2);
    }
}

