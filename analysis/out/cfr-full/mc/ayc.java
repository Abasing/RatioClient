/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.io.Charsets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Random;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ayc
extends axu {
    private static final Logger a = LogManager.getLogger();
    private static final jy f = new jy("textures/gui/title/minecraft.png");
    private static final jy g = new jy("textures/misc/vignette.png");
    private int h;
    private List<String> i;
    private int r;
    private float s = 0.5f;

    @Override
    public void e() {
        bpv bpv2 = this.j.r();
        bpz cfr_renamed_0 = this.j.W();
        if (this.h == 0) {
            bpv2.a();
            bpv2.a(bpv.a.d);
            cfr_renamed_0.e();
        }
        cfr_renamed_0.c();
        ++this.h;
        float cfr_renamed_2 = (float)(this.r + this.m + this.m + 24) / this.s;
        if ((float)this.h > cfr_renamed_2) {
            this.a();
        }
    }

    @Override
    protected void a(char c2, int n2) {
        if (n2 == 1) {
            this.a();
        }
    }

    private void a() {
        this.j.h.a.a(new ig(ig.a.a));
        this.j.a((axu)null);
    }

    @Override
    public boolean d() {
        return true;
    }

    @Override
    public void b() {
        if (this.i != null) {
            return;
        }
        this.i = Lists.newArrayList();
        try {
            int n2;
            String cfr_renamed_8 = "";
            cfr_renamed_1 = "" + (Object)((Object)a.p) + (Object)((Object)a.q) + (Object)((Object)a.k) + (Object)((Object)a.l);
            int cfr_renamed_0 = 274;
            InputStream cfr_renamed_2 = this.j.Q().a(new jy("texts/end.txt")).b();
            BufferedReader cfr_renamed_4 = new BufferedReader(new InputStreamReader(cfr_renamed_2, Charsets.UTF_8));
            Random cfr_renamed_5 = new Random(8124371L);
            while ((cfr_renamed_8 = cfr_renamed_4.readLine()) != null) {
                cfr_renamed_8 = cfr_renamed_8.replaceAll("PLAYERNAME", this.j.L().c());
                while (cfr_renamed_8.contains(cfr_renamed_1)) {
                    n2 = cfr_renamed_8.indexOf(cfr_renamed_1);
                    String cfr_renamed_6 = cfr_renamed_8.substring(0, n2);
                    String cfr_renamed_7 = cfr_renamed_8.substring(n2 + cfr_renamed_1.length());
                    cfr_renamed_8 = cfr_renamed_6 + (Object)((Object)a.p) + (Object)((Object)a.q) + "XXXXXXXX".substring(0, cfr_renamed_5.nextInt(4) + 3) + cfr_renamed_7;
                }
                this.i.addAll(this.j.k.c(cfr_renamed_8, cfr_renamed_0));
                this.i.add("");
            }
            cfr_renamed_2.close();
            for (n2 = 0; n2 < 8; ++n2) {
                this.i.add("");
            }
            cfr_renamed_2 = this.j.Q().a(new jy("texts/credits.txt")).b();
            cfr_renamed_4 = new BufferedReader(new InputStreamReader(cfr_renamed_2, Charsets.UTF_8));
            while ((cfr_renamed_8 = cfr_renamed_4.readLine()) != null) {
                cfr_renamed_8 = cfr_renamed_8.replaceAll("PLAYERNAME", this.j.L().c());
                cfr_renamed_8 = cfr_renamed_8.replaceAll("\t", "    ");
                this.i.addAll(this.j.k.c(cfr_renamed_8, cfr_renamed_0));
                this.i.add("");
            }
            cfr_renamed_2.close();
            this.r = this.i.size() * 12;
        }
        catch (Exception exception) {
            a.error("Couldn't load credits", (Throwable)exception);
        }
    }

    private void b(int n2, int n3, float f2) {
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        this.j.P().a(avp.b);
        cfr_renamed_0.a(7, bms.i);
        int cfr_renamed_2 = this.l;
        float cfr_renamed_4 = 0.0f - ((float)this.h + f2) * 0.5f * this.s;
        float cfr_renamed_5 = (float)this.m - ((float)this.h + f2) * 0.5f * this.s;
        float cfr_renamed_6 = 0.015625f;
        float cfr_renamed_7 = ((float)this.h + f2 - 0.0f) * 0.02f;
        float cfr_renamed_8 = (float)(this.r + this.m + this.m + 24) / this.s;
        float cfr_renamed_9 = (cfr_renamed_8 - 20.0f - ((float)this.h + f2)) * 0.005f;
        if (cfr_renamed_9 < cfr_renamed_7) {
            cfr_renamed_7 = cfr_renamed_9;
        }
        if (cfr_renamed_7 > 1.0f) {
            cfr_renamed_7 = 1.0f;
        }
        cfr_renamed_7 *= cfr_renamed_7;
        cfr_renamed_7 = cfr_renamed_7 * 96.0f / 255.0f;
        cfr_renamed_0.b(0.0, (double)this.m, (double)this.e).a(0.0, cfr_renamed_4 * cfr_renamed_6).a(cfr_renamed_7, cfr_renamed_7, cfr_renamed_7, 1.0f).d();
        cfr_renamed_0.b((double)cfr_renamed_2, (double)this.m, (double)this.e).a((float)cfr_renamed_2 * cfr_renamed_6, cfr_renamed_4 * cfr_renamed_6).a(cfr_renamed_7, cfr_renamed_7, cfr_renamed_7, 1.0f).d();
        cfr_renamed_0.b((double)cfr_renamed_2, 0.0, (double)this.e).a((float)cfr_renamed_2 * cfr_renamed_6, cfr_renamed_5 * cfr_renamed_6).a(cfr_renamed_7, cfr_renamed_7, cfr_renamed_7, 1.0f).d();
        cfr_renamed_0.b(0.0, 0.0, (double)this.e).a(0.0, cfr_renamed_5 * cfr_renamed_6).a(cfr_renamed_7, cfr_renamed_7, cfr_renamed_7, 1.0f).d();
        bfx2.b();
    }

    @Override
    public void a(int n2, int n3, float f2) {
        int n4;
        this.b(n2, n3, f2);
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        int cfr_renamed_2 = 274;
        int cfr_renamed_4 = this.l / 2 - cfr_renamed_2 / 2;
        int cfr_renamed_5 = this.m + 50;
        float cfr_renamed_6 = -((float)this.h + f2) * this.s;
        bfl.E();
        bfl.b(0.0f, cfr_renamed_6, 0.0f);
        this.j.P().a(f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.b(cfr_renamed_4, cfr_renamed_5, 0, 0, 155, 44);
        this.b(cfr_renamed_4 + 155, cfr_renamed_5, 0, 45, 155, 44);
        int cfr_renamed_7 = cfr_renamed_5 + 200;
        for (n4 = 0; n4 < this.i.size(); ++n4) {
            if (n4 == this.i.size() - 1 && (cfr_renamed_1 = (float)cfr_renamed_7 + cfr_renamed_6 - (float)(this.m / 2 - 6)) < 0.0f) {
                bfl.b(0.0f, -cfr_renamed_1, 0.0f);
            }
            if ((float)cfr_renamed_7 + cfr_renamed_6 + 12.0f + 8.0f > 0.0f && (float)cfr_renamed_7 + cfr_renamed_6 < (float)this.m) {
                String string = this.i.get(n4);
                if (string.startsWith("[C]")) {
                    this.q.a(string.substring(3), (float)(cfr_renamed_4 + (cfr_renamed_2 - this.q.a(string.substring(3))) / 2), (float)cfr_renamed_7, 0xFFFFFF);
                } else {
                    this.q.b.setSeed((long)n4 * 4238972211L + (long)(this.h / 4));
                    this.q.a(string, (float)cfr_renamed_4, (float)cfr_renamed_7, 0xFFFFFF);
                }
            }
            cfr_renamed_7 += 12;
        }
        bfl.F();
        this.j.P().a(g);
        bfl.l();
        bfl.b(0, 769);
        n4 = this.l;
        cfr_renamed_1 = this.m;
        cfr_renamed_0.a(7, bms.i);
        cfr_renamed_0.b(0.0, (double)cfr_renamed_1, (double)this.e).a(0.0, 1.0).a(1.0f, 1.0f, 1.0f, 1.0f).d();
        cfr_renamed_0.b((double)n4, (double)cfr_renamed_1, (double)this.e).a(1.0, 1.0).a(1.0f, 1.0f, 1.0f, 1.0f).d();
        cfr_renamed_0.b((double)n4, 0.0, (double)this.e).a(1.0, 0.0).a(1.0f, 1.0f, 1.0f, 1.0f).d();
        cfr_renamed_0.b(0.0, 0.0, (double)this.e).a(0.0, 0.0).a(1.0f, 1.0f, 1.0f, 1.0f).d();
        bfx2.b();
        bfl.k();
        super.a(n2, n3, f2);
    }
}

