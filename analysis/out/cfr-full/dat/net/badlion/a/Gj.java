/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.ImmutableList
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.WD;
import net.badlion.a.Xv;
import net.badlion.a.aBS;
import net.badlion.a.db;
import net.badlion.a.gk;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.yQ;
import net.badlion.clientcommon.util.aP;

public abstract class gj {
    public static final String rQ = LC.cW("Badlion Keybinds");
    public final Map<String, List<gn>> rR = new HashMap<String, List<gn>>();
    private boolean rS = false;

    public void clear() {
        this.rR.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(gn gn2) {
        Object object;
        String string = this.a(gn2.mr());
        aBS aBS2 = gn2.mr().mm();
        if (aBS2 != null) {
            object = null;
            if (aBS2.is1_14AndUp() && !db.getInstance().fr().is1_14AndUp()) {
                object = (Xv.a)((Object)Xv.aOg.inverse().get((Object)gn2.mr().mh()));
            } else if (!aBS2.is1_14AndUp() && db.getInstance().fr().is1_14AndUp()) {
                object = (Xv.a)((Object)Xv.aOg.get((Object)gn2.mr().mh()));
            }
            if (object != null) {
                string = this.a(gn2.mr(), (Xv.a)((Object)object));
            }
        }
        object = this;
        synchronized (object) {
            List<gn> list = this.rR.get(string);
            if (list == null) {
                list = new ArrayList<gn>();
                this.rR.put(string, list);
            }
            list.add(gn2);
        }
    }

    public void a(gn[] gnArray) {
        for (gn gn2 : gnArray) {
            this.a(gn2);
        }
    }

    public void f(Collection<gn> collection) {
        for (gn gn2 : collection) {
            this.a(gn2);
        }
    }

    public void b(gn gn2) {
        Iterator<Map.Entry<String, List<gn>>> iterator = this.rR.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, List<gn>> entry = iterator.next();
            entry.getValue().remove(gn2);
            if (entry.getValue().size() != 0) continue;
            iterator.remove();
        }
        this.mb();
    }

    public void e(List<gn> list) {
        for (gn gn2 : list) {
            this.b(gn2);
        }
    }

    @Deprecated
    public gk[] lZ() {
        return new gk[0];
    }

    public Collection<String> ma() {
        HashSet<String> hashSet = new HashSet<String>();
        for (List<gn> list : this.rR.values()) {
            for (gn gn2 : list) {
                hashSet.add(gn2.mq());
            }
        }
        ArrayList arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        return arrayList;
    }

    @Deprecated
    public boolean c(int n2, Object object) {
        return this.b(new gm(db.jG.dL(n2), false, false, false), "") != null;
    }

    public String a(gm gm2, String string) {
        String string2;
        gn gn2 = this.b(gm2, string);
        if (gn2 != null) {
            string2 = gn2.getName();
        } else {
            if (gm2.mi().booleanValue() || gm2.mj().booleanValue() || gm2.mk().booleanValue()) {
                return null;
            }
            if (gm2.mh() == Xv.a.KEY_UNKNOWN || gm2.mo()) {
                return null;
            }
            string2 = db.jI.a(db.jG.j(gm2.mh()), null);
        }
        return string2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public gn b(gm gm2, String string) {
        if (gm2.mh() == Xv.a.KEY_UNKNOWN) {
            return null;
        }
        gj gj2 = this;
        synchronized (gj2) {
            for (List<gn> list : this.rR.values()) {
                for (gn gn2 : list) {
                    gm gm3 = gn2.mr();
                    if (gm3 == null || (gm2.mo() || gm3.mo()) && !string.equals(gn2.mq()) || gm3 == gm2 || gm3.equals(gm2) || !gm3.mh().equals((Object)gm2.mh()) || !gm3.mi().getValue().equals(gm2.mi().getValue()) || !gm3.mj().getValue().equals(gm2.mj().getValue()) || !gm3.mk().getValue().equals(gm2.mk().getValue())) continue;
                    return gn2;
                }
            }
        }
        return null;
    }

    public boolean b(int n2, WD wD2) {
        if (n2 == 0) {
            return false;
        }
        if (this.b(new gm(db.jG.dL(n2), false, false, false), "") != null) {
            return true;
        }
        return this.c(n2, wD2);
    }

    public boolean c(gm gm2, String string) {
        boolean bl2;
        if (gm2.mh() == Xv.a.KEY_UNKNOWN) {
            return false;
        }
        if (gm2.mi().booleanValue() || gm2.mj().booleanValue() || gm2.mk().booleanValue()) {
            return false;
        }
        boolean bl3 = bl2 = this.b(gm2, string) != null;
        if (!bl2 && !gm2.mo()) {
            bl2 = this.c(db.jG.j(gm2.mh()), null);
        }
        return bl2;
    }

    public boolean e(int n2, boolean bl2) {
        boolean bl3 = this.f(n2, bl2);
        boolean bl4 = this.c(n2, null);
        if (bl3 && !bl4) {
            this.rS = true;
        }
        return bl3 && !bl4;
    }

    private boolean f(int n2, boolean bl2) {
        boolean bl3 = aP.bBE();
        boolean bl4 = aP.bBH();
        boolean bl5 = aP.bBF();
        Xv.a a2 = db.jG.dL(n2);
        if (a2 == Xv.a.KEY_UNKNOWN) {
            return false;
        }
        if (aP.bBI() && a2 != Xv.a.KEY_F3) {
            return false;
        }
        if (db.jG.l(a2)) {
            bl3 = false;
        } else if (db.jG.m(a2)) {
            bl4 = false;
        } else if (db.jG.n(a2)) {
            bl5 = false;
        }
        String string = this.a(bl3, bl4, bl5, a2);
        List<gn> list = this.rR.get(string);
        if ((bl3 || bl5) && list == null) {
            string = this.a(false, bl4, false, a2);
            list = this.rR.get(string);
        }
        if (list == null) {
            return false;
        }
        for (gn gn2 : list) {
            Boolean bl6;
            Function<Boolean, Boolean> function;
            if (gn2 == null || gn2.mr() == null || yQ.Ai() && !gn2.mu() || (function = gn2.ms()) == null || (bl6 = (Boolean)function.apply((Object)bl2)) == null || !bl6.booleanValue()) continue;
            return true;
        }
        return false;
    }

    public String a(boolean bl2, boolean bl3, boolean bl4, Xv.a a2) {
        String string = "";
        if (bl2) {
            string = "BLC_CTRL_";
        } else if (bl3) {
            string = "BLC_ALT_";
        } else if (bl4) {
            string = "BLC_SHIFT_";
        }
        string = string + a2.name();
        return string;
    }

    public String a(gm gm2, Xv.a a2) {
        if (gm2.mi().getValue().booleanValue()) {
            return this.a(true, false, false, a2);
        }
        if (gm2.mj().getValue().booleanValue()) {
            return this.a(false, true, false, a2);
        }
        if (gm2.mk().getValue().booleanValue()) {
            return this.a(false, false, true, a2);
        }
        return this.a(false, false, false, a2);
    }

    public String a(gm gm2) {
        return this.a(gm2, gm2.mh());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void mb() {
        ArrayList<gn> arrayList = new ArrayList<gn>();
        gj gj2 = this;
        synchronized (gj2) {
            for (List<gn> list : this.rR.values()) {
                arrayList.addAll(list);
            }
            this.rR.clear();
        }
        for (gn gn2 : arrayList) {
            this.a(gn2);
        }
    }

    public void mc() {
    }

    public void md() {
        ImmutableList immutableList = ImmutableList.copyOf(this.rR.values());
        for (List list : immutableList) {
            for (gn gn2 : list) {
                gn2.mr().reset();
            }
        }
        this.mb();
        db.getInstance().getModProfileManager().aoe();
    }

    public boolean c(int n2, WD wD2) {
        return this.a(n2, wD2) != null;
    }

    public abstract String a(int var1, WD var2);

    public abstract gk a(String var1, Xv.a var2);

    public abstract gk a(String var1, Xv.a var2, String var3);

    public abstract void cK();

    public boolean z(int n2) {
        return n2 == db.jG.j(Xv.a.KEY_ESCAPE);
    }

    public Collection<gn> me() {
        ArrayList<gn> arrayList = new ArrayList<gn>();
        for (List<gn> list : this.rR.values()) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public boolean mf() {
        return this.rS;
    }

    public void mg() {
        this.rS = false;
    }
}

