/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  nm
 *  org.lwjgl.input.Keyboard
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import net.badlion.a.WD;
import net.badlion.a.aQh;
import net.badlion.a.db;
import net.badlion.a.fp;
import net.badlion.a.yM;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aP;
import org.lwjgl.input.Keyboard;

public class avb
implements Comparable<avb> {
    public static final nm<avb> b = new nm();
    private static final List<avb> a = Lists.newArrayList();
    private static final Set<String> c = Sets.newHashSet();
    private final String d;
    private final int e;
    private final String f;
    private int g;
    private boolean h;
    private int i;
    private WD badlionKeyBinding;

    public static void a(int n2) {
        avb avb2;
        if (n2 != 0 && (avb2 = (avb)b.a(n2)) != null) {
            ++avb2.i;
        }
    }

    public static void a(int n2, boolean bl2) {
        Object object;
        int n3 = yM.TF;
        db.jH.k(n2, bl2);
        if (!Keyboard.isRepeatEvent() || n2 < 0) {
            object = new fp(n2, bl2, aP.bBE(), aP.bBH(), aP.bBF());
            boolean bl3 = db.jI.e(n2, bl2);
            if (!bl3) {
                Wrapper.getInstance().getActiveModProfile().passEvent((Event)object);
            }
            if (((Event)object).isCancelled() || yM.TF > n3) {
                return;
            }
        }
        if (n2 != 0 && (object = (avb)b.a(n2)) != null) {
            ((avb)object).h = bl2;
        }
    }

    public static void a() {
        for (avb avb2 : a) {
            avb2.j();
        }
    }

    public static void b() {
        b.c();
        for (avb avb2 : a) {
            b.a(avb2.g, (Object)avb2);
        }
    }

    public static Set<String> c() {
        return c;
    }

    public avb(String string, int n2, String string2) {
        this.d = string;
        this.g = n2;
        this.e = n2;
        this.f = string2;
        a.add(this);
        b.a(n2, (Object)this);
        c.add(string2);
    }

    public static List<avb> getKeybindArray() {
        return a;
    }

    public static nm<avb> getHash() {
        return b;
    }

    public boolean d() {
        return this.h;
    }

    public String e() {
        return this.f;
    }

    public boolean f() {
        if (this.i == 0) {
            return false;
        }
        --this.i;
        return true;
    }

    private void j() {
        this.i = 0;
        this.h = false;
    }

    public String g() {
        return this.d;
    }

    public int h() {
        return this.e;
    }

    public int i() {
        return this.g;
    }

    public void b(int n2) {
        this.g = n2;
    }

    public int a(avb avb2) {
        int n2 = bnq.a((String)this.f, (Object[])new Object[0]).compareTo(bnq.a((String)avb2.f, (Object[])new Object[0]));
        if (n2 == 0) {
            n2 = bnq.a((String)this.d, (Object[])new Object[0]).compareTo(bnq.a((String)avb2.d, (Object[])new Object[0]));
        }
        return n2;
    }

    public void setPressed(boolean bl2) {
        this.h = bl2;
    }

    public static void onReplaceRemoveKeyBind(avb avb2) {
        a.remove(avb2);
        if (b.b(avb2.g) && b.a(avb2.g) == avb2) {
            b.d(avb2.g);
        }
    }

    public WD getBadlionKeyBinding() {
        WD wD2 = this.badlionKeyBinding;
        if (wD2 == null) {
            this.badlionKeyBinding = new aQh(this);
            return this.badlionKeyBinding;
        }
        return wD2;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((avb)object);
    }
}

