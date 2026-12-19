/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  aci
 *  avc
 *  ayx
 *  bay
 *  bnq
 *  com.google.common.collect.Lists
 *  jy
 *  ns
 *  op
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.util.glu.Project
 *  wm
 *  xs
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Random;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Mouse;
import org.lwjgl.util.glu.Project;

public class ayy
extends ayl {
    private static final jy C = new jy("textures/gui/container/enchanting_table.png");
    private static final jy D = new jy("textures/entity/enchanting_table_book.png");
    private static final bay E = new bay();
    private final wm F;
    private Random G = new Random();
    public xs H;
    public int u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;
    public float A;
    zx B;
    private final op I;

    public ayy(wm wm2, adm adm2, op op2) {
        super((xi)new xs(wm2, adm2));
        this.F = wm2;
        this.H = (xs)this.h;
        this.I = op2;
    }

    @Override
    protected void b(int n2, int n3) {
        this.q.a(this.I.f_().c(), 12, 5, 0x404040);
        this.q.a(this.F.f_().c(), 8, this.g - 96 + 2, 0x404040);
    }

    @Override
    public void e() {
        super.e();
        this.a();
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        super.a(n2, n3, n4);
        int n5 = (this.l - this.f) / 2;
        int n6 = (this.m - this.g) / 2;
        for (int i2 = 0; i2 < 3; ++i2) {
            int n7 = n2 - (n5 + 60);
            int n8 = n3 - (n6 + 14 + 19 * i2);
            if (n7 < 0 || n8 < 0 || n7 >= 108 || n8 >= 19 || !this.H.a((wn)this.j.h, i2)) continue;
            this.j.c.a(this.H.d, i2);
        }
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(C);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.g);
        bfl.E();
        bfl.n(5889);
        bfl.E();
        bfl.D();
        aaW aaW2 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
        if (aaW2.isEnabled()) {
            aaW2.bf(this.l, this.m);
        } else {
            avr avr2 = new avr(this.j);
            bfl.b((avr2.a() - 320) / 2 * avr2.e(), (avr2.b() - 240) / 2 * avr2.e(), 320 * avr2.e(), 240 * avr2.e());
        }
        bfl.b(-0.34f, 0.23f, 0.0f);
        Project.gluPerspective((float)90.0f, (float)1.3333334f, (float)9.0f, (float)80.0f);
        float f3 = 1.0f;
        bfl.n(5888);
        bfl.D();
        avc.b();
        bfl.b(0.0f, 3.3f, -16.0f);
        bfl.a(f3, f3, f3);
        float f4 = 5.0f;
        bfl.a(f4, f4, f4);
        bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
        this.j.P().a(D);
        bfl.b(20.0f, 1.0f, 0.0f, 0.0f);
        float f5 = this.A + (this.z - this.A) * f2;
        bfl.b((1.0f - f5) * 0.2f, (1.0f - f5) * 0.1f, (1.0f - f5) * 0.25f);
        bfl.b(-(1.0f - f5) * 90.0f - 90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(180.0f, 1.0f, 0.0f, 0.0f);
        float f6 = this.w + (this.v - this.w) * f2 + 0.25f;
        float f7 = this.w + (this.v - this.w) * f2 + 0.75f;
        f6 = (f6 - (float)ns.b((double)f6)) * 1.6f - 0.3f;
        f7 = (f7 - (float)ns.b((double)f7)) * 1.6f - 0.3f;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        if (f7 > 1.0f) {
            f7 = 1.0f;
        }
        bfl.B();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        E.a((pk)null, 0.0f, f6, f7, f5, 0.0f, 0.0625f);
        bfl.C();
        avc.a();
        bfl.n(5889);
        bfl.b(0, 0, this.j.d, this.j.e);
        bfl.F();
        bfl.n(5888);
        bfl.F();
        avc.a();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        ayx.a().a((long)this.H.f);
        int n6 = this.H.e();
        for (int i2 = 0; i2 < 3; ++i2) {
            int n7 = n4 + 60;
            int n8 = n7 + 20;
            int n9 = 86;
            String string = ayx.a().b();
            this.e = 0.0f;
            this.j.P().a(C);
            int n10 = this.H.g[i2];
            db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
            if (n10 == 0) {
                this.b(n7, n5 + 14 + 19 * i2, 0, 185, 108, 19);
                continue;
            }
            String string2 = "" + n10;
            avn avn2 = this.j.l;
            int n11 = 6839882;
            if (!(n6 >= i2 + 1 && this.j.h.bB >= n10 || this.j.h.bA.d)) {
                this.b(n7, n5 + 14 + 19 * i2, 0, 185, 108, 19);
                this.b(n7 + 1, n5 + 15 + 19 * i2, 16 * i2, 239, 16, 16);
                avn2.a(string, n8, n5 + 16 + 19 * i2, n9, (n11 & 0xFEFEFE) >> 1);
                n11 = 4226832;
            } else {
                int n12 = n2 - (n4 + 60);
                int n13 = n3 - (n5 + 14 + 19 * i2);
                if (n12 >= 0 && n13 >= 0 && n12 < 108 && n13 < 19) {
                    this.b(n7, n5 + 14 + 19 * i2, 0, 204, 108, 19);
                    n11 = 0xFFFF80;
                } else {
                    this.b(n7, n5 + 14 + 19 * i2, 0, 166, 108, 19);
                }
                this.b(n7 + 1, n5 + 15 + 19 * i2, 16 * i2, 223, 16, 16);
                avn2.a(string, n8, n5 + 16 + 19 * i2, n9, n11);
                n11 = 8453920;
            }
            avn2 = this.j.k;
            avn2.a(string2, (float)(n8 + 86 - avn2.a(string2)), (float)(n5 + 16 + 19 * i2 + 7), n11);
        }
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2 = aaW.a(aaW.c.MISC_INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        super.a(n2, n3, f2);
        boolean bl3 = this.j.h.bA.d;
        int n4 = this.H.e();
        for (int i2 = 0; i2 < 3; ++i2) {
            String string;
            int n5 = this.H.g[i2];
            int n6 = this.H.h[i2];
            int n7 = i2 + 1;
            if (!this.c(60, 14 + 19 * i2, 108, 17, n2, n3) || n5 <= 0 || n6 < 0) continue;
            ArrayList arrayList = Lists.newArrayList();
            if (n6 >= 0 && aci.c((int)(n6 & 0xFF)) != null) {
                string = aci.c((int)(n6 & 0xFF)).d((n6 & 0xFF00) >> 8);
                arrayList.add(a.p.toString() + a.u.toString() + bnq.a((String)"container.enchant.clue", (Object[])new Object[]{string}));
            }
            if (!bl3) {
                if (n6 >= 0) {
                    arrayList.add("");
                }
                if (this.j.h.bB < n5) {
                    arrayList.add(a.m.toString() + "Level Requirement: " + this.H.g[i2]);
                } else {
                    string = "";
                    string = n7 == 1 ? bnq.a((String)"container.enchant.lapis.one", (Object[])new Object[0]) : bnq.a((String)"container.enchant.lapis.many", (Object[])new Object[]{n7});
                    if (n4 >= n7) {
                        arrayList.add(a.h.toString() + "" + string);
                    } else {
                        arrayList.add(a.m.toString() + "" + string);
                    }
                    string = n7 == 1 ? bnq.a((String)"container.enchant.level.one", (Object[])new Object[0]) : bnq.a((String)"container.enchant.level.many", (Object[])new Object[]{n7});
                    arrayList.add(a.h.toString() + "" + string);
                }
            }
            this.a(arrayList, n2, n3);
            break;
        }
        aaW.eG(bl2);
    }

    public void a() {
        zx zx2 = this.h.a(0).d();
        if (!zx.b(zx2, this.B)) {
            this.B = zx2;
            do {
                this.x += (float)(this.G.nextInt(4) - this.G.nextInt(4));
            } while (!(this.v > this.x + 1.0f) && !(this.v < this.x - 1.0f));
        }
        ++this.u;
        this.w = this.v;
        this.A = this.z;
        boolean bl2 = false;
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.H.g[i2] == 0) continue;
            bl2 = true;
        }
        this.z = bl2 ? (this.z += 0.2f) : (this.z -= 0.2f);
        this.z = ns.a((float)this.z, (float)0.0f, (float)1.0f);
        float f2 = (this.x - this.v) * 0.4f;
        float f3 = 0.2f;
        f2 = ns.a((float)f2, (float)(-f3), (float)f3);
        this.y += (f2 - this.y) * 0.9f;
        this.v += this.y;
    }
}

