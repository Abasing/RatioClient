/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avd
 *  bcu
 *  com.google.common.collect.Lists
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
import com.google.common.collect.Lists;
import java.nio.ByteBuffer;
import java.util.List;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.c;
import net.badlion.clientcommon.manager.buffer.e;
import net.badlion.clientcommon.manager.buffer.h;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class bct {
    public float a = 64.0f;
    public float b = 32.0f;
    private int r;
    private int s;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    private boolean t;
    private int u;
    public boolean i;
    public boolean j = true;
    public boolean k;
    public List<bcr> l = Lists.newArrayList();
    public List<bct> m;
    public final String n;
    public bbo v;
    public float o;
    public float p;
    public float q;
    h subBufferIndexData;

    public bct(bbo bbo2, String string) {
        this.v = bbo2;
        bbo2.s.add(this);
        this.n = string;
        this.b(bbo2.t, bbo2.u);
    }

    public bct(bbo bbo2) {
        this(bbo2, null);
    }

    public bct(bbo bbo2, int n2, int n3) {
        this(bbo2);
        this.a(n2, n3);
    }

    public void a(bct bct2) {
        if (this.m == null) {
            this.m = Lists.newArrayList();
        }
        this.m.add(bct2);
    }

    public bct a(int n2, int n3) {
        this.r = n2;
        this.s = n3;
        return this;
    }

    public bct a(String string, float f2, float f3, float f4, int n2, int n3, int n4) {
        string = this.n + "." + string;
        bcu bcu2 = this.v.a(string);
        this.a(bcu2.a, bcu2.b);
        this.l.add(new bcr(this, this.r, this.s, f2, f3, f4, n2, n3, n4, 0.0f).a(string));
        return this;
    }

    public bct a(float f2, float f3, float f4, int n2, int n3, int n4) {
        this.l.add(new bcr(this, this.r, this.s, f2, f3, f4, n2, n3, n4, 0.0f));
        return this;
    }

    public bct a(float f2, float f3, float f4, int n2, int n3, int n4, boolean bl2) {
        this.l.add(new bcr(this, this.r, this.s, f2, f3, f4, n2, n3, n4, 0.0f, bl2));
        return this;
    }

    public void a(float f2, float f3, float f4, int n2, int n3, int n4, float f5) {
        this.l.add(new bcr(this, this.r, this.s, f2, f3, f4, n2, n3, n4, f5));
    }

    public void a(float f2, float f3, float f4) {
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public void a(float f2) {
        if (!this.k && this.j) {
            if (!this.t) {
                this.d(f2);
            }
            bfl.b(this.o, this.p, this.q);
            if (this.f == 0.0f && this.g == 0.0f && this.h == 0.0f) {
                if (this.c == 0.0f && this.d == 0.0f && this.e == 0.0f) {
                    this.render();
                    if (this.m != null) {
                        for (int i2 = 0; i2 < this.m.size(); ++i2) {
                            this.m.get(i2).a(f2);
                        }
                    }
                } else {
                    bfl.b(this.c * f2, this.d * f2, this.e * f2);
                    this.render();
                    if (this.m != null) {
                        for (int i3 = 0; i3 < this.m.size(); ++i3) {
                            this.m.get(i3).a(f2);
                        }
                    }
                    bfl.b(-this.c * f2, -this.d * f2, -this.e * f2);
                }
            } else {
                bfl.E();
                bfl.b(this.c * f2, this.d * f2, this.e * f2);
                if (this.h != 0.0f) {
                    bfl.b(this.h * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.g != 0.0f) {
                    bfl.b(this.g * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.f != 0.0f) {
                    bfl.b(this.f * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
                this.render();
                if (this.m != null) {
                    for (int i4 = 0; i4 < this.m.size(); ++i4) {
                        this.m.get(i4).a(f2);
                    }
                }
                bfl.F();
            }
            bfl.b(-this.o, -this.p, -this.q);
        }
    }

    public void b(float f2) {
        if (!this.k && this.j) {
            if (!this.t) {
                this.d(f2);
            }
            bfl.E();
            bfl.b(this.c * f2, this.d * f2, this.e * f2);
            if (this.g != 0.0f) {
                bfl.b(this.g * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (this.f != 0.0f) {
                bfl.b(this.f * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
            if (this.h != 0.0f) {
                bfl.b(this.h * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            this.render();
            bfl.F();
        }
    }

    public void c(float f2) {
        if (!this.k && this.j) {
            if (!this.t) {
                this.d(f2);
            }
            if (this.f == 0.0f && this.g == 0.0f && this.h == 0.0f) {
                if (this.c != 0.0f || this.d != 0.0f || this.e != 0.0f) {
                    bfl.b(this.c * f2, this.d * f2, this.e * f2);
                }
            } else {
                bfl.b(this.c * f2, this.d * f2, this.e * f2);
                if (this.h != 0.0f) {
                    bfl.b(this.h * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.g != 0.0f) {
                    bfl.b(this.g * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.f != 0.0f) {
                    bfl.b(this.f * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
    }

    private void d(float f2) {
        int n2;
        boolean bl2 = ave.A().g.renderingTileEntities;
        if (bl2) {
            ave.A().g.finishTileEntities();
        }
        this.u = avd.a((int)1);
        GL11.glNewList((int)this.u, (int)4864);
        bfd bfd2 = bfx.a().c();
        for (n2 = 0; n2 < this.l.size(); ++n2) {
            this.l.get(n2).a(bfd2, f2);
        }
        GL11.glEndList();
        if (bl2) {
            ave.A().g.startTileEntities();
            n2 = 576 * this.l.size();
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)n2);
            for (int i2 = 0; i2 < this.l.size(); ++i2) {
                this.l.get(i2).draw(byteBuffer, f2);
            }
            byteBuffer.flip();
            c c2 = ave.A().g.tileEntityData;
            if (c2 != null) {
                e e2 = c2.b(byteBuffer);
                this.subBufferIndexData = e2.asU;
            }
        }
        this.t = true;
    }

    public bct b(int n2, int n3) {
        this.a = n2;
        this.b = n3;
        return this;
    }

    public void render() {
        if (this.subBufferIndexData == null || !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getTileEntityBatching().getValue().booleanValue() || !ave.A().g.renderingTileEntities) {
            bfl.o(this.u);
        } else {
            GL11.glDrawArrays((int)7, (int)(this.subBufferIndexData.start / 24), (int)(this.subBufferIndexData.length / 24));
        }
    }
}

