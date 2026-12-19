/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adg
 *  ady$c
 *  amv
 *  amx
 *  cj
 *  com.google.common.collect.Lists
 *  nq
 *  nu
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  pt
 */
import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.db;
import net.badlion.a.eQ;
import net.badlion.a.eR;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bcz
implements amv {
    private static final Logger a = LogManager.getLogger();
    private amy b;
    private nq<amy> c = new nq();
    public List<amy> d = Lists.newArrayList();
    private adm e;

    public bcz(adm adm2) {
        this.b = new amx(adm2, 0, 0);
        this.e = adm2;
    }

    public boolean a(int n2, int n3) {
        return true;
    }

    public void b(int n2, int n3) {
        amy amy2 = this.d(n2, n3);
        if (!amy2.f()) {
            amy2.d();
        }
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new eR(n2, n3));
        this.c.d(adg.a((int)n2, (int)n3));
        this.d.remove(amy2);
    }

    public amy c(int n2, int n3) {
        amy amy2 = new amy(this.e, n2, n3);
        this.c.a(adg.a((int)n2, (int)n3), (Object)amy2);
        this.d.add(amy2);
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new eQ(n2, n3));
        amy2.c(true);
        return amy2;
    }

    public amy d(int n2, int n3) {
        amy amy2 = (amy)this.c.a(adg.a((int)n2, (int)n3));
        return amy2 == null ? this.b : amy2;
    }

    public boolean a(boolean bl2, nu nu2) {
        return true;
    }

    public void c() {
    }

    public boolean d() {
        long l2 = System.currentTimeMillis();
        for (amy amy2 : this.d) {
            amy2.b(System.currentTimeMillis() - l2 > 5L);
        }
        if (System.currentTimeMillis() - l2 > 100L) {
            a.info("Warning: Clientside chunk ticking took {} ms", new Object[]{System.currentTimeMillis() - l2});
        }
        return false;
    }

    public boolean e() {
        return false;
    }

    public void a(amv amv2, int n2, int n3) {
    }

    public boolean a(amv amv2, amy amy2, int n2, int n3) {
        return false;
    }

    public String f() {
        return "MultiplayerChunkCache: " + this.c.a() + ", " + this.d.size();
    }

    public List<ady.c> a(pt pt2, cj cj2) {
        return null;
    }

    public cj a(adm adm2, String string, cj cj2) {
        return null;
    }

    public int g() {
        return this.d.size();
    }

    public void a(amy amy2, int n2, int n3) {
    }

    public amy a(cj cj2) {
        return this.d(cj2.n() >> 4, cj2.p() >> 4);
    }
}

