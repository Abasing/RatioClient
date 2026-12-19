/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.axs;
import net.badlion.a.axu;
import net.badlion.a.axv;
import net.badlion.a.axx;
import net.badlion.a.axy;
import net.badlion.a.db;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ap;
import net.badlion.clientcommon.util.az;

public class axr
extends bF {
    private transient int clL = W.S(255, 95, 99, 110);
    private transient int clM = W.S(255, 255, 255, 255);
    private transient int clN = W.S(255, 30, 215, 96);
    private transient axs clO;
    private transient BufferedImage clP;
    private transient auh aUF = new auh(this);
    private transient boolean clQ = false;
    private transient boolean clR = false;
    private static boolean eP = false;
    private transient axv clS;
    private transient axy clT;
    private transient axu clU;
    private transient axx clV;
    @aBP
    private aCN backgroundColor = new aCN(W.S(159, 29, 29, 29));
    @aBP
    private az fancyFont = new az(true);

    public axr() {
        super(LC.cW("Music"), LC.cW("Play your music through the Badlion Client!"), false, new Yv[0]);
        this.iconDimension = new aU(51, 60);
        this.clU = new axu();
        this.clV = new axx();
        this.clS = new axv(this);
        this.clT = new axy();
    }

    @Override
    public void init() {
        this.setShowInModslist(false);
    }

    @Override
    public void reset() {
        this.backgroundColor = new aCN(W.S(159, 29, 29, 29));
        this.fancyFont.setValue(true);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
    }

    public axx blp() {
        return this.clV;
    }

    public axu blq() {
        return this.clU;
    }

    public axy blr() {
        return this.clT;
    }

    public boolean bls() {
        return this.clQ;
    }

    public boolean blt() {
        return this.clR;
    }

    public void k(BufferedImage bufferedImage) {
        if (bufferedImage == null) {
            this.clO = null;
            this.clP = null;
        } else {
            this.clP = bufferedImage;
        }
    }

    private String aw(double d2) {
        int n2 = (int)d2;
        int n3 = (n2 /= 1000) % 60;
        int n4 = (n2 /= 60) % 60;
        if ((n2 /= 60) == 0) {
            return n4 + ":" + (n3 < 10 ? "0" + n3 : Integer.valueOf(n3));
        }
        int n5 = n2 % 60;
        return n5 + ":" + (n4 < 10 ? "0" + n4 : Integer.valueOf(n4)) + ":" + (n3 < 10 ? "0" + n3 : Integer.valueOf(n3));
    }

    private String B(String string, int n2) {
        int n3;
        if (string == null) {
            return "";
        }
        String string2 = string.substring(0, n2);
        if (string.charAt(n2) != ' ' && (n3 = string2.lastIndexOf(" ")) != -1) {
            string2 = string2.substring(0, n3);
        }
        if (string.length() != string2.length()) {
            string2 = string2 + "...";
        }
        return string2;
    }

    private boolean l(int n2, int n3, int n4, int n5, int n6, int n7) {
        n4 = (int)((double)n4 * this.getScaleX());
        n5 = (int)((double)n5 * this.getScaleY());
        n6 = (int)((double)n6 * this.getScaleX());
        n7 = (int)((double)n7 * this.getScaleY());
        return ap.l(n2, n3, n4 += this.getX(), n5 += this.getY(), n6, n7);
    }

    private boolean bL(int n2, int n3) {
        return ap.l(n2, n3, this.getX(), this.getY(), (int)(457.0 * this.getScaleX()), (int)(80.0 * this.getScaleY()));
    }

    private boolean blu() {
        return this.clV.premium && this.clV.cmB;
    }

    public static void a(WJ wJ2, int n2, int n3, int n4, int n5) {
        db.minecraft.UM().q(wJ2);
        db.iW.adZ();
        db.iW.aW(770, 771);
        db.iY.b(n2, n3, n4, n5, n4, n5, n4, n5);
    }

    public static void a(WJ wJ2, int n2, int n3, int n4, int n5, int n6, int n7) {
        db.jl.a(wJ2);
        db.iW.adZ();
        db.iW.aW(776, 1);
        db.iY.c(n2, n3, 0.0f, 0.0f, n6, n7, n4, n5, n6, n7);
    }

    public static boolean isDragging() {
        return eP;
    }
}

