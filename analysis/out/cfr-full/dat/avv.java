/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  adq
 *  adr
 *  ads
 *  aec
 *  alz
 *  amo
 *  auh$a
 *  cj
 *  com.google.common.collect.Lists
 *  lf
 *  net.minecraft.client.ClientBrandRetriever
 *  nh
 *  ns
 *  ok
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.aaU;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.bB;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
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
        boolean bl2 = h.cCx;
        h.cCx = db.jn.Mm();
        try {
            this.a.A.a("debug");
            bfl.E();
            this.a();
            this.b(avr2);
            db.jn.b(bk.b.F3_MENU);
            bfl.F();
            if (this.a.t.aE) {
                this.e();
            }
            this.a.A.b();
        }
        finally {
            h.cCx = bl2;
        }
    }

    private boolean d() {
        return this.a.h.cq() || this.a.t.w;
    }

    protected void a() {
        List<String> list = this.b();
        aaU aaU2 = Wrapper.getInstance().getActiveModProfile().getDebugOverlayMod();
        if (aaU2.isEnabled()) {
            aaU2.a(list, aaU.b.LEFT, false);
            return;
        }
        bB.renderDebugListLeft(list);
    }

    protected void b(avr avr2) {
        List<String> list = this.c();
        aaU aaU2 = Wrapper.getInstance().getActiveModProfile().getDebugOverlayMod();
        if (aaU2.isEnabled()) {
            aaU2.a(list, aaU.b.RIGHT, false);
            return;
        }
        bB.renderDebugListRight(list, avr2.a());
    }

    protected List<String> b() {
        amy amy2;
        cj cj2 = new cj(this.a.ac().s, this.a.ac().aR().b, this.a.ac().u);
        if (this.d()) {
            return Lists.newArrayList((Object[])new String[]{"Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")", this.a.C, this.a.g.f(), this.a.g.g(), "P: " + this.a.j.b() + ". T: " + this.a.f.z(), this.a.f.A(), "", String.format("Chunk-relative: %d %d %d", cj2.n() & 0xF, cj2.o() & 0xF, cj2.p() & 0xF)});
        }
        pk pk2 = this.a.ac();
        cq cq2 = pk2.aP();
        String string = "Invalid";
        switch (cq2) {
            case c: {
                string = "Towards negative Z";
                break;
            }
            case d: {
                string = "Towards positive Z";
                break;
            }
            case e: {
                string = "Towards negative X";
                break;
            }
            case f: {
                string = "Towards positive X";
            }
        }
        ArrayList arrayList = Lists.newArrayList((Object[])new String[]{"Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")", this.a.C, this.a.g.f(), this.a.g.g(), "P: " + this.a.j.b() + ". T: " + this.a.f.z(), this.a.f.A(), "", String.format("XYZ: %.3f / %.5f / %.3f", this.a.ac().s, this.a.ac().aR().b, this.a.ac().u), String.format("Block: %d %d %d", cj2.n(), cj2.o(), cj2.p()), String.format("Chunk: %d %d %d in %d %d %d", cj2.n() & 0xF, cj2.o() & 0xF, cj2.p() & 0xF, cj2.n() >> 4, cj2.o() >> 4, cj2.p() >> 4), String.format("Facing: %s (%s) (%.1f / %.1f)", new Object[]{cq2, string, Float.valueOf(ns.g((float)pk2.y)), Float.valueOf(ns.g((float)pk2.z))})});
        if (this.a.f != null && this.a.f.e(cj2)) {
            lf lf2;
            amy2 = this.a.f.f(cj2);
            arrayList.add("Biome: " + amy2.a((cj)cj2, (aec)this.a.f.v()).ah);
            arrayList.add("Light: " + amy2.a(cj2, 0) + " (" + amy2.a(ads.a, cj2) + " sky, " + amy2.a(ads.b, cj2) + " block)");
            ok ok2 = this.a.f.E(cj2);
            if (this.a.E() && this.a.G() != null && (lf2 = this.a.G().ap().a(this.a.h.aK())) != null) {
                ok2 = lf2.o.E(new cj((pk)lf2));
            }
            arrayList.add(String.format("Local Difficulty: %.2f (Day %d)", Float.valueOf(ok2.b()), this.a.f.L() / 24000L));
        }
        if (this.a.o != null && this.a.o.a()) {
            arrayList.add("Shader: " + this.a.o.f().b());
        }
        if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            amy2 = this.a.s.a();
            arrayList.add(String.format("Looking at: %d %d %d", amy2.n(), amy2.o(), amy2.p()));
        }
        return arrayList;
    }

    protected List<String> c() {
        long l2 = Runtime.getRuntime().maxMemory();
        long l3 = Runtime.getRuntime().totalMemory();
        long l4 = Runtime.getRuntime().freeMemory();
        long l5 = l3 - l4;
        ArrayList arrayList = Lists.newArrayList((Object[])new String[]{String.format("Java: %s %dbit", System.getProperty("java.version"), this.a.U() ? 64 : 32), String.format("Mem: % 2d%% %03d/%03dMB", l5 * 100L / l2, avv.a(l5), avv.a(l2)), String.format("Allocated: % 2d%% %03dMB", l3 * 100L / l2, avv.a(l3)), "", String.format("CPU: %s", bqs.j()), "", String.format("Display: %dx%d (%s)", Display.getWidth(), Display.getHeight(), GL11.glGetString((int)7936)), GL11.glGetString((int)7937), GL11.glGetString((int)7938)});
        if (this.d()) {
            return arrayList;
        }
        if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj cj2 = this.a.s.a();
            alz alz2 = this.a.f.p(cj2);
            if (this.a.f.G() != adr.g) {
                alz2 = alz2.c().a(alz2, (adq)this.a.f, cj2);
            }
            arrayList.add("");
            arrayList.add(String.valueOf(afh.c.c((Object)alz2.c())));
            for (Map.Entry entry : alz2.b().entrySet()) {
                String string = ((Comparable)entry.getValue()).toString();
                if (entry.getValue() == Boolean.TRUE) {
                    string = a.k + string;
                } else if (entry.getValue() == Boolean.FALSE) {
                    string = a.m + string;
                }
                arrayList.add(((amo)entry.getKey()).a() + ": " + string);
            }
        }
        return arrayList;
    }

    private void e() {
        bfl.i();
        nh nh2 = this.a.aj();
        int n2 = nh2.a();
        int n3 = nh2.b();
        long[] lArray = nh2.c();
        avr avr2 = new avr(this.a);
        int n4 = n2;
        int n5 = 0;
        avv.a(0, avr2.b() - 60, 240, avr2.b(), -1873784752);
        while (n4 != n3) {
            int n6 = nh2.a(lArray[n4], 30);
            int n7 = this.c(ns.a((int)n6, (int)0, (int)60), 0, 30, 60);
            this.b(n5, avr2.b(), avr2.b() - n6, n7);
            ++n5;
            n4 = nh2.b(n4 + 1);
        }
        avv.a(1, avr2.b() - 30 + 1, 14, avr2.b() - 30 + 10, -1873784752);
        this.f.a("60", 2, avr2.b() - 30 + 2, 0xE0E0E0);
        this.a(0, 239, avr2.b() - 30, -1);
        avv.a(1, avr2.b() - 60 + 1, 14, avr2.b() - 60 + 10, -1873784752);
        this.f.a("30", 2, avr2.b() - 60 + 2, 0xE0E0E0);
        this.a(0, 239, avr2.b() - 60, -1);
        this.a(0, 239, avr2.b() - 1, -1);
        this.b(0, avr2.b() - 60, avr2.b(), -1);
        this.b(239, avr2.b() - 60, avr2.b(), -1);
        if (this.a.t.g <= 120) {
            this.a(0, 239, avr2.b() - 60 + this.a.t.g / 2, -16711681);
        }
        bfl.j();
    }

    private int c(int n2, int n3, int n4, int n5) {
        return n2 < n4 ? this.a(-16711936, -256, (float)n2 / (float)n4) : this.a(-256, -65536, (float)(n2 - n4) / (float)(n5 - n4));
    }

    private int a(int n2, int n3, float f2) {
        int n4 = n2 >> 24 & 0xFF;
        int n5 = n2 >> 16 & 0xFF;
        int n6 = n2 >> 8 & 0xFF;
        int n7 = n2 & 0xFF;
        int n8 = n3 >> 24 & 0xFF;
        int n9 = n3 >> 16 & 0xFF;
        int n10 = n3 >> 8 & 0xFF;
        int n11 = n3 & 0xFF;
        int n12 = ns.a((int)((int)((float)n4 + (float)(n8 - n4) * f2)), (int)0, (int)255);
        int n13 = ns.a((int)((int)((float)n5 + (float)(n9 - n5) * f2)), (int)0, (int)255);
        int n14 = ns.a((int)((int)((float)n6 + (float)(n10 - n6) * f2)), (int)0, (int)255);
        int n15 = ns.a((int)((int)((float)n7 + (float)(n11 - n7) * f2)), (int)0, (int)255);
        return n12 << 24 | n13 << 16 | n14 << 8 | n15;
    }

    private static long a(long l2) {
        return l2 / 1024L / 1024L;
    }
}

