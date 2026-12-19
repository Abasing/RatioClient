/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  awe
 *  azq
 *  azr
 *  azt
 *  azv
 *  bnq
 *  com.google.common.collect.Lists
 *  g
 *  g$a
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.Sys
 */
import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.client.Wrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;

public class azo
extends axu {
    private static final Logger a = LogManager.getLogger();
    private final axu f;
    private List<azp> g;
    private List<azp> h;
    private azt i;
    private azv r;
    private boolean s = false;

    public azo(axu axu2) {
        this.f = axu2;
    }

    @Override
    public void b() {
        this.n.add(new awe(2, this.l / 2 - 154, this.m - 48, bnq.a((String)"resourcePack.openFolder", (Object[])new Object[0])));
        this.n.add(new awe(1, this.l / 2 + 4, this.m - 48, bnq.a((String)"gui.done", (Object[])new Object[0])));
        if (!this.s) {
            this.g = Lists.newArrayList();
            this.h = Lists.newArrayList();
            bnm bnm2 = this.j.R();
            bnm2.a();
            ArrayList arrayList = Lists.newArrayList(bnm2.b());
            arrayList.removeAll(bnm2.c());
            for (bnm.a a2 : arrayList) {
                this.g.add((azp)new azr(this, a2));
            }
            for (bnm.a a2 : Lists.reverse(bnm2.c())) {
                this.h.add((azp)new azr(this, a2));
            }
            this.h.add((azp)new azq(this));
        }
        this.i = new azt(this.j, 200, this.m, this.g);
        this.i.i(this.l / 2 - 4 - 200);
        this.i.d(7, 8);
        this.r = new azv(this.j, 200, this.m, this.h);
        this.r.i(this.l / 2 + 4);
        this.r.d(7, 8);
    }

    @Override
    public void k() {
        super.k();
        this.r.p();
        this.i.p();
    }

    public boolean a(azp azp2) {
        return this.h.contains(azp2);
    }

    public List<azp> b(azp azp2) {
        return this.a(azp2) ? this.h : this.g;
    }

    public List<azp> a() {
        return this.g;
    }

    public List<azp> f() {
        return this.h;
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l) {
            if (avs2.k == 2) {
                boolean bl2;
                File file = this.j.R().d();
                String string = file.getAbsolutePath();
                if (g.a() == g.a.d) {
                    try {
                        a.info(string);
                        Runtime.getRuntime().exec(new String[]{"/usr/bin/open", string});
                        return;
                    }
                    catch (IOException iOException) {
                        a.error("Couldn't open file", (Throwable)iOException);
                    }
                } else if (g.a() == g.a.c) {
                    String string2 = String.format("cmd.exe /C start \"Open file\" \"%s\"", string);
                    try {
                        Runtime.getRuntime().exec(string2);
                        return;
                    }
                    catch (IOException iOException) {
                        a.error("Couldn't open file", (Throwable)iOException);
                    }
                }
                boolean object = false;
                try {
                    Class<?> clazz = Class.forName("java.awt.Desktop");
                    Object object2 = clazz.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
                    clazz.getMethod("browse", URI.class).invoke(object2, file.toURI());
                }
                catch (Throwable throwable) {
                    a.error("Couldn't open link", throwable);
                    bl2 = true;
                }
                if (bl2) {
                    a.info("Opening via system class!");
                    Sys.openURL((String)("file://" + string));
                }
            } else if (avs2.k == 1) {
                if (this.s) {
                    ArrayList arrayList = Lists.newArrayList();
                    for (azp azp2 : this.h) {
                        if (!(azp2 instanceof azr)) continue;
                        arrayList.add(((azr)azp2).j());
                    }
                    Collections.reverse(arrayList);
                    this.j.R().a(arrayList);
                    this.j.t.k.clear();
                    this.j.t.l.clear();
                    for (bnm.a a2 : arrayList) {
                        this.j.t.k.add(a2.d());
                        if (a2.f() == 1) continue;
                        this.j.t.l.add(a2.d());
                    }
                    Wrapper.getInstance().checkResourcePacks();
                    this.j.t.b();
                    this.j.e();
                }
                this.j.a(this.f);
            }
        }
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        super.a(n2, n3, n4);
        if (Wrapper.getInstance().hasDisplayedResourcePackWarning()) {
            Wrapper.getInstance().hideResourcePackWarning();
        }
        this.i.b(n2, n3, n4);
        this.r.b(n2, n3, n4);
    }

    @Override
    protected void b(int n2, int n3, int n4) {
        super.b(n2, n3, n4);
    }

    @Override
    public void a(int n2, int n3, float f2) {
        this.c(0);
        this.i.a(n2, n3, f2);
        this.r.a(n2, n3, f2);
        this.a(this.q, bnq.a((String)"resourcePack.title", (Object[])new Object[0]), this.l / 2, 16, 0xFFFFFF);
        this.a(this.q, bnq.a((String)"resourcePack.folderInfo", (Object[])new Object[0]), this.l / 2 - 77, this.m - 26, 0x808080);
        if (Wrapper.getInstance().shouldDisplayResourcePackWarning()) {
            avr avr2 = new avr(this.j);
            int n4 = avr2.a() / 2 - 70;
            int n5 = avr2.b() / 2 - 45;
            avp.a(0, 0, avr2.a(), avr2.b(), -2013265920);
            avp.a(n4, n5, n4 + 140, n5 + 85, -13092808);
            double d2 = 1.25;
            bfl.a(d2, d2, 1.0);
            this.q.a("Notice", (int)((double)(n4 + 52) / d2), (int)((double)(n5 + 5) / d2), -1);
            bfl.a(1.0 / d2, 1.0 / d2, 1.0);
            avp.a(n4 + 1, n5 + 18, n4 + 139, n5 + 19, -14540254);
            double d3 = 0.73;
            bfl.a(d3, d3, 1.0);
            this.q.a("Some of your packs have been", (int)((double)(n4 + 12) / d3), (int)((double)(n5 + 24) / d3), -1);
            this.q.a("disabled due to an unfair advantage", (int)((double)(n4 + 4) / d3), (int)((double)(n5 + 33) / d3), -1);
            double d4 = 0.85;
            bfl.a(d4, d4, 1.0);
            this.q.a("Please report this", (int)((double)(n4 + 14) / d3 / d4), (int)((double)(n5 + 53) / d3 / d4), -1);
            this.q.a("if you believe this is ", (int)((double)(n4 + 74) / d3 / d4), (int)((double)(n5 + 61) / d3 / d4), -1);
            this.q.a("in error!", (int)((double)(n4 + 55) / d3 / d4), (int)((double)(n5 + 69) / d3 / d4), -1);
            this.q.a(" (along with the", (int)((double)(n4 + 73) / d3 / d4), (int)((double)(n5 + 53) / d3 / d4), -11755587);
            this.q.a("resource pack name)", (int)((double)(n4 + 4) / d3 / d4), (int)((double)(n5 + 61) / d3 / d4), -11755587);
            bfl.a(1.0 / d4, 1.0 / d4, 1.0);
            bfl.a(1.0 / d3, 1.0 / d3, 1.0);
            avp.a(n4, n5 + 83, n4 + 100, n5 + 85, -11755587);
            avp.a(n4 + 100, n5 + 83, n4 + 110, n5 + 85, -1);
            avp.a(n4 + 110, n5 + 83, n4 + 140, n5 + 85, -80570);
            Wrapper.getInstance().setDisplayedResourcePackWarning(true);
        }
        super.a(n2, n3, f2);
    }

    public void g() {
        this.s = true;
    }
}

