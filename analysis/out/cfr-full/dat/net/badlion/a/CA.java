/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ahu$a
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

public class ca {
    public static final ca gH = new ca();

    public boolean a(awP awP2, cq cq2, boolean bl2) {
        if (awP2 == null) {
            return false;
        }
        try {
            awF awF2 = awP2.eh();
            axa axa2 = this.a(awF2, cq2, bl2);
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

    public axa a(awF awF2, cq cq2, boolean bl2) {
        Xk xk2;
        UT uT2;
        Object object2;
        df df2 = new df(awF2.getWidth(), awF2.getHeight(), awF2.getLength());
        axa axa2 = new axa(awF2.getIcon(), df2.n(), df2.o(), df2.p());
        XH xH2 = new XH();
        XH xH3 = new XH();
        for (Object object2 : cj.b((cj)new cj(0, 0, 0), (cj)new cj(awF2.getWidth() - 1, awF2.getHeight() - 1, awF2.getLength() - 1))) {
            xH3.Q(object2.n(), object2.o(), object2.p());
            uT2 = ((aQE)awF2.k(xH3)).bJL();
            xk2 = this.a((alz)uT2, cq2, bl2);
            axa2.a((Xk)this.a(xH3, cq2, df2, xH2), new aQE((alz)xk2));
        }
        List<UT> list = awF2.bkN();
        object2 = list.iterator();
        while (object2.hasNext()) {
            uT2 = (UT)object2.next();
            xk2 = uT2.ZB();
            uT2.c(this.a(xk2, cq2, df2, xH2));
            axa2.a(uT2.ZB(), uT2);
        }
        return axa2;
    }

    private XH a(Xk xk2, cq cq2, df df2, XH xH2) {
        switch (cq2) {
            case a: 
            case b: {
                return xH2.Q(xk2.getX(), df2.o() - 1 - xk2.getY(), xk2.getZ());
            }
            case c: 
            case d: {
                return xH2.Q(xk2.getX(), xk2.getY(), df2.p() - 1 - xk2.getZ());
            }
            case e: 
            case f: {
                return xH2.Q(df2.n() - 1 - xk2.getX(), xk2.getY(), xk2.getZ());
            }
        }
        throw new a("'%s' is not a valid axis!", cq2.l());
    }

    private alz a(alz alz2, cq cq2, boolean bl2) {
        amo amo2 = bY.a(alz2, "facing");
        if (amo2 instanceof aml) {
            Comparable comparable = alz2.b(amo2);
            if (comparable instanceof cq) {
                cq cq3 = ca.a(cq2, (cq)((Object)comparable));
                if (amo2.c().contains((Object)cq3)) {
                    return alz2.a(amo2, (Comparable)((Object)cq3));
                }
            }
        } else if (amo2 instanceof amm) {
            if (ahu.a.class.isAssignableFrom(amo2.b())) {
                ahu.a a2 = (ahu.a)alz2.b(amo2);
                ahu.a a3 = ca.a(cq2, a2);
                if (amo2.c().contains(a3)) {
                    return alz2.a(amo2, (Comparable)a3);
                }
            }
        } else if (amo2 != null) {
            LogManager.getLogger().error("'{}': found 'facing' property with unknown type {}", afh.c.c((Object)alz2.c()), (Object)amo2.getClass().getSimpleName());
        }
        if (!bl2 && amo2 != null) {
            throw new a("'%s' cannot be flipped across '%s'", new Object[]{afh.c.c((Object)alz2.c()), cq2});
        }
        return alz2;
    }

    private static cq a(cq cq2, cq cq3) {
        if (cq2.k() == cq3.k()) {
            return cq3.d();
        }
        return cq3;
    }

    private static ahu.a a(cq cq2, ahu.a a2) {
        if (cq2.k() != a2.c().k()) {
            return a2;
        }
        cq cq3 = a2 == ahu.a.f || a2 == ahu.a.h ? cq.c : (a2 == ahu.a.g || a2 == ahu.a.a ? cq.e : a2.c());
        cq cq4 = ca.a(cq2, a2.c());
        return ahu.a.a((cq)cq4, (cq)cq3);
    }

    public static class a
    extends Exception {
        a(String string, Object ... objectArray) {
            super(String.format(Locale.ROOT, string, objectArray));
        }
    }
}

