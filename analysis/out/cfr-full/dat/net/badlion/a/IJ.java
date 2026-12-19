/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.IR;
import net.badlion.a.Jg;
import net.badlion.a.Ji;
import net.badlion.a.Kc;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gM;
import net.badlion.a.yX;
import net.badlion.a.yZ;
import net.badlion.a.zc;
import net.badlion.a.zd;
import net.badlion.clientcommon.util.ap;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector2i;

public class IJ<T extends IJ<?>>
extends Ab<IJ<T>>
implements zd {
    private static final int all = 5;
    private static final int alm = 10;
    protected a aln = a.LEFT;
    protected boolean alo = false;
    protected boolean alp = true;
    protected boolean alq = false;
    protected boolean alr = false;
    protected boolean als = false;
    protected int padding = 14;
    private final Vector2i alt = new Vector2i(-1, -1);
    private final MutableInt alu = new MutableInt(0);
    private float opacity = 1.0f;

    public IJ() {
        this.a(Kc.RENDER, Kc.MOUSE_HOVER, Kc.TICK, Kc.MOUSE_MOVE);
        this.bT("hover-tooltip");
        this.aH(6);
        this.Wg = false;
    }

    @Override
    public void init() {
        super.init();
        if (this.alp) {
            this.GD();
        }
        if (!this.alq) {
            this.bj(true);
        }
    }

    @Override
    public void no() {
        super.no();
        if (this.alp) {
            this.GD();
        }
    }

    @Override
    public boolean a(Kc kc2) {
        if (kc2 == Kc.TICK) {
            return true;
        }
        return super.a(kc2);
    }

    @Override
    public void a(IR iR2) {
        if (this.aln.withMouse || this.alq) {
            this.GD();
        }
        super.a(iR2);
    }

    @Override
    public void tick() {
        super.tick();
        int n2 = this.Bm();
        int n3 = this.Bn();
        boolean bl2 = false;
        if (!this.alt.equals(-1, -1) && !this.als) {
            int n4 = 100;
            boolean bl3 = bl2 = this.alt.distanceSquared(n2, n3) > (long)n4;
        }
        if (!bl2 && this.aj(n2, n3)) {
            this.alu.increment();
            if ((this.alu.getValue() > 5 || this.als) && this.cE(true)) {
                this.alt.set(n2, n3);
            }
        } else {
            this.alt.set(-1, -1);
            this.alu.setValue(0);
            this.cE(false);
        }
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
        if (this.Wj) {
            super.f(f2, f3, f4, f5);
        }
    }

    @Override
    public void x(float f2, float f3) {
    }

    @Override
    public void moveTo(float f2, float f3) {
    }

    @Override
    public void w(float f2, float f3) {
    }

    private boolean aj(int n2, int n3) {
        boolean bl2;
        boolean bl3 = bl2 = !this.Bd().isHidden() && this.Bd().H(n2, n3);
        if (!bl2 && this.alo && this.alr) {
            float f2 = this.x;
            float f3 = this.y;
            float f4 = this.width;
            float f5 = this.height;
            switch (this.aln) {
                case UP: {
                    f3 -= 15.0f;
                    break;
                }
                case DOWN: {
                    f5 += 15.0f;
                    break;
                }
                case LEFT: {
                    f2 -= 15.0f;
                    break;
                }
                case RIGHT: {
                    f4 += 15.0f;
                }
            }
            bl2 = ap.b(n2, n3, (double)f2, f3, (double)f4, f5);
        }
        return bl2;
    }

    private boolean cE(boolean bl2) {
        if (this.alq) {
            return false;
        }
        if (this.alo != bl2) {
            this.alo = bl2;
            this.bj(!bl2);
            if (bl2) {
                if (this.alp) {
                    this.GD();
                }
                this.c(new yZ(300L, 100L));
                this.c(new yX(zc.CENTER, 150L, 8));
                this.AY();
            }
            return true;
        }
        return false;
    }

    private void GD() {
        float f2 = 0.0f;
        float f3 = 0.0f;
        int n2 = this.Bm();
        int n3 = this.Bn();
        int n4 = 10;
        int n5 = 22;
        float f4 = db.minecraft.UH();
        float f5 = db.minecraft.UI();
        switch (this.aln) {
            case UP: {
                f2 = this.Bd().x + this.Bd().width / 2.0f - this.width / 2.0f;
                f3 = this.Bd().y + this.Bd().height + (float)this.padding;
                break;
            }
            case DOWN: {
                f2 = this.Bd().x + this.Bd().width / 2.0f - this.width / 2.0f;
                f3 = this.Bd().y - this.height - (float)this.padding;
                break;
            }
            case LEFT: {
                f2 = this.Bd().x + this.Bd().width + (float)this.padding;
                f3 = this.Bd().y + this.Bd().height / 2.0f - this.height / 2.0f;
                break;
            }
            case RIGHT: {
                f2 = this.Bd().x - this.width - (float)this.padding;
                f3 = this.Bd().y + this.Bd().height / 2.0f - this.height / 2.0f;
                break;
            }
            case MOUSE_TOP: {
                f2 = n2 + n4;
                f3 = (float)n3 - this.height - (float)n4;
                break;
            }
            case MOUSE_BOTTOM: {
                f2 = n2 + n4;
                f3 = n3 + n5;
                break;
            }
            case MOUSE_LEFT: {
                f2 = (float)n2 - this.width - (float)(n4 * 2);
                f3 = (float)n3 - this.height / 2.0f;
                break;
            }
            case MOUSE_RIGHT: {
                f2 = n2 + n4 * 2;
                f3 = (float)n3 - this.height / 2.0f;
            }
        }
        if (f2 + this.width > f4) {
            f2 = this.Bd().x - this.width / 2.0f;
        } else if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f3 + this.height > f5) {
            f3 = this.VV.y - this.height / 2.0f;
        } else if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        super.moveTo(f2, f3);
    }

    public T a(a a2) {
        this.aln = a2;
        return (T)this;
    }

    public T cF(boolean bl2) {
        this.alp = bl2;
        return (T)this;
    }

    public T cG(boolean bl2) {
        this.alq = bl2;
        return (T)this;
    }

    public T cH(boolean bl2) {
        this.alr = bl2;
        return (T)this;
    }

    public T cI(boolean bl2) {
        this.als = bl2;
        return (T)this;
    }

    public T bu(int n2) {
        this.padding = n2;
        return (T)this;
    }

    @Override
    protected aCN d(gM<?> gM2) {
        aCN aCN2 = gM2.getColor();
        return new aCN().K(aCN2).dL(aCN2.getAlpha() * this.opacity);
    }

    @Override
    public void a(Jg jg2, Ji ji2) {
        Jg jg3 = jg2.Iv();
        aCN aCN2 = jg3.Il();
        jg3.o(new aCN().K(aCN2).dL(aCN2.getAlpha() * this.opacity));
        super.a(jg3, ji2);
    }

    @Override
    public void setOpacity(float f2) {
        this.opacity = f2;
    }

    @Override
    public void As() {
        this.opacity = 1.0f;
    }

    public static enum a {
        UP(false),
        DOWN(false),
        LEFT(false),
        RIGHT(false),
        MOUSE_TOP(true),
        MOUSE_BOTTOM(true),
        MOUSE_LEFT(true),
        MOUSE_RIGHT(true);

        private final boolean withMouse;

        private a(boolean bl2) {
            this.withMouse = bl2;
        }
    }
}

