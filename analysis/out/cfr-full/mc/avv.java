/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.common.collect.Lists
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 */
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.ClientBrandRetriever;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class avv
extends avp {
    private final ave a;
    private final avn f;

    public avv(ave ave2) {
        this.a = ave2;
        this.f = ave2.k;
    }

    public void a(avr avr2) {
        this.a.A.a("debug");
        bfl.E();
        this.a();
        this.b(avr2);
        bfl.F();
        if (this.a.t.aE) {
            this.e();
        }
        this.a.A.b();
    }

    private boolean d() {
        return this.a.h.cq() || this.a.t.w;
    }

    protected void a() {
        List<String> list = this.b();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string = list.get(i2);
            if (Strings.isNullOrEmpty((String)string)) continue;
            int cfr_renamed_0 = this.f.a;
            int cfr_renamed_2 = this.f.a(string);
            int cfr_renamed_4 = 2;
            int cfr_renamed_5 = 2 + cfr_renamed_0 * i2;
            avv.a(1, cfr_renamed_5 - 1, 2 + cfr_renamed_2 + 1, cfr_renamed_5 + cfr_renamed_0 - 1, -1873784752);
            this.f.a(string, 2, cfr_renamed_5, 0xE0E0E0);
        }
    }

    protected void b(avr avr2) {
        List<String> list = this.c();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string = list.get(i2);
            if (Strings.isNullOrEmpty((String)string)) continue;
            int cfr_renamed_0 = this.f.a;
            int cfr_renamed_2 = this.f.a(string);
            int cfr_renamed_4 = avr2.a() - 2 - cfr_renamed_2;
            int cfr_renamed_5 = 2 + cfr_renamed_0 * i2;
            avv.a(cfr_renamed_4 - 1, cfr_renamed_5 - 1, cfr_renamed_4 + cfr_renamed_2 + 1, cfr_renamed_5 + cfr_renamed_0 - 1, -1873784752);
            this.f.a(string, cfr_renamed_4, cfr_renamed_5, 0xE0E0E0);
        }
    }

    protected List<String> b() {
        cj cj2 = new cj(this.a.ac().s, this.a.ac().aR().b, this.a.ac().u);
        if (this.d()) {
            return Lists.newArrayList((Object[])new String[]{"Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")", this.a.C, this.a.g.f(), this.a.g.g(), "P: " + this.a.j.b() + ". T: " + this.a.f.z(), this.a.f.A(), "", String.format("Chunk-relative: %d %d %d", cj2.n() & 0xF, cj2.o() & 0xF, cj2.p() & 0xF)});
        }
        pk cfr_renamed_0 = this.a.ac();
        cq cfr_renamed_2 = cfr_renamed_0.aP();
        String cfr_renamed_4 = "Invalid";
        switch (cfr_renamed_2) {
            case c: {
                cfr_renamed_4 = "Towards negative Z";
                break;
            }
            case d: {
                cfr_renamed_4 = "Towards positive Z";
                break;
            }
            case e: {
                cfr_renamed_4 = "Towards negative X";
                break;
            }
            case f: {
                cfr_renamed_4 = "Towards positive X";
            }
        }
        ArrayList cfr_renamed_5 = Lists.newArrayList((Object[])new String[]{"Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")", this.a.C, this.a.g.f(), this.a.g.g(), "P: " + this.a.j.b() + ". T: " + this.a.f.z(), this.a.f.A(), "", String.format("XYZ: %.3f / %.5f / %.3f", this.a.ac().s, this.a.ac().aR().b, this.a.ac().u), String.format("Block: %d %d %d", cj2.n(), cj2.o(), cj2.p()), String.format("Chunk: %d %d %d in %d %d %d", cj2.n() & 0xF, cj2.o() & 0xF, cj2.p() & 0xF, cj2.n() >> 4, cj2.o() >> 4, cj2.p() >> 4), String.format("Facing: %s (%s) (%.1f / %.1f)", cfr_renamed_2, cfr_renamed_4, Float.valueOf(ns.g(cfr_renamed_0.y)), Float.valueOf(ns.g(cfr_renamed_0.z)))});
        if (this.a.f != null && this.a.f.e(cj2)) {
            Object object = this.a.f.f(cj2);
            cfr_renamed_5.add("Biome: " + ((amy)object).a((cj)cj2, (aec)this.a.f.v()).ah);
            cfr_renamed_5.add("Light: " + ((amy)object).a(cj2, 0) + " (" + ((amy)object).a(ads.a, cj2) + " sky, " + ((amy)object).a(ads.b, cj2) + " block)");
            ok cfr_renamed_6 = this.a.f.E(cj2);
            if (this.a.E() && this.a.G() != null && (cfr_renamed_1 = this.a.G().ap().a(this.a.h.aK())) != null) {
                cfr_renamed_6 = cfr_renamed_1.o.E(new cj(cfr_renamed_1));
            }
            cfr_renamed_5.add(String.format("Local Difficulty: %.2f (Day %d)", Float.valueOf(cfr_renamed_6.b()), this.a.f.L() / 24000L));
        }
        if (this.a.o != null && this.a.o.a()) {
            cfr_renamed_5.add("Shader: " + this.a.o.f().b());
        }
        if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            object = this.a.s.a();
            cfr_renamed_5.add(String.format("Looking at: %d %d %d", ((df)object).n(), ((df)object).o(), ((df)object).p()));
        }
        return cfr_renamed_5;
    }

    protected List<String> c() {
        long l2 = Runtime.getRuntime().maxMemory();
        cfr_renamed_1 = Runtime.getRuntime().totalMemory();
        cfr_renamed_1 = Runtime.getRuntime().freeMemory();
        cfr_renamed_1 = cfr_renamed_1 - cfr_renamed_1;
        ArrayList cfr_renamed_0 = Lists.newArrayList((Object[])new String[]{String.format("Java: %s %dbit", System.getProperty("java.version"), this.a.U() ? 64 : 32), String.format("Mem: % 2d%% %03d/%03dMB", cfr_renamed_1 * 100L / l2, avv.a(cfr_renamed_1), avv.a(l2)), String.format("Allocated: % 2d%% %03dMB", cfr_renamed_1 * 100L / l2, avv.a(cfr_renamed_1)), "", String.format("CPU: %s", bqs.j()), "", String.format("Display: %dx%d (%s)", Display.getWidth(), Display.getHeight(), GL11.glGetString((int)7936)), GL11.glGetString((int)7937), GL11.glGetString((int)7938)});
        if (this.d()) {
            return cfr_renamed_0;
        }
        if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj cj2 = this.a.s.a();
            alz cfr_renamed_2 = this.a.f.p(cj2);
            if (this.a.f.G() != adr.g) {
                cfr_renamed_2 = cfr_renamed_2.c().a(cfr_renamed_2, (adq)this.a.f, cj2);
            }
            cfr_renamed_0.add("");
            cfr_renamed_0.add(String.valueOf(afh.c.c(cfr_renamed_2.c())));
            for (Map.Entry entry : cfr_renamed_2.b().entrySet()) {
                String string = ((Comparable)entry.getValue()).toString();
                if (entry.getValue() == Boolean.TRUE) {
                    string = (Object)((Object)a.k) + string;
                } else if (entry.getValue() == Boolean.FALSE) {
                    string = (Object)((Object)a.m) + string;
                }
                cfr_renamed_0.add(((amo)entry.getKey()).a() + ": " + string);
            }
        }
        return cfr_renamed_0;
    }

    private void e() {
        bfl.i();
        nh nh2 = this.a.aj();
        int cfr_renamed_0 = nh2.a();
        int cfr_renamed_2 = nh2.b();
        long[] cfr_renamed_4 = nh2.c();
        avr cfr_renamed_5 = new avr(this.a);
        int cfr_renamed_6 = cfr_renamed_0;
        int cfr_renamed_7 = 0;
        avv.a(0, cfr_renamed_5.b() - 60, 240, cfr_renamed_5.b(), -1873784752);
        while (cfr_renamed_6 != cfr_renamed_2) {
            int n2 = nh2.a(cfr_renamed_4[cfr_renamed_6], 30);
            cfr_renamed_1 = this.c(ns.a(n2, 0, 60), 0, 30, 60);
            this.b(cfr_renamed_7, cfr_renamed_5.b(), cfr_renamed_5.b() - n2, cfr_renamed_1);
            ++cfr_renamed_7;
            cfr_renamed_6 = nh2.b(cfr_renamed_6 + 1);
        }
        avv.a(1, cfr_renamed_5.b() - 30 + 1, 14, cfr_renamed_5.b() - 30 + 10, -1873784752);
        this.f.a("60", 2, cfr_renamed_5.b() - 30 + 2, 0xE0E0E0);
        this.a(0, 239, cfr_renamed_5.b() - 30, -1);
        avv.a(1, cfr_renamed_5.b() - 60 + 1, 14, cfr_renamed_5.b() - 60 + 10, -1873784752);
        this.f.a("30", 2, cfr_renamed_5.b() - 60 + 2, 0xE0E0E0);
        this.a(0, 239, cfr_renamed_5.b() - 60, -1);
        this.a(0, 239, cfr_renamed_5.b() - 1, -1);
        this.b(0, cfr_renamed_5.b() - 60, cfr_renamed_5.b(), -1);
        this.b(239, cfr_renamed_5.b() - 60, cfr_renamed_5.b(), -1);
        if (this.a.t.g <= 120) {
            this.a(0, 239, cfr_renamed_5.b() - 60 + this.a.t.g / 2, -16711681);
        }
        bfl.j();
    }

    private int c(int n2, int n3, int n4, int n5) {
        if (n2 < n4) {
            return this.a(-16711936, -256, (float)n2 / (float)n4);
        }
        return this.a(-256, -65536, (float)(n2 - n4) / (float)(n5 - n4));
    }

    private int a(int n2, int n3, float f2) {
        int n4 = n2 >> 24 & 0xFF;
        cfr_renamed_1 = n2 >> 16 & 0xFF;
        cfr_renamed_1 = n2 >> 8 & 0xFF;
        cfr_renamed_1 = n2 & 0xFF;
        cfr_renamed_1 = n3 >> 24 & 0xFF;
        cfr_renamed_1 = n3 >> 16 & 0xFF;
        cfr_renamed_1 = n3 >> 8 & 0xFF;
        cfr_renamed_1 = n3 & 0xFF;
        cfr_renamed_1 = ns.a((int)((float)n4 + (float)(cfr_renamed_1 - n4) * f2), 0, 255);
        cfr_renamed_1 = ns.a((int)((float)cfr_renamed_1 + (float)(cfr_renamed_1 - cfr_renamed_1) * f2), 0, 255);
        cfr_renamed_1 = ns.a((int)((float)cfr_renamed_1 + (float)(cfr_renamed_1 - cfr_renamed_1) * f2), 0, 255);
        cfr_renamed_1 = ns.a((int)((float)cfr_renamed_1 + (float)(cfr_renamed_1 - cfr_renamed_1) * f2), 0, 255);
        return cfr_renamed_1 << 24 | cfr_renamed_1 << 16 | cfr_renamed_1 << 8 | cfr_renamed_1;
    }

    private static long a(long l2) {
        return l2 / 1024L / 1024L;
    }
}

