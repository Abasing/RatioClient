/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.AM;
import net.badlion.a.Ae;
import net.badlion.a.Ay;
import net.badlion.a.Gw;
import net.badlion.a.db;
import net.badlion.a.mk;
import net.badlion.a.ml;
import net.badlion.a.yc;
import net.badlion.a.ye;
import net.badlion.a.yk;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mm
extends mk {
    private static final Logger LOGGER = LogManager.getLogger(mk.class);
    private static int Fq = 0;
    private final Gw<?> Fr;
    private final zt Fs;
    private final List<String> Ft = new ArrayList<String>();
    private boolean loaded = false;

    public mm(String string, ml ml2) {
        super(string, true, null, false, ml2);
        this.EY.bT("quicklaunch-loading-menu-main");
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[2];
        this.Fr = ((Gw)((Gw)new Gw().bT("quicklaunch-loading-advert-image-container")).cp(true)).j(() -> {
            try {
                int n2 = this.Fr.getIndex();
                String string = this.Ft.get(n2);
                if (string != null && !string.isEmpty()) {
                    db.minecraft.dI(string);
                }
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
            }
        });
        zuArray2[0] = this.Fr;
        this.Fs = (zt)new zt().bT("quicklaunch-loading-advert-image-list-container");
        zuArray2[1] = this.Fs;
        zuArray[0] = ((zt)new zt().bT("quicklaunch-loading-advert-container")).d(zuArray2);
        this.EY.a(1, (zu<?>)((zt)new zt().bT("quicklaunch-loading-advert-container-container")).d(zuArray));
        this.rD();
        this.Fr.setIndex(Fq);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        super.tick();
        this.rD();
    }

    private zu<?>[] rC() {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        for (ye ye2 : yk.imagePanels.mainImagePanels) {
            if (ye2.yR()) continue;
            int n3 = n2++;
            arrayList.add(((zt)new zt().bT("quicklaunch-loading-advert-image-list-container-elm-wrapper")).d(new zu[]{((AM)((Ay)((AM)new AM("lite-advertisement-popup").bT("quicklaunch-loading-advert-image-list-container-elm")).j(() -> n3 == this.Fr.getIndex())).f(() -> {
                this.Fr.setIndex(n3);
                Fq = n3;
            })).d(new zu[]{new Ae(ye2.getTextureKey().nz()).bT("lite-advertisement-popup-image-sub-image-icon")})}));
        }
        while (n2 < 4) {
            arrayList.add(new zt().bT("quicklaunch-loading-advert-image-list-container-elm-wrapper"));
            ++n2;
        }
        return arrayList.toArray(new zu[0]);
    }

    private void rD() {
        if (this.loaded || yk.imagePanels == null) {
            return;
        }
        this.loaded = true;
        yc.ym();
        try {
            int n2 = 0;
            for (ye ye2 : yk.imagePanels.mainImagePanels) {
                if (ye2.yR() || n2++ >= 4) continue;
                ye2.aB(false);
                if (ye2.getTextureKey() == null) continue;
                this.Fr.cx(ye2.getTextureKey().nz());
                this.Ft.add(ye2.bC("quicklaunchloadingmenu"));
            }
        }
        catch (Exception exception) {
            LOGGER.warn((Object)exception);
        }
        this.Fs.d(this.rC());
        this.EY.Bl();
    }

    @Override
    public void finish() {
        super.finish();
        if (this.Fp == ml.MULTIPLAYER_JOIN || this.Fp == ml.SINGLEPLAYER_JOIN) {
            Launch.showQuicklaunchLoadingScreen = false;
            yk yk2 = yk.imagePanels;
            if (yk2 == null) {
                return;
            }
            for (ye ye2 : yk2.mainImagePanels) {
                if (ye2.yR()) continue;
                ye2.yN();
            }
        }
    }
}

