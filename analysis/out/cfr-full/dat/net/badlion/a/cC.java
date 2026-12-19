/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ahu$a
 *  ahw$a
 *  aiw$a
 *  alz
 *  aml
 *  amm
 *  amo
 *  cj
 *  df
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import java.util.List;
import java.util.Locale;
import net.badlion.a.UT;
import net.badlion.a.XH;
import net.badlion.a.Xk;
import net.badlion.a.aQE;
import net.badlion.a.awF;
import net.badlion.a.awP;
import net.badlion.a.axa;
import net.badlion.a.bY;
import org.apache.logging.log4j.LogManager;

public class cc {
    public static final cc gI = new cc();
    private static final cq[][] gJ = new cq[cq.n.length][];
    private static final cq.a[][] gK = new cq.a[cq.a.values().length][];
    private static final ahw.a[][] gL = new ahw.a[cq.a.values().length][];
    private static final aiw.a[][] gM = new aiw.a[cq.a.values().length][];

    public boolean b(awP awP2, cq cq2, boolean bl2) {
        if (awP2 == null) {
            return false;
        }
        try {
            awF awF2 = awP2.eh();
            axa axa2 = this.b(awF2, cq2, bl2);
            this.a(awP2, cq2);
            awP2.a(axa2);
            for (UT uT2 : awP2.eh().bkN()) {
                awP2.a(uT2);
            }
            return true;
        }
        catch (a a2) {
            LogManager.getLogger().error(a2.getMessage());
        }
        catch (Exception exception) {
            LogManager.getLogger().fatal("Something went wrong!", (Throwable)exception);
        }
        return false;
    }

    private void a(awP awP2, cq cq2) {
        XH xH2 = awP2.em();
        switch (cq2) {
            case a: 
            case b: {
                int n2 = (awP2.eh().getWidth() - awP2.eh().getLength()) / 2;
                xH2.Q(xH2.getX() + n2, xH2.getY(), xH2.getZ() - n2);
                break;
            }
            case c: 
            case d: {
                int n3 = (awP2.eh().getWidth() - awP2.eh().getHeight()) / 2;
                xH2.Q(xH2.getX() + n3, xH2.getY() - n3, xH2.getZ());
                break;
            }
            case e: 
            case f: {
                int n4 = (awP2.eh().getHeight() - awP2.eh().getLength()) / 2;
                xH2.Q(xH2.getX(), xH2.getY() + n4, xH2.getZ() - n4);
                break;
            }
        }
    }

    public axa b(awF awF2, cq cq2, boolean bl2) {
        Xk xk2;
        UT uT2;
        Object object2;
        df df2 = this.a(cq2, awF2.getWidth(), awF2.getHeight(), awF2.getLength());
        axa axa2 = new axa(awF2.getIcon(), df2.n(), df2.o(), df2.p());
        XH xH2 = new XH();
        XH xH3 = new XH();
        for (Object object2 : cj.b((cj)new cj(0, 0, 0), (cj)new cj(awF2.getWidth() - 1, awF2.getHeight() - 1, awF2.getLength() - 1))) {
            xH3.Q(object2.n(), object2.o(), object2.p());
            uT2 = ((aQE)awF2.k(xH3)).bJL();
            xk2 = this.b((alz)uT2, cq2, bl2);
            axa2.a(this.b(xH3, cq2, df2, xH2), new aQE((alz)xk2));
        }
        List<UT> list = awF2.bkN();
        object2 = list.iterator();
        while (object2.hasNext()) {
            uT2 = (UT)object2.next();
            xk2 = uT2.ZB();
            uT2.c(this.b(xk2, cq2, df2, xH2));
            axa2.a(uT2.ZB(), uT2);
        }
        return axa2;
    }

    private df a(cq cq2, int n2, int n3, int n4) {
        switch (cq2) {
            case a: 
            case b: {
                return new df(n4, n3, n2);
            }
            case c: 
            case d: {
                return new df(n3, n2, n4);
            }
            case e: 
            case f: {
                return new df(n2, n4, n3);
            }
        }
        throw new a("'%s' is not a valid axis!", cq2.l());
    }

    private Xk b(Xk xk2, cq cq2, df df2, XH xH2) {
        switch (cq2) {
            case a: {
                return xH2.Q(xk2.getZ(), xk2.getY(), df2.p() - 1 - xk2.getX());
            }
            case b: {
                return xH2.Q(df2.n() - 1 - xk2.getZ(), xk2.getY(), xk2.getX());
            }
            case c: {
                return xH2.Q(df2.n() - 1 - xk2.getY(), xk2.getX(), xk2.getZ());
            }
            case d: {
                return xH2.Q(xk2.getY(), df2.o() - 1 - xk2.getX(), xk2.getZ());
            }
            case e: {
                return xH2.Q(xk2.getX(), df2.o() - 1 - xk2.getZ(), xk2.getY());
            }
            case f: {
                return xH2.Q(xk2.getX(), xk2.getZ(), df2.p() - 1 - xk2.getY());
            }
        }
        throw new a("'%s' is not a valid axis!", cq2.l());
    }

    private alz b(alz alz2, cq cq2, boolean bl2) {
        ahw.a a2;
        ahu.a a3;
        amo amo2 = bY.a(alz2, "facing");
        if (amo2 instanceof aml) {
            a3 = alz2.b(amo2);
            if (a3 instanceof cq) {
                a2 = cc.b(cq2, (cq)a3);
                if (amo2.c().contains(a2)) {
                    return alz2.a(amo2, a2);
                }
            }
        } else if (amo2 instanceof amm) {
            if (ahu.a.class.isAssignableFrom(amo2.b())) {
                a3 = (ahu.a)alz2.b(amo2);
                a2 = cc.b(cq2, a3);
                if (amo2.c().contains(a2)) {
                    return alz2.a(amo2, a2);
                }
            }
        } else if (amo2 != null) {
            LogManager.getLogger().error("'{}': found 'facing' property with unknown type {}", afh.c.c((Object)alz2.c()), (Object)amo2.getClass().getSimpleName());
        }
        if ((a3 = bY.a(alz2, "axis")) instanceof amm) {
            if (cq.a.class.isAssignableFrom(a3.b())) {
                a2 = (cq.a)((Object)alz2.b((amo)a3));
                cq.a a4 = cc.a(cq2, a2);
                return alz2.a((amo)a3, (Comparable)((Object)a4));
            }
            if (ahw.a.class.isAssignableFrom(a3.b())) {
                a2 = (ahw.a)alz2.b((amo)a3);
                ahw.a a5 = cc.a(cq2, a2);
                return alz2.a((amo)a3, (Comparable)a5);
            }
        } else if (a3 != null) {
            LogManager.getLogger().error("'{}': found 'axis' property with unknown type {}", afh.c.c((Object)alz2.c()), (Object)a3.getClass().getSimpleName());
        }
        if ((a2 = bY.a(alz2, "variant")) instanceof amm && aiw.a.class.isAssignableFrom(a2.b())) {
            aiw.a a6 = (aiw.a)alz2.b((amo)a2);
            aiw.a a7 = cc.a(cq2, a6);
            return alz2.a((amo)a2, (Comparable)a7);
        }
        if (!(bl2 || amo2 == null && a3 == null)) {
            throw new a("'%s' cannot be rotated around '%s'", new Object[]{afh.c.c((Object)alz2.c()), cq2});
        }
        return alz2;
    }

    private static cq b(cq cq2, cq cq3) {
        return gJ[cq2.ordinal()][cq3.ordinal()];
    }

    private static cq.a a(cq cq2, cq.a a2) {
        return gK[cq2.k().ordinal()][a2.ordinal()];
    }

    private static ahw.a a(cq cq2, ahw.a a2) {
        return gL[cq2.k().ordinal()][a2.ordinal()];
    }

    private static aiw.a a(cq cq2, aiw.a a2) {
        return gM[cq2.k().ordinal()][a2.ordinal()];
    }

    private static ahu.a b(cq cq2, ahu.a a2) {
        cq cq3 = cq2.k().b() && a2.c().k().b() ? (a2 == ahu.a.g || a2 == ahu.a.a ? cq.c : cq.e) : a2.c();
        cq cq4 = cc.b(cq2, a2.c());
        return ahu.a.a((cq)cq4, (cq)cq3);
    }

    static {
        cc.gJ[cq.a.ordinal()] = new cq[]{cq.a, cq.b, cq.e, cq.f, cq.d, cq.c};
        cc.gJ[cq.b.ordinal()] = new cq[]{cq.a, cq.b, cq.f, cq.e, cq.c, cq.d};
        cc.gJ[cq.c.ordinal()] = new cq[]{cq.f, cq.e, cq.c, cq.d, cq.a, cq.b};
        cc.gJ[cq.d.ordinal()] = new cq[]{cq.e, cq.f, cq.c, cq.d, cq.b, cq.a};
        cc.gJ[cq.e.ordinal()] = new cq[]{cq.c, cq.d, cq.b, cq.a, cq.e, cq.f};
        cc.gJ[cq.f.ordinal()] = new cq[]{cq.d, cq.c, cq.a, cq.b, cq.e, cq.f};
        cc.gK[cq.a.a.ordinal()] = new cq.a[]{cq.a.a, cq.a.c, cq.a.b};
        cc.gK[cq.a.b.ordinal()] = new cq.a[]{cq.a.c, cq.a.b, cq.a.a};
        cc.gK[cq.a.c.ordinal()] = new cq.a[]{cq.a.b, cq.a.a, cq.a.c};
        cc.gL[cq.a.a.ordinal()] = new ahw.a[]{ahw.a.a, ahw.a.c, ahw.a.b, ahw.a.d};
        cc.gL[cq.a.b.ordinal()] = new ahw.a[]{ahw.a.c, ahw.a.b, ahw.a.a, ahw.a.d};
        cc.gL[cq.a.c.ordinal()] = new ahw.a[]{ahw.a.b, ahw.a.a, ahw.a.c, ahw.a.d};
        cc.gM[cq.a.a.ordinal()] = new aiw.a[]{aiw.a.a, aiw.a.b, aiw.a.e, aiw.a.d, aiw.a.c};
        cc.gM[cq.a.b.ordinal()] = new aiw.a[]{aiw.a.a, aiw.a.b, aiw.a.c, aiw.a.e, aiw.a.d};
        cc.gM[cq.a.c.ordinal()] = new aiw.a[]{aiw.a.a, aiw.a.b, aiw.a.d, aiw.a.c, aiw.a.e};
    }

    public static class a
    extends Exception {
        a(String string, Object ... objectArray) {
            super(String.format(Locale.ROOT, string, objectArray));
        }
    }
}

