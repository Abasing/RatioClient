/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.JM;
import net.badlion.a.JV;
import net.badlion.a.JX;
import net.badlion.a.JY;
import net.badlion.a.JZ;
import net.badlion.a.Jc;
import net.badlion.a.Jg;
import net.badlion.a.Ji;
import net.badlion.a.Ka;
import net.badlion.a.Kc;
import net.badlion.a.Kd;
import net.badlion.a.Kg;
import net.badlion.a.Kj;
import net.badlion.a.Kk;
import net.badlion.a.Kl;
import net.badlion.a.Ko;
import net.badlion.a.Kq;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gH;
import net.badlion.a.gI;
import net.badlion.a.gM;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yV;
import net.badlion.a.yc;
import net.badlion.a.zw;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ap;
import net.badlion.clientcommon.util.cc;
import net.badlion.clientcommon.util.co;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class zu<T extends zu<?>>
extends gH<T>
implements Kd {
    private static final Logger LOGGER = LogManager.getLogger(zu.class);
    public static boolean VT = true;
    private String VU;
    protected yM Hv;
    protected zu<?> VV;
    protected boolean VW;
    protected boolean VX;
    protected List<zu<?>> children = new ArrayList();
    protected Set<Kc> registeredEvents = EnumSet.noneOf(Kc.class);
    protected Set<Kc> VY = EnumSet.noneOf(Kc.class);
    protected boolean hidden;
    protected zw VZ;
    protected boolean Wa = false;
    private boolean Wb = true;
    private co<Boolean> Wc;
    public Ka Wd;
    protected Ka We;
    private boolean tH;
    public boolean tO;
    protected int Wf = 0;
    protected boolean Wg = true;
    protected final List<yV> Wh = new ArrayList<yV>();
    protected boolean Wi;
    protected boolean Wj;
    protected boolean Wk = false;
    protected Jc dd = null;

    public void init() {
        this.Br();
        gM<?> gM2 = this.nv();
        this.c(gM2);
        this.AR();
        if (this.VZ != null) {
            this.VZ.a(this);
            Kj kj2 = this.VZ.nk();
            Kj kj3 = this.VZ.nl();
            boolean bl2 = false;
            if (!(kj2 instanceof Ko)) {
                this.VZ.K(1.0f);
                bl2 = true;
            }
            if (!(kj3 instanceof Ko)) {
                this.VZ.L(1.0f);
                bl2 = true;
            }
            if (bl2) {
                this.VZ.nx();
            }
            this.VZ.init();
        } else {
            for (zu<?> zu2 : this.children) {
                zu2.init();
            }
        }
    }

    @Override
    public void no() {
        this.Br();
        this.Wd = null;
        if (this.sW == JZ.UNINITIALIZED) {
            this.init();
        }
        switch (this.sW) {
            case READY: {
                this.AP();
                boolean bl2 = this.AO();
                if (!bl2) break;
                this.setPositions();
                break;
            }
            case PARENT: {
                break;
            }
            case CHILD: {
                this.AP();
                this.AO();
                break;
            }
            case DONE: {
                if (this.VZ != null && this.VZ.ns() != JZ.DONE) {
                    this.VZ.AO();
                    this.VZ.setPositions();
                }
                this.AP();
            }
        }
    }

    private boolean AO() {
        if (this.VZ != null) {
            return this.VZ.AO();
        }
        return true;
    }

    private void AP() {
        for (zu<?> zu2 : this.getChildren()) {
            zu2.AR();
            zu2.no();
        }
    }

    @Override
    public void setPositions() {
        this.Br();
        super.setPositions();
        if (this.VZ != null) {
            if (this.sW == JZ.DONE) {
                this.VZ.setPositions();
            }
        } else {
            for (zu<?> zu2 : this.children) {
                zu2.setPositions();
            }
        }
    }

    @Override
    public void a(JZ jZ2) {
        if (jZ2 == JZ.DONE && this.VZ != null && this.VZ.ns() != JZ.DONE) {
            return;
        }
        if (jZ2 == JZ.DONE) {
            for (zu<?> zu2 : this.getChildren()) {
                if (zu2.ns() != JZ.PARENT) continue;
                return;
            }
        }
        if (!(jZ2 != JZ.READY || this.nk().isInitialized() && this.nl().isInitialized())) {
            return;
        }
        super.a(jZ2);
        if (this instanceof zw && this.sW == JZ.DONE) {
            this.VV.a(jZ2);
        }
    }

    public boolean AQ() {
        if (this.sW != JZ.DONE) {
            return false;
        }
        for (zu<?> zu2 : this.getChildren()) {
            if (zu2.AQ()) continue;
            return false;
        }
        return true;
    }

    public void d(Set<zu<?>> set) {
        this.Br();
        if (this.sW != JZ.DONE) {
            set.add(this);
        }
        if (this.VZ != null) {
            this.VZ.d(set);
        }
        for (zu<?> zu2 : this.children) {
            zu2.d(set);
        }
    }

    public void invalidateSizes() {
        JY jY2;
        this.Br();
        this.nk().invalidate();
        this.nl().invalidate();
        gM<?> gM2 = this.nv();
        JX jX2 = gM2.nm();
        if (jX2 != null) {
            jX2.invalidateSizes();
        }
        if ((jY2 = gM2.nn()) != null) {
            jY2.invalidateSizes();
        }
        if (this.VZ != null) {
            this.VZ.invalidateSizes();
        }
        this.a(JZ.UNINITIALIZED);
        for (zu<?> zu2 : this.children) {
            zu2.invalidateSizes();
        }
    }

    public void AR() {
        Kj kj2;
        if (this.sW == JZ.DONE || this.sW == JZ.READY) {
            return;
        }
        Kj kj3 = this.nk();
        if (!kj3.isInitialized() && !(kj3 instanceof Kk)) {
            if (kj3.Kz() == Kl.STANDALONE || kj3.Kz() == Kl.CHILDREN) {
                kj3.a(this.VV, this.Bg(), this, Kj.a.WIDTH);
            } else if (kj3.Kz() == Kl.PARENT) {
                kj2 = this.Bg();
                if (kj3 instanceof Kq && !((Kq)kj3).isHorizontal()) {
                    kj2 = this.Bh();
                }
                if (kj2 != null && kj2.isInitialized()) {
                    kj3.a(this.VV, this.Bg(), this, Kj.a.WIDTH);
                }
            }
        }
        if (kj3.isInitialized()) {
            this.setWidth(kj3.Ky());
        }
        if (!(kj2 = this.nl()).isInitialized()) {
            if (kj2.Kz() == Kl.STANDALONE || kj2.Kz() == Kl.CHILDREN) {
                kj2.a(this.VV, this.Bh(), this, Kj.a.HEIGHT);
            } else if (kj2.Kz() == Kl.PARENT) {
                Kj kj4 = this.Bh();
                if (kj2 instanceof Kq && ((Kq)kj2).isHorizontal()) {
                    kj4 = this.Bg();
                }
                if (kj4 != null && kj4.isInitialized()) {
                    kj2.a(this.VV, this.Bh(), this, Kj.a.HEIGHT);
                }
            }
        }
        if (kj2.isInitialized()) {
            this.x(kj2.Ky());
        }
        if (kj3 instanceof Kk && kj2.isInitialized()) {
            kj3.a(this.VV, this.Bg(), this, Kj.a.WIDTH);
            if (kj3.isInitialized()) {
                this.setWidth(kj3.Ky());
            }
        }
        if (kj3.isInitialized() && kj2.isInitialized() || this instanceof zw) {
            this.a(JZ.READY);
        } else if (kj3.Kz() == Kl.CHILDREN || kj2.Kz() == Kl.CHILDREN) {
            this.a(JZ.CHILD);
        } else if (kj3.Kz() == Kl.FLEX || kj2.Kz() == Kl.FLEX) {
            this.a(JZ.PARENT);
        }
    }

    public void AS() {
        this.Br();
        if (this.sW == JZ.DONE || this.sW == JZ.READY) {
            Kj kj2 = this.nk();
            Kj object = this.nl();
            if (kj2.Kz() == Kl.STANDALONE || object.Kz() == Kl.STANDALONE) {
                this.a(JZ.READY);
            } else if (kj2.Kz() == Kl.FLEX || object.Kz() == Kl.FLEX) {
                this.a(JZ.PARENT);
            } else if (kj2.Kz() == Kl.CHILDREN || object.Kz() == Kl.CHILDREN) {
                this.a(JZ.CHILD);
            } else if (kj2.Kz() == Kl.PARENT && object.Kz() == Kl.PARENT) {
                zu<?> zu2 = this.Bd();
                if (zu2 instanceof zw) {
                    zu2 = zu2.Bd();
                }
                if (zu2.ns() != JZ.READY) {
                    this.a(JZ.UNINITIALIZED);
                } else {
                    this.a(JZ.READY);
                }
            }
        }
        if (this.VZ != null) {
            this.VZ.AS();
        }
        for (zu zu3 : this.children) {
            zu3.AS();
        }
    }

    public void w(float f2, float f3) {
        this.Br();
        this.x = this.sU + f2;
        this.y = this.sV + f3;
        if (this.VZ != null) {
            this.VZ.w(f2, f3);
        }
        if (this.tO) {
            return;
        }
        List<zu<?>> list = this.children;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            list.get(i2).w(f2, f3);
        }
    }

    public void x(float f2, float f3) {
        this.Br();
        this.x += f2;
        this.y += f3;
        if (this.VZ != null) {
            this.VZ.x(f2, f3);
        }
        for (zu<?> zu2 : this.children) {
            zu2.x(f2, f3);
        }
    }

    public void moveTo(float f2, float f3) {
        this.Br();
        float f4 = f2 - this.x;
        float f5 = f3 - this.y;
        this.x = f2;
        this.y = f3;
        if (this.VZ != null) {
            this.VZ.moveTo(f2, f3);
        }
        for (zu<?> zu2 : this.children) {
            zu2.x(f4, f5);
        }
    }

    @Override
    public boolean a(Kc kc2) {
        if (this.tO) {
            return false;
        }
        if (this.Hv != null && this.Hv.zG() != null && this.Hv.zG().Dl() != null) {
            zu<?> zu2 = this.Hv.zG().Dl().BP();
            if (zu2.equals(this)) {
                return true;
            }
            if (zu2.z(this)) {
                return true;
            }
        }
        if (this.AZ() && !this.Wh.isEmpty() && kc2 == Kc.RENDER) {
            this.Wj = true;
            for (yV yV2 : this.Wh) {
                if (yV2.t(this) || !yV2.r(this)) continue;
                yV2.s(this);
            }
            this.Wj = false;
        }
        return !this.hidden;
    }

    @Override
    public void c(IR iR2) {
        if (this.Wk) {
            gI.te.JO().cS(false);
            gI.te.JN().cS(false);
        }
        this.b(iR2);
        this.We = null;
        if (this.Wd != null) {
            cc.V((int)this.Wd.x1, (int)this.Wd.y1, (int)(this.Wd.x2 - this.Wd.x1), (int)(this.Wd.y2 - this.Wd.y1));
            gI.td = this.Wd;
            this.tH = true;
            this.We = this.Wd;
        }
        if (this.dd != null) {
            JM.ano.a(this.dd.If());
            JM.ano.bf(this.dd.Ig());
            JM.ano.bg(this.dd.getRadius());
            JM.ano.r(this.x, this.y, this.width, this.height);
        }
    }

    @Override
    public void a(IR iR2) {
        if (this.Wc != null && this.Wc.get().booleanValue()) {
            aF.glTranslated(0.0, 0.0, 5.0);
            gI.tc += 5.0f;
            int n2 = 6;
            n2 = Math.round((float)n2 * db.getInstance().fu().hy().getScaleFactor());
            gI.b(this.x + this.width - (float)n2, this.y - (float)n2, (float)(n2 * 2), (float)(n2 * 2), (float)n2, new aCN(-65536));
            aF.glTranslated(0.0, 0.0, -5.0);
            gI.tc -= 5.0f;
        }
    }

    @Override
    public void nO() {
        if (this.tH) {
            this.tH = false;
            cc.bCY();
        }
        this.Wd = null;
        gI.td = null;
        if (this.Wk) {
            gI.te.JO().cS(true);
            gI.te.JN().cS(true);
        }
    }

    @Override
    public void J(boolean bl2) {
    }

    @Override
    public void tick() {
    }

    @Override
    public boolean a(int n2, int n3, int n4, Kd.a a2) {
        return false;
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        return false;
    }

    @Override
    public boolean n(int n2, int n3, int n4) {
        return false;
    }

    @Override
    public boolean aj(int n2) {
        return false;
    }

    @Override
    public void G(int n2, int n3) {
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        return false;
    }

    @Override
    public boolean d(char c2, int n2) {
        return false;
    }

    @Override
    public boolean e(char c2, int n2) {
        return false;
    }

    @Override
    public void o(int n2, int n3, int n4) {
    }

    @Override
    public gG.a B(int n2, int n3) {
        return null;
    }

    @Override
    public zu<?> nP() {
        return this;
    }

    @Override
    public boolean H(int n2, int n3) {
        float f2 = this.width;
        if (this.nv().ol()) {
            f2 = this.VV.width;
        }
        boolean bl2 = ap.b(n2, n3, (double)this.x, this.y, (double)f2, this.height);
        Ka ka2 = this.We;
        if (ka2 == null && this.VZ != null) {
            ka2 = this.VZ.We;
        }
        if (this.Wg) {
            if (this.tO) {
                return false;
            }
            zu<?> zu2 = this.VV;
            while (ka2 == null && zu2 != null && zu2.Wg) {
                ka2 = zu2.We;
                zu2 = zu2.VV;
            }
        }
        if (ka2 != null) {
            bl2 &= ap.b(n2, n3, (double)ka2.x1, ka2.y1, (double)(ka2.x2 - ka2.x1), ka2.y2 - ka2.y1);
        }
        return bl2;
    }

    public void k(yM yM2) {
        this.e(yM2, false);
    }

    public void e(yM yM2, boolean bl2) {
        this.Br();
        if (this.VW) {
            return;
        }
        if (yM2 == null) {
            if (!bl2 || this.VV.Hv == null) {
                return;
            }
            yM2 = this.VV.Hv;
        }
        for (Kc object : this.registeredEvents) {
            if (!this.VY.isEmpty() && !this.VY.contains((Object)object)) continue;
            yM2.a(this.Wf, object, this);
        }
        if (this.VZ != null) {
            this.VZ.e(yM2, true);
        }
        for (zu zu2 : this.children) {
            zu2.e(yM2, true);
        }
        this.Hv = yM2;
        this.VW = true;
        this.VX = bl2;
    }

    public void rE() {
        this.an(false);
    }

    public void an(boolean bl2) {
        this.Br();
        if (!this.VW) {
            return;
        }
        for (Kc object : this.registeredEvents) {
            if (bl2 && object == Kc.LOSE_FOCUS) {
                this.o(-1, -1, -1);
            }
            if (this.Hv == null) continue;
            this.Hv.b(this.Wf, object, this);
        }
        if (this.VZ != null) {
            this.VZ.an(true);
        }
        for (zu zu2 : this.children) {
            zu2.an(true);
        }
        this.VW = false;
        this.VX = bl2;
    }

    public boolean AT() {
        return this.VX;
    }

    protected final void c(Kc kc2) {
        this.registeredEvents.add(kc2);
    }

    protected final void a(Kc ... kcArray) {
        for (Kc kc2 : kcArray) {
            this.c(kc2);
        }
    }

    public void AU() {
        this.Br();
        if (this.Hv == null) {
            return;
        }
        for (Kc object : this.registeredEvents) {
            this.Hv.b(this.Wf, object, this);
        }
        for (Kc kc2 : this.registeredEvents) {
            if (!this.VY.isEmpty() && !this.VY.contains((Object)kc2)) continue;
            this.Hv.a(this.Wf, kc2, this);
        }
        if (this.VZ != null) {
            this.VZ.AU();
        }
        for (zu zu2 : this.children) {
            zu2.AU();
        }
    }

    public T b(Kc ... kcArray) {
        this.Br();
        this.VY.addAll(Arrays.asList(kcArray));
        if (this.VZ != null) {
            this.VZ.b(kcArray);
        }
        for (zu<?> zu2 : this.children) {
            zu2.b(kcArray);
        }
        return (T)this;
    }

    public T AV() {
        this.Br();
        this.VY.clear();
        if (this.VZ != null) {
            this.VZ.AV();
        }
        for (zu<?> zu2 : this.children) {
            zu2.AV();
        }
        return (T)this;
    }

    public final Set<Kc> AW() {
        return this.registeredEvents;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public T bj(boolean bl2) {
        return this.f(bl2, true);
    }

    public T f(boolean bl2, boolean bl3) {
        this.Br();
        if (this.hidden == bl2) {
            return (T)this;
        }
        this.hidden = bl2;
        if (this.Hv != null && !this.Hv.isClosed()) {
            this.J(!bl2);
        }
        if (bl3) {
            if (this.VZ != null) {
                this.VZ.bj(bl2);
            }
            for (zu<?> zu2 : this.children) {
                if (!zu2.Bo()) continue;
                zu2.bj(bl2);
            }
        }
        return (T)this;
    }

    public boolean AX() {
        return this.tO;
    }

    public T c(yV yV2) {
        this.Wh.add(yV2);
        return (T)this;
    }

    public T AY() {
        for (yV yV2 : this.Wh) {
            yV2.start();
        }
        return (T)this;
    }

    public T bk(boolean bl2) {
        this.Wi = bl2;
        return (T)this;
    }

    public boolean AZ() {
        dE dE2 = db.getInstance().fu();
        return !this.Wi && dE2.hK().isTrue();
    }

    public T a(zw.c c2, zw.d d2, zw.d d3) {
        return this.a(zw.b.ROW, c2, d2, d3);
    }

    public T a(zw.b b2, zw.c c2, zw.d d2, zw.d d3) {
        this.a(new JV(b2, c2, d2, d3));
        this.sZ = true;
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T bT(String string) {
        super.an(string);
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T c(String ... stringArray) {
        super.b(stringArray);
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T bU(String string) {
        super.ao(string);
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T Ba() {
        super.nw();
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T Bb() {
        this.Br();
        gM<?> gM2 = this.nv();
        JV jV2 = gM2.nT();
        if (jV2 != null) {
            if (this.VZ == null) {
                this.VZ = (zw)((zw)((zw)new zw(jV2).a(this)).bj(this.hidden)).o(1.0f, 1.0f);
                this.VZ.w(this);
            } else {
                this.VZ.b(jV2);
            }
            if (this.children.size() != 0) {
                this.VZ.l(this.children);
                this.children.clear();
            }
        } else if (!this.Wa && this.VZ != null) {
            if (this.VZ.getChildren().size() > 0) {
                this.l(new ArrayList(this.VZ.getChildren()));
            }
            this.VZ = null;
        }
        return (T)this;
    }

    public T c(Kj kj2, Kj kj3, Kj kj4, Kj kj5) {
        super.a(kj2, kj3, kj4, kj5);
        this.Bb();
        return (T)this;
    }

    @Override
    protected void b(IR iR2) {
        super.b(iR2);
        this.c(this.nv());
    }

    public T Bc() {
        return this.bl(true);
    }

    public T bl(boolean bl2) {
        this.Wb = bl2;
        return (T)this;
    }

    public zu<?> Bd() {
        return this.VV;
    }

    public void w(zu<?> zu2) {
        this.VV = zu2;
        if (this.Wb) {
            this.a((gH<?>)this.VV);
        }
        if (zu2.tO && !this.tO) {
            this.nR();
        }
    }

    public float Be() {
        if (this.VV == null) {
            return 0.0f;
        }
        return this.VV.getWidth();
    }

    public float Bf() {
        if (this.VV == null) {
            return 0.0f;
        }
        return this.VV.getHeight();
    }

    @VisibleForTesting
    public Kj Bg() {
        if (this.VV == null) {
            return null;
        }
        if (this.VV instanceof zw) {
            return this.VV.Bg();
        }
        return this.VV.nk();
    }

    @VisibleForTesting
    public Kj Bh() {
        if (this.VV == null) {
            return null;
        }
        if (this.VV instanceof zw) {
            return this.VV.Bh();
        }
        return this.VV.nl();
    }

    public T x(zu<?> zu2) {
        this.Br();
        if (this.VZ != null) {
            this.VZ.x(zu2);
        } else {
            this.children.remove(zu2);
        }
        return (T)this;
    }

    public T Bi() {
        this.Br();
        this.getChildren().clear();
        return (T)this;
    }

    public T y(zu<?> zu2) {
        this.Br();
        if (zu2 != null) {
            if (zu2.getLayer() == 0) {
                zu2.aH(this.Wf);
            }
            if (this.VZ != null) {
                this.VZ.y(zu2);
            } else {
                zu2.w(this);
                this.children.add(zu2);
            }
        }
        return (T)this;
    }

    public T a(int n2, zu<?> zu2) {
        this.Br();
        if (zu2 != null) {
            if (zu2.getLayer() == 0) {
                zu2.aH(this.Wf);
            }
            if (this.VZ != null) {
                this.VZ.a(n2, zu2);
            } else {
                zu2.w(this);
                this.children.add(n2, zu2);
            }
        }
        return (T)this;
    }

    public T d(zu<?> ... zuArray) {
        if (zuArray == null) {
            return (T)this;
        }
        for (zu<?> zu2 : zuArray) {
            this.y(zu2);
        }
        return (T)this;
    }

    public T l(Collection<? extends zu<?>> collection) {
        for (zu<?> zu2 : collection) {
            this.y(zu2);
        }
        return (T)this;
    }

    public List<zu<?>> getChildren() {
        this.Br();
        if (this.VZ != null) {
            return this.VZ.getChildren();
        }
        return this.children;
    }

    public void f(float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        this.Br();
        if (this.VV != null && this.VV.tO) {
            return;
        }
        boolean bl2 = this.tO;
        this.tO = false;
        if (this.Hv != null && this.Hv.zG() != null && this.Hv.zG().Dl() != null && this.Hv.zG().Dl().BP().equals(this)) {
            return;
        }
        float f10 = Math.round(this.x);
        float f11 = Math.round(this.y);
        float f12 = Math.round(this.x + this.width);
        float f13 = Math.round(this.y + this.height);
        if ((f2 >= f12 || f4 <= f10 || f3 >= f13 || f5 <= f11) && !this.Bk()) {
            this.tO = this.Bo();
            if (!bl2) {
                this.nR();
            }
            return;
        }
        if (f2 > f10 || f4 < f12 || f3 > f11 || f5 < f13) {
            this.Wd = new Ka(f2, f3, f4, f5);
        }
        if (this.Wd != null) {
            f9 = this.Wd.x1;
            f8 = this.Wd.y1;
            f7 = this.Wd.x2;
            f6 = this.Wd.y2;
        } else {
            f9 = f10;
            f8 = f11;
            f7 = f12;
            f6 = f13;
        }
        if (this.VZ != null) {
            this.VZ.f(f9, f8, f7, f6);
        }
        if (bl2) {
            float f14 = this.x - this.sU;
            float f15 = this.y - this.sV;
            for (zu<?> zu2 : this.children) {
                zu2.w(f14, f15);
            }
        }
        for (zu<?> zu3 : this.children) {
            zu3.f(f9, f8, f7, f6);
        }
    }

    protected void nR() {
        this.tO = this.Bo();
        if (this.VZ != null) {
            this.VZ.nR();
        } else {
            for (zu<?> zu2 : this.children) {
                zu2.nR();
            }
        }
    }

    public void nL() {
        this.Br();
        this.tO = false;
        this.Wd = null;
        if (this.VZ != null) {
            this.VZ.nL();
        }
        for (zu<?> zu2 : this.children) {
            zu2.nL();
        }
    }

    public zw Bj() {
        return this.VZ;
    }

    public T aH(int n2) {
        return this.g(n2, false);
    }

    public T g(int n2, boolean bl2) {
        this.Br();
        if (this.Wf == n2) {
            return (T)this;
        }
        yM yM2 = this.Hv;
        if (yM2 != null) {
            this.rE();
        }
        int n3 = n2 - this.Wf;
        this.Wf = n2;
        for (zu<?> zu2 : this.children) {
            if (zu2.getLayer() == 0) {
                zu2.g(n2, bl2);
                continue;
            }
            if (!bl2) continue;
            zu2.g(zu2.getLayer() + n3, true);
        }
        if (this.VZ != null) {
            this.VZ.g(n2, bl2);
        }
        if (yM2 != null) {
            this.k(yM2);
        }
        return (T)this;
    }

    public int getLayer() {
        return this.Wf;
    }

    public boolean isRegistered() {
        return this.VW;
    }

    public boolean Bk() {
        boolean bl2 = false;
        for (yV yV2 : this.Wh) {
            if (yV2.Ap()) continue;
            bl2 = true;
        }
        return bl2;
    }

    public void Bl() {
        this.bm(false);
    }

    public void bm(boolean bl2) {
        this.Br();
        if (this.nk() instanceof Kg || this.nl() instanceof Kg) {
            zu<?> zu2 = this.Bd();
            if (zu2 instanceof zw) {
                zu2 = zu2.Bd();
            }
            zu2.bm(bl2);
            return;
        }
        this.AS();
        this.init();
        zu<?> zu3 = this;
        if (!bl2) {
            while (zu3.Bd() != null) {
                zu3 = zu3.Bd();
            }
        }
        int n2 = 0;
        while (!zu3.AQ()) {
            zu3.no();
            if (++n2 != 20) continue;
            db.jp.b(() -> {
                if (db.minecraft.kA() == null) {
                    db.getInstance().fI().l(yc.class);
                } else {
                    db.getInstance().fI().zW();
                }
                db.getInstance().fI().a((yM)new qk(LC.b("Something is broken!", new Object[0]), LC.b("A developer made a mistake and this menu isn't openable!", new Object[0]), LC.b("Confirm", new Object[0]), null, null), true);
            }, 100L);
            LOGGER.catching((Throwable)new RuntimeException("Menu Failed To Load"));
            HashSet hashSet = new HashSet();
            zu3.d(hashSet);
            for (zu zu4 : hashSet) {
                StringBuilder stringBuilder = new StringBuilder();
                for (String string : zu4.getClasses()) {
                    stringBuilder.append(string).append(" ");
                }
                LOGGER.error("Element: " + zu4.getClass().getSimpleName() + " is stuck in state: " + zu4.ns().name() + " with classes: " + stringBuilder);
            }
            return;
        }
        zu3.setPositions();
        this.nL();
    }

    protected int Bm() {
        return yQ.aD(db.minecraft.kY());
    }

    protected int Bn() {
        return yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
    }

    protected void c(gM<?> gM2) {
        if (this.nk() == null || this.nl() == null) {
            throw new RuntimeException("Invalid object (" + this + ") being created missing width: " + gM2.nk() + " or height " + gM2.nl());
        }
        if (gM2.nm() != null) {
            gM2.nm().o(this.VV);
        }
        if (gM2.nn() != null) {
            gM2.nn().b(this.Bg(), this.Bh());
        }
        if (gM2.nV() != null && gM2.nV().nm() != null) {
            gM2.nV().nm().o(this.VV);
        }
    }

    public void zJ() {
        this.Br();
        for (zu<?> zu2 : this.children) {
            zu2.zJ();
        }
        this.nx();
    }

    public boolean z(zu<?> zu2) {
        if (this.getChildren().contains(zu2)) {
            return true;
        }
        for (zu<?> zu3 : this.getChildren()) {
            if (!zu3.z(zu2)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void nQ() {
        this.Br();
        if (this.VZ != null) {
            this.VZ.nQ();
        } else {
            for (zu<?> zu2 : this.children) {
                zu2.nQ();
            }
        }
    }

    public void a(Jg jg2, Ji ji2) {
        if (!this.registeredEvents.contains((Object)Kc.RENDER)) {
            throw new RuntimeException("An element is trying to render an outline but doesn't have render registered");
        }
        if (jg2 != null && jg2.Iu()) {
            if (ji2 != null && ji2.IA()) {
                jg2.q(ji2.IC() ? ji2.IG() : 0.0f, ji2.ID() ? ji2.IH() : 0.0f, ji2.IF() ? ji2.IJ() : 0.0f, ji2.IE() ? ji2.II() : 0.0f);
            }
            float f2 = this.width;
            if (this.VV != null && this.nv().ol()) {
                f2 = this.VV.width;
            }
            if (jg2.It()) {
                gI.a(this.x, this.y, f2, this.height, jg2);
            } else {
                float f3 = jg2.Ij();
                gI.a(this.x - f3, this.y - f3, f2 + f3 * 2.0f, this.height + f3 * 2.0f, jg2);
            }
        }
    }

    public boolean Bo() {
        return this.Wg;
    }

    public T bn(boolean bl2) {
        this.Wg = bl2;
        return (T)this;
    }

    public T c(co<Boolean> co2) {
        this.Wc = co2;
        return (T)this;
    }

    public T bo(boolean bl2) {
        this.Wk = bl2;
        return (T)this;
    }

    public String Bp() {
        return this.VU;
    }

    public T bV(String string) {
        this.VU = string;
        return (T)this;
    }

    public Jc Bq() {
        return this.dd;
    }

    public T a(Jc jc2) {
        if (jc2 == null) {
            return (T)this;
        }
        if (this.VU != null && !db.getInstance().fu().R(this.VU) && jc2.Ii()) {
            return (T)this;
        }
        if (this.dd == null) {
            this.aH(this.Wf + 1);
        }
        this.dd = jc2;
        return (T)this;
    }

    protected void Br() {
        if (!db.minecraft.isMainThread() && VT) {
            RuntimeException runtimeException = new RuntimeException("You cannot change the menu like this asynchronous!");
            LOGGER.catching((Throwable)runtimeException);
            throw runtimeException;
        }
    }

    @Override
    public /* synthetic */ gH nw() {
        return this.Ba();
    }

    @Override
    public /* synthetic */ gH ao(String string) {
        return this.bU(string);
    }

    @Override
    public /* synthetic */ gH b(String[] stringArray) {
        return this.c(stringArray);
    }

    @Override
    public /* synthetic */ gH an(String string) {
        return this.bT(string);
    }

    @Override
    public /* synthetic */ gM a(Kj kj2, Kj kj3, Kj kj4, Kj kj5) {
        return this.c(kj2, kj3, kj4, kj5);
    }
}

