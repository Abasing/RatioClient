/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  com.google.common.collect.Lists
 *  ew
 *  ew$a
 *  ez
 *  ns
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Mouse
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.Xl;
import net.badlion.a.aQu;
import net.badlion.a.aQw;
import net.badlion.a.afn;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.I;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Mouse;

public class avt
extends avp {
    private static final Logger a = LogManager.getLogger();
    private final ave f;
    private final List<String> g = Lists.newArrayList();
    public final List<ava> h = Lists.newArrayList();
    private final List<ava> i = Lists.newArrayList();
    private final Map<ava, eu> drawnChatLineToText = new HashMap<ava, eu>();
    private int j;
    private boolean k;

    public avt(ave ave2) {
        this.f = ave2;
    }

    public void a(int n2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getChat().bdD()) {
            return;
        }
        if (this.f.t.m != wn.b.c) {
            I i2 = Wrapper.getInstance().getActiveModProfile().getChat();
            int n3 = this.i();
            boolean bl2 = false;
            int n4 = 0;
            int n5 = this.i.size();
            float f2 = this.f.t.q * 0.9f + 0.1f;
            boolean bl3 = db.getInstance().fD().shouldRender();
            if (n5 > 0 || bl3) {
                int n6;
                int n7;
                int n8;
                int n9;
                if (this.e() || bl3) {
                    bl2 = true;
                }
                float f3 = this.h();
                int n10 = ns.f((float)((float)this.f() / f3));
                aF.glPushMatrix();
                aF.glTranslatef(2.0f, 20.0f, 0.0f);
                aF.glScalef(f3, f3, 1.0f);
                int n11 = i2.bdu() + 9;
                for (n9 = 0; n9 + this.j < this.i.size() && n9 < n3; ++n9) {
                    boolean bl4;
                    ava ava2 = this.i.get(n9 + this.j);
                    if (ava2 == null || (n8 = n2 - ava2.b()) >= 200 && !bl2) continue;
                    double d2 = (double)n8 / 200.0;
                    d2 = 1.0 - d2;
                    d2 *= 10.0;
                    d2 = ns.a((double)d2, (double)0.0, (double)1.0);
                    d2 *= d2;
                    n7 = (int)(255.0 * d2);
                    if (bl2) {
                        n7 = 255;
                    }
                    n7 = (int)((float)n7 * f2);
                    ++n4;
                    if (n7 <= 3) continue;
                    n6 = i2.bdt();
                    if (n9 == 0 && i2.isEnabled() && i2.bdF().booleanValue()) {
                        float f4 = System.currentTimeMillis() - ava2.a().getDate().getTime();
                        float f5 = i2.bdG().floatValue() * 1000.0f;
                        n11 = f4 >= 0.0f && f4 <= f5 ? (int)((float)n11 - f4 / f5 * 9.0f) : (n11 -= 9);
                    } else {
                        n11 -= 9;
                    }
                    avt.a(n6, n11 - 9, n6 + n10 + 4, n11, i2.isEnabled() ? i2.bdx().brc() : n7 / 2 << 24);
                    eu eu2 = ava2.a();
                    String string = i2.a(eu2.getDate());
                    if (string != null) {
                        eu2 = new fa(string).a(eu2);
                    }
                    if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.aUZ()) {
                        eu2 = (eu)db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.a(new aQu(eu2), true).ajt();
                    }
                    if (!(bl4 = db.jn.Mm())) {
                        bfl.l();
                    }
                    if (bl4) {
                        db.jn.a(bk.b.GUI_INGAME_BLUR, ava2.getRenderStringId(), (Xl)new aQu(eu2), n6, n11 - 8, 0xFFFFFF + (n7 << 24), true);
                    } else {
                        this.f.k.a(eu2.d(), (float)n6, (float)(n11 - 8), 0xFFFFFF + (n7 << 24));
                    }
                    if (bl4) continue;
                    bfl.c();
                    bfl.k();
                }
                if (bl2 && n5 != 0) {
                    n9 = this.f.k.a;
                    aF.glTranslatef(-3.0f, 0.0f, 0.0f);
                    int n12 = n5 * n9 + n5;
                    n8 = n4 * n9 + n4;
                    int n13 = this.j * n8 / n5;
                    int n14 = n8 * n8 / n12;
                    if (n12 != n8) {
                        n7 = n13 > 0 ? 170 : 96;
                        n6 = this.k ? 0xCC3333 : 0x3333AA;
                        avt.a(i2.bdt(), -n13 + i2.bdu(), 2 + i2.bdt(), -n13 - n14 + i2.bdu(), n6 + (n7 << 24));
                        avt.a(2 + i2.bdt(), -n13 + i2.bdu(), 1 + i2.bdt(), -n13 - n14 + i2.bdu(), 0xCCCCCC + (n7 << 24));
                    }
                }
                aF.glPopMatrix();
            }
        }
    }

    public void a() {
        this.i.clear();
        this.h.clear();
        this.g.clear();
        this.drawnChatLineToText.clear();
    }

    public void a(eu eu2) {
        this.a(eu2, 0);
    }

    public void a(eu eu2, int n2) {
        aQu aQu2 = new aQu(eu2.f());
        ArrayList<Xl> arrayList = new ArrayList<Xl>();
        for (eu eu3 : this.splitForRender(eu2)) {
            arrayList.add(new aQu(eu3));
        }
        eO eO2 = new eO(aQu2, arrayList, () -> new aQw(this.i));
        Wrapper.getInstance().getActiveModProfile().passEvent(eO2);
        if (eO2.isCancelled()) {
            return;
        }
        aQu2 = (aQu)eO2.kE();
        aQu2 = (aQu)db.getInstance().getWrapper().getActiveModProfile().getChat().B(aQu2);
        eu2 = aQu2.bJH();
        this.a(eu2, n2, this.f.q.e(), false);
        a.info("[CHAT] " + eu2.c());
    }

    private List<eu> splitForRender(eu eu2) {
        I i2 = Wrapper.getInstance().getActiveModProfile().getChat();
        int n2 = ns.d((float)((float)this.f() / this.h()));
        int n3 = this.f.k.a(i2.a(eu2.getDate()));
        return avu.a(eu2, n2 - n3, this.f.k, false, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(eu eu2, int n2, int n3, boolean bl2) {
        boolean bl3 = net.badlion.clientcommon.util.h.cCx;
        net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
        eu2 = (eu)afn.nickManager.apply(new aQu(eu2)).ajt();
        try {
            if (n2 != 0) {
                this.c(n2);
            }
            List<eu> list = this.splitForRender(eu2);
            boolean bl4 = this.e();
            for (eu object : list) {
                if (bl4 && this.j > 0) {
                    this.k = true;
                    this.b(1);
                }
                this.i.add(0, new ava(n3, object, n2));
                this.drawnChatLineToText.put(this.i.get(0), eu2);
            }
            I i2 = db.getInstance().getWrapper().getActiveModProfile().getChat();
            if (!i2.bdv().getValue().booleanValue()) {
                while (this.i.size() > i2.bdw().getValue().intValue()) {
                    ava ava2 = this.i.remove(this.i.size() - 1);
                    this.drawnChatLineToText.remove(ava2);
                }
            }
            if (!bl2) {
                this.h.add(0, new ava(n3, eu2, n2));
                if (!i2.bdv().getValue().booleanValue()) {
                    while (this.h.size() > i2.bdw().getValue().intValue()) {
                        this.h.remove(this.h.size() - 1);
                    }
                }
            }
        }
        finally {
            net.badlion.clientcommon.util.h.cCx = bl3;
        }
    }

    public void b() {
        this.i.clear();
        this.drawnChatLineToText.clear();
        this.d();
        for (int i2 = this.h.size() - 1; i2 >= 0; --i2) {
            ava ava2 = this.h.get(i2);
            this.a(ava2.a(), ava2.c(), ava2.b(), true);
        }
    }

    public List<String> c() {
        return this.g;
    }

    public void a(String string) {
        if (this.g.isEmpty() || !this.g.get(this.g.size() - 1).equals(string)) {
            this.g.add(string);
        }
    }

    public void d() {
        this.j = 0;
        this.k = false;
    }

    public void b(int n2) {
        ew ew2;
        ez ez2;
        eu eu2 = this.a(Mouse.getX(), Mouse.getY());
        if (eu2 != null && !(ez2 = eu2.b()).g() && (ew2 = ez2.i()) != null && ew2.a() == ew.a.a) {
            return;
        }
        this.j += n2;
        int n3 = this.i.size();
        if (this.j > n3 - this.i()) {
            this.j = n3 - this.i();
        }
        if (this.j <= 0) {
            this.j = 0;
            this.k = false;
        }
        db.jK.bz(0);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public eu a(int n2, int n3) {
        boolean bl2 = net.badlion.clientcommon.util.h.cCx;
        net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
        I i2 = Wrapper.getInstance().getActiveModProfile().getChat();
        try {
            ava ava2;
            if (!this.e()) {
                eu eu2 = null;
                return eu2;
            }
            avr avr2 = new avr(this.f);
            int n4 = avr2.e();
            float f2 = this.h();
            int n5 = n2 / n4 - 3;
            int n6 = n3 / n4 - 27;
            n5 = ns.d((float)((float)n5 / f2));
            n6 = ns.d((float)((float)n6 / f2));
            n5 += i2.bdt();
            n6 += i2.bdu();
            if (this.i.size() > 0) {
                ava2 = this.i.get(0);
                float f3 = System.currentTimeMillis() - ava2.a().getDate().getTime();
                float f4 = i2.bdG().floatValue() * 1000.0f;
                if (f3 >= 0.0f && f3 <= f4) {
                    n5 = (int)((float)n5 + f3 / f4 * 9.0f);
                }
            }
            if (n5 >= 0 && n6 >= 0) {
                int n7 = Math.min(this.i(), this.i.size());
                if (n5 <= ns.d((float)((float)this.f() / this.h())) && n6 < this.f.k.a * n7 + n7 && n6 < this.g()) {
                    int n8 = n6 / this.f.k.a + this.j;
                    if (n8 >= 0 && n8 < this.i.size()) {
                        ava ava3 = this.i.get(n8);
                        String string = a.a((String)this.drawnChatLineToText.get(ava3).c());
                        i2.kw(string);
                        int n9 = 0;
                        n9 += this.f.k.a(i2.a(ava3.a().getDate()));
                        for (eu eu3 : ava3.a()) {
                            if (!(eu3 instanceof fa) || (n9 += this.f.k.a(avu.a(((fa)((Object)eu3)).g(), false))) <= n5) continue;
                            eu eu4 = eu3;
                            return eu4;
                        }
                    }
                    eu eu5 = null;
                    return eu5;
                }
                eu eu6 = null;
                return eu6;
            }
            i2.kw(null);
            ava2 = null;
            return ava2;
        }
        finally {
            net.badlion.clientcommon.util.h.cCx = bl2;
        }
    }

    public boolean e() {
        return this.f.m instanceof awv;
    }

    public void c(int n2) {
        ava ava2;
        Iterator<ava> iterator = this.i.iterator();
        while (iterator.hasNext()) {
            ava2 = iterator.next();
            if (ava2.c() != n2) continue;
            iterator.remove();
            this.drawnChatLineToText.remove(ava2);
        }
        iterator = this.h.iterator();
        while (iterator.hasNext()) {
            ava2 = iterator.next();
            if (ava2.c() != n2) continue;
            iterator.remove();
            break;
        }
    }

    public int f() {
        return avt.a(this.f.t.F);
    }

    public int g() {
        return avt.b(this.e() || db.getInstance().fD().shouldRender() ? this.f.t.H : this.f.t.G);
    }

    public float h() {
        return this.f.t.E;
    }

    public static int a(float f2) {
        int n2 = 320;
        int n3 = 40;
        return ns.d((float)(f2 * (float)(n2 - n3) + (float)n3));
    }

    public static int b(float f2) {
        int n2 = 180;
        int n3 = 20;
        return ns.d((float)(f2 * (float)(n2 - n3) + (float)n3));
    }

    public int i() {
        return this.g() / 9;
    }
}

