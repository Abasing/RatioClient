/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import net.badlion.a.Ah;
import net.badlion.a.IR;
import net.badlion.a.Iq;
import net.badlion.a.JX;
import net.badlion.a.JY;
import net.badlion.a.JZ;
import net.badlion.a.Jj;
import net.badlion.a.Kj;
import net.badlion.a.Kp;
import net.badlion.a.Ku;
import net.badlion.a.Kw;
import net.badlion.a.MT;
import net.badlion.a.db;
import net.badlion.a.gM;
import net.badlion.a.zw;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class gH<T extends gH<?>>
extends gM<T> {
    private static final Logger LOGGER = LogManager.getLogger(gH.class);
    private static final Kw sS = new Ku(0.0f);
    public static final Kj sT = new Kp(0.0f);
    public float x;
    public float y;
    protected float sU;
    protected float sV;
    public float width;
    public float height;
    protected JZ sW = JZ.UNINITIALIZED;
    protected gH<?> sX;
    private final LinkedHashSet<String> sY = new LinkedHashSet();
    protected boolean sZ = true;
    private gM<?> ta = null;

    public abstract void a(IR var1);

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public void setWidth(float f2) {
        if (this.width != f2) {
            this.width = f2;
            if (this.sW == JZ.DONE) {
                this.a(JZ.READY);
            }
        }
    }

    public void x(float f2) {
        if (this.height != f2) {
            this.height = f2;
            if (this.sW == JZ.DONE) {
                this.a(JZ.READY);
            }
        }
    }

    @Override
    public Kw ni() {
        gM<?> gM2 = this.nv();
        Kw kw2 = gM2.equals(this) ? super.ni() : gM2.ni();
        if (kw2 == null) {
            kw2 = sS;
        }
        return kw2;
    }

    @Override
    public Kw nj() {
        gM<?> gM2 = this.nv();
        Kw kw2 = gM2.equals(this) ? super.nj() : gM2.nj();
        if (kw2 == null) {
            kw2 = sS;
        }
        return kw2;
    }

    @Override
    public Kj nk() {
        gM<?> gM2 = this.nv();
        Kj kj2 = gM2.equals(this) ? super.nk() : gM2.nk();
        if (kj2 == null) {
            kj2 = sT;
        }
        return kj2;
    }

    @Override
    public Kj nl() {
        gM<?> gM2 = this.nv();
        Kj kj2 = gM2.equals(this) ? super.nl() : gM2.nl();
        if (kj2 == null) {
            kj2 = sT;
        }
        return kj2;
    }

    @Override
    public JX nm() {
        gM<?> gM2 = this.nv();
        JX jX2 = gM2.equals(this) ? super.nm() : gM2.nm();
        return jX2;
    }

    @Override
    public JY nn() {
        gM<?> gM2 = this.nv();
        JY jY2 = gM2.equals(this) ? super.nn() : gM2.nn();
        return jY2;
    }

    public T a(gH<?> gH2) {
        this.sX = gH2;
        return (T)this;
    }

    public void no() {
    }

    public float np() {
        if (this.sX == null) {
            return this.ni().a(this, db.minecraft.UH(), Kj.a.WIDTH);
        }
        return this.sX.sU + this.ni().a(this, db.minecraft.UH(), Kj.a.WIDTH);
    }

    public float nq() {
        if (this.sX == null) {
            return this.nj().a(this, db.minecraft.UI(), Kj.a.HEIGHT);
        }
        return this.sX.sV + this.nj().a(this, db.minecraft.UI(), Kj.a.HEIGHT);
    }

    public void nr() {
        Kj kj2 = this.nk();
        Kj kj3 = this.nl();
        if (kj2.isInitialized()) {
            this.width = kj2.Ky();
        }
        if (kj3.isInitialized()) {
            this.height = kj3.Ky();
        }
        if (kj2.isInitialized() && kj3.isInitialized()) {
            this.a(JZ.READY);
        }
    }

    public void a(JZ jZ2) {
        this.sW = jZ2;
    }

    public JZ ns() {
        return this.sW;
    }

    public void setPositions() {
        if (this.sW != JZ.READY && this.sW != JZ.DONE) {
            return;
        }
        gH<?> gH2 = this.sX;
        if (gH2 instanceof zw) {
            gH2 = gH2.sX;
        }
        if (gH2 != null && gH2.ns() != JZ.DONE) {
            return;
        }
        if (this instanceof zw && !((zw)this).Bv()) {
            return;
        }
        this.x = this.np();
        this.y = this.nq();
        this.sU = this.x;
        this.sV = this.y;
        this.a(JZ.DONE);
    }

    public float nt() {
        return this.sU;
    }

    public float nu() {
        return this.sV;
    }

    public gM<?> nv() {
        if (this.ta == null) {
            this.sZ = true;
        }
        if (this.sZ) {
            this.b(db.getInstance().fI().zX().HX());
        }
        return this.ta;
    }

    public List<String> getClasses() {
        return new ArrayList<String>(this.sY);
    }

    public T an(String string) {
        this.sY.addAll(Arrays.asList(string.split(" ")));
        this.sZ = true;
        return (T)this;
    }

    public T f(List<String> list) {
        this.sY.addAll(list);
        this.sZ = true;
        return (T)this;
    }

    public T b(String ... stringArray) {
        this.sY.addAll(Arrays.asList(stringArray));
        this.sZ = true;
        return (T)this;
    }

    public T ao(String string) {
        for (String string2 : string.split(" ")) {
            this.sY.remove(string2);
        }
        this.sZ = true;
        return (T)this;
    }

    public T nw() {
        this.sY.clear();
        this.sZ = true;
        return (T)this;
    }

    public T nx() {
        this.sZ = true;
        this.b(db.getInstance().fI().zX().HX());
        return (T)this;
    }

    /*
     * WARNING - void declaration
     */
    protected void b(IR iR2) {
        if (this.sZ) {
            void var4_7;
            StringBuilder stringBuilder = new StringBuilder();
            for (String object2 : this.sY) {
                stringBuilder.append(object2).append(" ");
            }
            Object object3 = null;
            Object var4_5 = null;
            if (this.ta != null) {
                object3 = this.ta.tW;
                Kj kj2 = this.ta.tX;
            }
            this.nS();
            gH gH2 = iR2.cC(stringBuilder.toString());
            if (gH2 != null) {
                this.b(gH2);
            } else {
                gH2 = this;
            }
            this.a(gH2);
            this.ta = gH2;
            if (object3 != null && object3.equals(this.ta.tW) && ((Kj)object3).isInitialized()) {
                gH2.tW = object3;
            }
            if (var4_7 != null && var4_7.equals(this.ta.tX) && var4_7.isInitialized()) {
                gH2.tX = var4_7;
            }
            this.sZ = false;
        }
    }

    protected void a(gM<?> gM2) {
        if (gM2.guiFont == null) {
            gM2.guiFont = MT.OPEN_SANS_BOLD;
        }
        if (gM2.color == null) {
            gM2.color = gM.DEFAULT_COLOR;
        }
        if (gM2.textData == null) {
            gM2.textData = gM.tP;
        }
        if (gM2.roundingData == null) {
            gM2.roundingData = gM.tQ;
        }
        if (gM2.outlineData == null) {
            gM2.outlineData = gM.tR;
        }
        if (!(gM2.nT() == null || this instanceof zw || gM2.nT().Bx() != zw.d.SCROLL && gM2.nT().Bw() != zw.d.SCROLL)) {
            Jj jj2 = gM2.nV();
            if (jj2 == null) {
                try {
                    gM2.scrollbarData = tT.IR();
                }
                catch (CloneNotSupportedException cloneNotSupportedException) {
                    LOGGER.catching((Throwable)cloneNotSupportedException);
                }
                gM2.E(6.0f);
                gM2.B(8.0f);
            } else if (jj2.nm() == null) {
                gM2.B(8.0f);
                gM2.E(6.0f);
            }
        }
        if (this instanceof Iq && gM2.sliderData == null) {
            gM2.sliderData = gM.tS;
        }
        if (this instanceof Ah) {
            if (gM2.uo == null) {
                gM2.uo = Ah.a.ZERO;
            }
            if (gM2.un == null) {
                gM2.un = Ah.a.ZERO;
            }
        }
    }

    public String toString() {
        return this.getClass().getSimpleName() + "(classes=" + this.sY + ")";
    }
}

