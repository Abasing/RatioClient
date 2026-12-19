/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class fb
extends es {
    private final String d;
    private final Object[] e;
    private final Object f = new Object();
    private long g = -1L;
    List<eu> b = Lists.newArrayList();
    public static final Pattern c = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");

    public fb(String string, Object ... objectArray) {
        this.d = string;
        this.e = objectArray;
        for (Object object : objectArray) {
            if (!(object instanceof eu)) continue;
            ((eu)object).b().a(this.b());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    synchronized void g() {
        Object object = this.f;
        synchronized (object) {
            long l2 = di.a();
            if (l2 == this.g) {
                return;
            }
            this.g = l2;
            this.b.clear();
        }
        try {
            this.b(di.a(this.d));
        }
        catch (fc fc2) {
            this.b.clear();
            try {
                this.b(di.b(this.d));
            }
            catch (fc fc3) {
                throw fc2;
            }
        }
    }

    protected void b(String string) {
        boolean bl2 = false;
        Matcher cfr_renamed_0 = c.matcher(string);
        int cfr_renamed_2 = 0;
        int cfr_renamed_4 = 0;
        try {
            while (cfr_renamed_0.find(cfr_renamed_4)) {
                Object object;
                int n2 = cfr_renamed_0.start();
                cfr_renamed_1 = cfr_renamed_0.end();
                if (n2 > cfr_renamed_4) {
                    object = new fa(String.format(string.substring(cfr_renamed_4, n2), new Object[0]));
                    ((es)object).b().a(this.b());
                    this.b.add((eu)object);
                }
                object = cfr_renamed_0.group(2);
                String cfr_renamed_5 = string.substring(n2, cfr_renamed_1);
                if ("%".equals(object) && "%%".equals(cfr_renamed_5)) {
                    cfr_renamed_1 = new fa("%");
                    ((es)cfr_renamed_1).b().a(this.b());
                    this.b.add((eu)cfr_renamed_1);
                } else if ("s".equals(object)) {
                    cfr_renamed_1 = cfr_renamed_0.group(1);
                    int n3 = cfr_renamed_1 = cfr_renamed_1 != null ? Integer.parseInt((String)cfr_renamed_1) - 1 : cfr_renamed_2++;
                    if (cfr_renamed_1 < this.e.length) {
                        this.b.add(this.a(cfr_renamed_1));
                    }
                } else {
                    throw new fc(this, "Unsupported format: '" + cfr_renamed_5 + "'");
                }
                cfr_renamed_4 = cfr_renamed_1;
            }
            if (cfr_renamed_4 < string.length()) {
                fa cfr_renamed_6 = new fa(String.format(string.substring(cfr_renamed_4), new Object[0]));
                cfr_renamed_6.b().a(this.b());
                this.b.add(cfr_renamed_6);
            }
        }
        catch (IllegalFormatException illegalFormatException) {
            throw new fc(this, (Throwable)illegalFormatException);
        }
    }

    private eu a(int n2) {
        eu cfr_renamed_0;
        if (n2 >= this.e.length) {
            throw new fc(this, n2);
        }
        Object object = this.e[n2];
        if (object instanceof eu) {
            cfr_renamed_0 = (eu)object;
        } else {
            cfr_renamed_0 = new fa(object == null ? "null" : object.toString());
            cfr_renamed_0.b().a(this.b());
        }
        return cfr_renamed_0;
    }

    @Override
    public eu a(ez ez2) {
        super.a(ez2);
        for (Object object : this.e) {
            if (!(object instanceof eu)) continue;
            ((eu)object).b().a(this.b());
        }
        if (this.g > -1L) {
            for (eu eu2 : this.b) {
                eu2.b().a(ez2);
            }
        }
        return this;
    }

    @Override
    public Iterator<eu> iterator() {
        this.g();
        return Iterators.concat(fb.a(this.b), fb.a(this.a));
    }

    @Override
    public String e() {
        this.g();
        StringBuilder stringBuilder = new StringBuilder();
        for (eu eu2 : this.b) {
            stringBuilder.append(eu2.e());
        }
        return stringBuilder.toString();
    }

    public fb h() {
        Object[] objectArray = new Object[this.e.length];
        for (int i2 = 0; i2 < this.e.length; ++i2) {
            objectArray[i2] = this.e[i2] instanceof eu ? ((eu)this.e[i2]).f() : this.e[i2];
        }
        fb cfr_renamed_0 = new fb(this.d, objectArray);
        cfr_renamed_0.a(this.b().m());
        for (eu eu2 : this.a()) {
            cfr_renamed_0.a(eu2.f());
        }
        return cfr_renamed_0;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof fb) {
            fb fb2 = (fb)object;
            return Arrays.equals(this.e, fb2.e) && this.d.equals(fb2.d) && super.equals(object);
        }
        return false;
    }

    @Override
    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.d.hashCode();
        n2 = 31 * n2 + Arrays.hashCode(this.e);
        return n2;
    }

    @Override
    public String toString() {
        return "TranslatableComponent{key='" + this.d + '\'' + ", args=" + Arrays.toString(this.e) + ", siblings=" + this.a + ", style=" + this.b() + '}';
    }

    public String i() {
        return this.d;
    }

    public Object[] j() {
        return this.e;
    }

    @Override
    public /* synthetic */ eu f() {
        return this.h();
    }
}

