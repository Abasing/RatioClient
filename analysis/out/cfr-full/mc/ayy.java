/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.lwjgl.util.glu.Project
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Random;
import org.lwjgl.util.glu.Project;

public class ayy
extends ayl {
    private static final jy C = new jy("textures/gui/container/enchanting_table.png");
    private static final jy D = new jy("textures/entity/enchanting_table_book.png");
    private static final bay E = new bay();
    private final wm F;
    private Random G = new Random();
    private xs H;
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
        super(new xs(wm2, adm2));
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
        cfr_renamed_1 = (this.l - this.f) / 2;
        cfr_renamed_1 = (this.m - this.g) / 2;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 3; ++cfr_renamed_1) {
            cfr_renamed_1 = n2 - (cfr_renamed_1 + 60);
            cfr_renamed_1 = n3 - (cfr_renamed_1 + 14 + 19 * cfr_renamed_1);
            if (cfr_renamed_1 < 0 || cfr_renamed_1 < 0 || cfr_renamed_1 >= 108 || cfr_renamed_1 >= 19 || !this.H.a((wn)this.j.h, cfr_renamed_1)) continue;
            this.j.c.a(this.H.d, cfr_renamed_1);
        }
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(C);
        cfr_renamed_1 = (this.l - this.f) / 2;
        cfr_renamed_1 = (this.m - this.g) / 2;
        this.b(cfr_renamed_1, cfr_renamed_1, 0, 0, this.f, this.g);
        bfl.E();
        bfl.n(5889);
        bfl.E();
        bfl.D();
        avr avr2 = new avr(this.j);
        bfl.b((avr2.a() - 320) / 2 * avr2.e(), (avr2.b() - 240) / 2 * avr2.e(), 320 * avr2.e(), 240 * avr2.e());
        bfl.b(-0.34f, 0.23f, 0.0f);
        Project.gluPerspective((float)90.0f, (float)1.3333334f, (float)9.0f, (float)80.0f);
        float cfr_renamed_0 = 1.0f;
        bfl.n(5888);
        bfl.D();
        avc.b();
        bfl.b(0.0f, 3.3f, -16.0f);
        bfl.a(cfr_renamed_0, cfr_renamed_0, cfr_renamed_0);
        float cfr_renamed_2 = 5.0f;
        bfl.a(cfr_renamed_2, cfr_renamed_2, cfr_renamed_2);
        bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
        this.j.P().a(D);
        bfl.b(20.0f, 1.0f, 0.0f, 0.0f);
        float cfr_renamed_4 = this.A + (this.z - this.A) * f2;
        bfl.b((1.0f - cfr_renamed_4) * 0.2f, (1.0f - cfr_renamed_4) * 0.1f, (1.0f - cfr_renamed_4) * 0.25f);
        bfl.b(-(1.0f - cfr_renamed_4) * 90.0f - 90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(180.0f, 1.0f, 0.0f, 0.0f);
        float cfr_renamed_5 = this.w + (this.v - this.w) * f2 + 0.25f;
        float cfr_renamed_6 = this.w + (this.v - this.w) * f2 + 0.75f;
        cfr_renamed_5 = (cfr_renamed_5 - (float)ns.b((double)cfr_renamed_5)) * 1.6f - 0.3f;
        cfr_renamed_6 = (cfr_renamed_6 - (float)ns.b((double)cfr_renamed_6)) * 1.6f - 0.3f;
        if (cfr_renamed_5 < 0.0f) {
            cfr_renamed_5 = 0.0f;
        }
        if (cfr_renamed_6 < 0.0f) {
            cfr_renamed_6 = 0.0f;
        }
        if (cfr_renamed_5 > 1.0f) {
            cfr_renamed_5 = 1.0f;
        }
        if (cfr_renamed_6 > 1.0f) {
            cfr_renamed_6 = 1.0f;
        }
        bfl.B();
        E.a(null, 0.0f, cfr_renamed_5, cfr_renamed_6, cfr_renamed_4, 0.0f, 0.0625f);
        bfl.C();
        avc.a();
        bfl.n(5889);
        bfl.b(0, 0, this.j.d, this.j.e);
        bfl.F();
        bfl.n(5888);
        bfl.F();
        avc.a();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        ayx.a().a(this.H.f);
        int cfr_renamed_7 = this.H.e();
        for (int i2 = 0; i2 < 3; ++i2) {
            String string;
            cfr_renamed_1 = cfr_renamed_1 + 60;
            cfr_renamed_1 = cfr_renamed_1 + 20;
            cfr_renamed_1 = 86;
            String string2 = ayx.a().b();
            this.e = 0.0f;
            this.j.P().a(C);
            int cfr_renamed_8 = this.H.g[i2];
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            if (cfr_renamed_8 == 0) {
                this.b(cfr_renamed_1, cfr_renamed_1 + 14 + 19 * i2, 0, 185, 108, 19);
                continue;
            }
            string = "" + cfr_renamed_8;
            avn cfr_renamed_9 = this.j.l;
            int cfr_renamed_10 = 6839882;
            if (!(cfr_renamed_7 >= i2 + 1 && this.j.h.bB >= cfr_renamed_8 || this.j.h.bA.d)) {
                this.b(cfr_renamed_1, cfr_renamed_1 + 14 + 19 * i2, 0, 185, 108, 19);
                this.b(cfr_renamed_1 + 1, cfr_renamed_1 + 15 + 19 * i2, 16 * i2, 239, 16, 16);
                cfr_renamed_9.a(string2, cfr_renamed_1, cfr_renamed_1 + 16 + 19 * i2, cfr_renamed_1, (cfr_renamed_10 & 0xFEFEFE) >> 1);
                cfr_renamed_10 = 4226832;
            } else {
                int n4 = n2 - (cfr_renamed_1 + 60);
                cfr_renamed_1 = n3 - (cfr_renamed_1 + 14 + 19 * i2);
                if (n4 >= 0 && cfr_renamed_1 >= 0 && n4 < 108 && cfr_renamed_1 < 19) {
                    this.b(cfr_renamed_1, cfr_renamed_1 + 14 + 19 * i2, 0, 204, 108, 19);
                    cfr_renamed_10 = 0xFFFF80;
                } else {
                    this.b(cfr_renamed_1, cfr_renamed_1 + 14 + 19 * i2, 0, 166, 108, 19);
                }
                this.b(cfr_renamed_1 + 1, cfr_renamed_1 + 15 + 19 * i2, 16 * i2, 223, 16, 16);
                cfr_renamed_9.a(string2, cfr_renamed_1, cfr_renamed_1 + 16 + 19 * i2, cfr_renamed_1, cfr_renamed_10);
                cfr_renamed_10 = 8453920;
            }
            cfr_renamed_9 = this.j.k;
            cfr_renamed_9.a(string, (float)(cfr_renamed_1 + 86 - cfr_renamed_9.a(string)), (float)(cfr_renamed_1 + 16 + 19 * i2 + 7), cfr_renamed_10);
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        super.a(n2, n3, f2);
        boolean bl2 = this.j.h.bA.d;
        int cfr_renamed_0 = this.H.e();
        for (int i2 = 0; i2 < 3; ++i2) {
            String string;
            cfr_renamed_1 = this.H.g[i2];
            cfr_renamed_1 = this.H.h[i2];
            cfr_renamed_1 = i2 + 1;
            if (!this.c(60, 14 + 19 * i2, 108, 17, n2, n3) || cfr_renamed_1 <= 0 || cfr_renamed_1 < 0) continue;
            ArrayList arrayList = Lists.newArrayList();
            if (cfr_renamed_1 >= 0 && aci.c(cfr_renamed_1 & 0xFF) != null) {
                string = aci.c(cfr_renamed_1 & 0xFF).d((cfr_renamed_1 & 0xFF00) >> 8);
                arrayList.add(a.p.toString() + a.u.toString() + bnq.a("container.enchant.clue", string));
            }
            if (!bl2) {
                if (cfr_renamed_1 >= 0) {
                    arrayList.add("");
                }
                if (this.j.h.bB < cfr_renamed_1) {
                    arrayList.add(a.m.toString() + "Level Requirement: " + this.H.g[i2]);
                } else {
                    string = "";
                    string = cfr_renamed_1 == 1 ? bnq.a("container.enchant.lapis.one", new Object[0]) : bnq.a("container.enchant.lapis.many", cfr_renamed_1);
                    if (cfr_renamed_0 >= cfr_renamed_1) {
                        arrayList.add(a.h.toString() + "" + string);
                    } else {
                        arrayList.add(a.m.toString() + "" + string);
                    }
                    string = cfr_renamed_1 == 1 ? bnq.a("container.enchant.level.one", new Object[0]) : bnq.a("container.enchant.level.many", cfr_renamed_1);
                    arrayList.add(a.h.toString() + "" + string);
                }
            }
            this.a(arrayList, n2, n3);
            break;
        }
    }

    public void a() {
        zx zx2 = this.h.a(0).d();
        if (!zx.b(zx2, this.B)) {
            this.B = zx2;
            do {
                this.x += (float)(this.G.nextInt(4) - this.G.nextInt(4));
            } while (this.v <= this.x + 1.0f && this.v >= this.x - 1.0f);
        }
        ++this.u;
        this.w = this.v;
        this.A = this.z;
        boolean cfr_renamed_0 = false;
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.H.g[i2] == 0) continue;
            cfr_renamed_0 = true;
        }
        this.z = cfr_renamed_0 ? (this.z += 0.2f) : (this.z -= 0.2f);
        this.z = ns.a(this.z, 0.0f, 1.0f);
        float f2 = (this.x - this.v) * 0.4f;
        cfr_renamed_1 = 0.2f;
        f2 = ns.a(f2, -cfr_renamed_1, cfr_renamed_1);
        this.y += (f2 - this.y) * 0.9f;
        this.v += this.y;
    }
}

