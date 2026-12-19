/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UT;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.awF;
import net.badlion.a.db;

public class axa
implements awF {
    private static final Vg cls = db.minecraft.UW().b(UX.GRASS);
    private Vg clt;
    private final XX[][][] clu;
    private final List<UT> clv = new ArrayList<UT>();
    private final List<UI> bEC = new ArrayList<UI>();
    private final int width;
    private final int height;
    private final int length;
    private String author;

    public axa(Vg vg2, int n2, int n3, int n4) {
        this(vg2, n2, n3, n4, "");
    }

    public axa(Vg vg2, int n2, int n3, int n4, String string) {
        if (string == null) {
            throw new IllegalArgumentException("Author cannot be null");
        }
        this.clt = vg2;
        this.clu = new XX[n2][n3][n4];
        this.width = n2;
        this.height = n3;
        this.length = n4;
        this.author = string;
    }

    @Override
    public XX k(Xk xk2) {
        XX xX2 = null;
        if (this.K(xk2)) {
            int n2 = xk2.getX();
            int n3 = xk2.getY();
            int n4 = xk2.getZ();
            xX2 = this.clu[n2][n3][n4];
        }
        return xX2 != null ? xX2 : db.minecraft.UW().d(UX.AIR);
    }

    @Override
    public boolean a(Xk xk2, XX xX2) {
        if (!this.K(xk2)) {
            return false;
        }
        int n2 = xk2.getX();
        int n3 = xk2.getY();
        int n4 = xk2.getZ();
        this.clu[n2][n3][n4] = xX2;
        return true;
    }

    @Override
    public UT l(Xk xk2) {
        for (UT uT2 : this.clv) {
            if (!uT2.ZB().equals(xk2)) continue;
            return uT2;
        }
        return null;
    }

    @Override
    public List<UT> bkN() {
        return this.clv;
    }

    @Override
    public void a(Xk xk2, UT uT2) {
        if (!this.K(xk2)) {
            return;
        }
        this.J(xk2);
        if (uT2 != null) {
            this.clv.add(uT2);
        }
    }

    @Override
    public void J(Xk xk2) {
        Iterator<UT> iterator = this.clv.iterator();
        while (iterator.hasNext()) {
            UT uT2 = iterator.next();
            if (!uT2.ZB().equals(xk2)) continue;
            iterator.remove();
        }
    }

    @Override
    public List<UI> getEntities() {
        return this.bEC;
    }

    @Override
    public void ag(UI uI2) {
        if (uI2 == null || uI2.WI() == null || uI2 instanceof UP) {
            return;
        }
        for (UI uI3 : this.bEC) {
            if (!uI2.WI().equals(uI3.WI())) continue;
            return;
        }
        this.bEC.add(uI2);
    }

    @Override
    public void ah(UI uI2) {
        if (uI2 == null || uI2.WI() == null) {
            return;
        }
        Iterator<UI> iterator = this.bEC.iterator();
        while (iterator.hasNext()) {
            UI uI3 = iterator.next();
            if (!uI2.WI().equals(uI3.WI())) continue;
            iterator.remove();
        }
    }

    @Override
    public Vg getIcon() {
        return this.clt;
    }

    @Override
    public void ao(Vg vg2) {
        this.clt = vg2 != null ? vg2 : cls.aaL();
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getLength() {
        return this.length;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    private boolean K(Xk xk2) {
        int n2 = xk2.getX();
        int n3 = xk2.getY();
        int n4 = xk2.getZ();
        return n2 >= 0 && n3 >= 0 && n4 >= 0 && n2 < this.width && n3 < this.height && n4 < this.length;
    }

    @Override
    public String amY() {
        return this.author;
    }

    @Override
    public void eT(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Author cannot be null");
        }
        this.author = string;
    }
}

