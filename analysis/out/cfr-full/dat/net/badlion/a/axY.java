/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Random;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.axA;
import net.badlion.a.axB;
import net.badlion.a.axz;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class axy {
    private static final Logger LOGGER = LogManager.getLogger(axy.class);
    private int cmC = 0;
    private Random random = new Random();

    public void gJ(boolean bl2) {
        axB axB2 = new axB();
        axB2.type = "shuffle";
        axB2.cmz = bl2;
        this.a(axB2, LC.cW("change shuffle"));
    }

    public void blz() {
        axB axB2 = new axB();
        axB2.type = "previous";
        this.a(axB2, LC.cW("go to previous song"));
    }

    public void next() {
        axB axB2 = new axB();
        axB2.type = "skip";
        this.a(axB2, LC.cW("skip to next song"));
    }

    public void gK(boolean bl2) {
        if (bl2) {
            axB axB2 = new axB();
            axB2.type = "start_music";
            this.a(axB2, LC.cW("unpause"));
        } else {
            axB axB3 = new axB();
            axB3.type = "stop_music";
            this.a(axB3, LC.cW("pause"));
        }
    }

    public void kX(String string) {
        axB axB2 = new axB();
        axB2.type = "repeat";
        axB2.cmy = string;
        this.a(axB2, LC.cW("change repeat status"));
    }

    public void ht(int n2) {
        axB axB2 = new axB();
        axB2.type = "volume";
        axB2.volume = n2;
        this.a(axB2, LC.cW("change volume"));
    }

    public void seek(int n2) {
        axB axB2 = new axB();
        axB2.type = "seek";
        axB2.cmG = n2;
        this.a(axB2, LC.cW("seek"));
    }

    public void blA() {
        this.cmC = this.random.nextInt(10000);
        db.jp.l(new axz(this));
    }

    private void a(axB axB2, String string) {
        axB2.cmH = this.cmC = this.random.nextInt(10000);
        db.jp.l(new axA(this, axB2, string));
    }

    private void kY(String string) {
        db.getInstance().fJ().a(new aHI().lM(LC.b("Spotify Error", new Object[0])).lN(string).a(aHH.a.ERROR).byS());
    }

    public int blB() {
        return this.cmC;
    }

    static /* synthetic */ int a(axy axy2) {
        return axy2.cmC;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ void a(axy axy2, String string) {
        axy2.kY(string);
    }
}

