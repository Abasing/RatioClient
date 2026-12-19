/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.acB;
import net.badlion.a.acD;
import net.badlion.a.acF;
import net.badlion.a.acG;
import net.badlion.a.acH;
import net.badlion.a.acI;
import net.badlion.a.acK;
import net.badlion.a.acP;
import net.badlion.a.acQ;
import net.badlion.a.acS;
import net.badlion.a.acT;
import net.badlion.a.acX;
import net.badlion.a.acZ;
import net.badlion.a.aci;
import net.badlion.a.acl;
import net.badlion.a.acq;
import net.badlion.a.act;
import net.badlion.a.acy;
import net.badlion.a.acz;
import net.badlion.a.adF;
import net.badlion.a.adO;
import net.badlion.a.adQ;
import net.badlion.a.ade;
import net.badlion.a.adf;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fI;
import net.badlion.a.fJ;
import net.badlion.a.fM;
import net.badlion.a.fq;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aaN
extends Ys {
    public static final Logger LOGGER = LogManager.getLogger(aaN.class);
    public static final Gson aTv = new GsonBuilder().registerTypeAdapter(acG.class, (Object)new ade()).registerTypeAdapter(adF.class, (Object)new adf()).registerTypeAdapter(Date.class, (Object)new acZ()).setPrettyPrinting().create();
    public static final adO aTw = new adO();
    public static final adQ aTx = new adQ("3.0.1");
    public static final String aTy;
    public static final acB aTz;
    public static final acQ aTA;
    public static final acP aTB;
    public static final acI aTC;
    public static final acT aTD;
    public static final acK aTE;
    public static final acF aTF;
    private static final acS aTG;
    private static final acX aTH;
    public static acy aTI;
    public static acH aTJ;
    private final transient AtomicBoolean aTK = new AtomicBoolean(true);
    @aBP
    private acG config;

    public aaN() {
        super(LC.cW("AutoTip"), LC.cW("Automatically tip players on Hypixel"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(76, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931380-AutoTip-Mod");
        this.names.add("Hypixel");
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        if (this.config != null) {
            this.config.init();
        } else {
            this.config = new acG();
        }
        this.apC();
        this.registerEvent(a.MOTION_UPDATE);
        this.registerEvent(a.CHAT_RECEIVED);
        this.registerEvent(a.SERVER_JOIN);
        this.registerEvent(a.SERVER_DISCONNECT);
        this.registerEvent(a.SINGLEPLAYER_JOIN);
        super.init();
    }

    @Override
    public void reset() {
        this.config.b(acz.COMPACT);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Ze<acz>(LC.b("Display Mode", new Object[0]), this.config.ate(), acz.values(), acz2 -> this.config.b((acz)((Object)acz2)).atg())});
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fq && aTE.isLoggedIn()) {
            aTH.atP();
        }
        if (event instanceof eO && aTE.isLoggedIn()) {
            aTG.a(this, (eO)event);
        }
        if (event instanceof fI || event instanceof fM) {
            aTD.atO();
        }
        if (event instanceof fJ) {
            aTD.a(this, (fJ)event);
        }
        super.onEvent(event);
    }

    public void apz() {
        acl acl2 = act.asU().asV();
        if (!acl2.isSuccess()) {
            throw new IllegalStateException("Connection error while fetching global settings");
        }
        aTJ = acl2.asJ();
    }

    public void apA() {
        aci aci2 = acq.a(this).asR();
        if (!aci2.isSuccess()) {
            throw new IllegalStateException("Could not fetch locale");
        }
        aTI = aci2.asE();
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (bl2 != this.config.isEnabled()) {
            this.config.a(this, bl2).atg();
            if (bl2) {
                aTD.c(this);
            } else if (aTE.isLoggedIn()) {
                aTA.a(acQ.a.LOGOUT, aTE::logout);
            }
        }
    }

    public acG apB() {
        return this.config;
    }

    private void apC() {
        aTA.atL().execute(() -> {
            try {
                aTw.auq();
                acG acG2 = this.config.ath();
                this.apz();
                this.apA();
                aTC.b(acG2);
                boolean bl2 = this.config.isEnabled();
                if (this.isEnabled() != bl2) {
                    db.minecraft.q(() -> this.setEnabled(bl2));
                }
            }
            catch (IOException iOException) {
                aTz.n(LC.b("AutoTip is forced disabled because it couldn't create the required files.", new Object[0]), new Object[0]);
            }
            catch (Exception exception) {
                aTz.n(LC.b("AutoTip is disabled because it couldn't connect to the API.", new Object[0]), new Object[0]);
            }
        });
    }

    public void login() {
        if (this.aTK.compareAndSet(true, false)) {
            db.minecraft.Vl().a(aTF);
            db.minecraft.Vl().a(new acD(this));
            Runtime.getRuntime().addShutdownHook(new Thread(() -> aTE.ej(3000)));
        }
        if (!aTE.isLoggedIn()) {
            aTA.a(acQ.a.LOGIN, aTE::login);
        }
    }

    static {
        aTz = new acB();
        aTA = new acQ();
        aTB = new acP();
        aTC = new acI();
        aTD = new acT();
        aTE = new acK();
        aTF = new acF();
        aTG = new acS();
        aTH = new acX();
        aBS aBS2 = db.getInstance().fr();
        if (aBS2 == aBS.v1_8) {
            aTy = "badlion-1.8.9";
        } else if (aBS2 == aBS.v1_12) {
            aTy = "badlion-1.12.2";
        } else {
            String string;
            try {
                String[] stringArray = aBS2.toFormattedString().split("\\.");
                string = "badlion-" + stringArray[0] + "." + stringArray[1];
            }
            catch (Exception exception) {
                string = "badlion-" + aBS2.toFormattedString();
            }
            aTy = string;
        }
    }
}

