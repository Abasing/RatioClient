/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  di
 *  es
 *  ez
 *  fc
 */
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.Date;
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
    private Date date = new Date();

    public fb(String string, Object ... objectArray) {
        this.d = string;
        this.e = objectArray;
        for (Object object : objectArray) {
            if (!(object instanceof eu)) continue;
            ((eu)object).b().a(this.b());
        }
    }

    public Date getDate() {
        return this.date;
    }

    public void setDate(Date date) {
        this.date = date;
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
            this.b(di.a((String)this.d));
        }
        catch (fc fc2) {
            this.b.clear();
            try {
                this.b(di.b((String)this.d));
            }
            catch (fc fc3) {
                throw fc2;
            }
        }
    }

    protected void b(String string) {
        boolean bl2 = false;
        Matcher matcher = c.matcher(string);
        int n2 = 0;
        int n3 = 0;
        try {
            while (matcher.find(n3)) {
                Object object;
                Object object2;
                int n4 = matcher.start();
                int n5 = matcher.end();
                if (n4 > n3) {
                    object2 = new fa(String.format(string.substring(n3, n4), new Object[0]));
                    ((fa)((Object)object2)).b().a(this.b());
                    this.b.add((eu)object2);
                }
                object2 = matcher.group(2);
                String string2 = string.substring(n4, n5);
                if ("%".equals(object2) && "%%".equals(string2)) {
                    object = new fa("%");
                    ((fa)((Object)object)).b().a(this.b());
                    this.b.add((eu)object);
                } else {
                    int n6;
                    if (!"s".equals(object2)) {
                        throw new fc(this, "Unsupported format: '" + string2 + "'");
                    }
                    object = matcher.group(1);
                    int n7 = n6 = object != null ? Integer.parseInt((String)object) - 1 : n2++;
                    if (n6 < this.e.length) {
                        this.b.add(this.a(n6));
                    }
                }
                n3 = n5;
            }
            if (n3 < string.length()) {
                fa fa2 = new fa(String.format(string.substring(n3), new Object[0]));
                fa2.b().a(this.b());
                this.b.add((eu)((Object)fa2));
            }
        }
        catch (IllegalFormatException illegalFormatException) {
            throw new fc(this, (Throwable)illegalFormatException);
        }
    }

    private eu a(int n2) {
        Object object;
        if (n2 >= this.e.length) {
            throw new fc(this, n2);
        }
        Object object2 = this.e[n2];
        if (object2 instanceof eu) {
            object = (eu)object2;
        } else {
            object = new fa(object2 == null ? "null" : object2.toString());
            object.b().a(this.b());
        }
        return object;
    }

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

    public Iterator<eu> iterator() {
        this.g();
        return Iterators.concat((Iterator)fb.a(this.b), (Iterator)fb.a((Iterable)this.a));
    }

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
        fb fb2 = new fb(this.d, objectArray);
        fb2.setDate(this.date);
        fb2.a(this.b().m());
        for (eu eu2 : this.a()) {
            fb2.a(eu2.f());
        }
        return fb2;
    }

    public eu createShallowCopy() {
        Object[] objectArray = new Object[this.e.length];
        for (int i2 = 0; i2 < this.e.length; ++i2) {
            objectArray[i2] = this.e[i2] instanceof eu ? ((eu)this.e[i2]).f() : this.e[i2];
        }
        fb fb2 = new fb(this.d, objectArray);
        fb2.setDate(this.date);
        fb2.a(this.b().m());
        return fb2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof fb)) {
            return false;
        }
        fb fb2 = (fb)((Object)object);
        return Arrays.equals(this.e, fb2.e) && this.d.equals(fb2.d) && super.equals(object);
    }

    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.d.hashCode();
        n2 = 31 * n2 + Arrays.hashCode(this.e);
        return n2;
    }

    public String toString() {
        return "TranslatableComponent{key='" + this.d + '\'' + ", args=" + Arrays.toString(this.e) + ", siblings=" + this.a + ", style=" + this.b() + '}';
    }

    public String i() {
        return this.d;
    }

    public Object[] j() {
        return this.e;
    }

    public /* synthetic */ eu f() {
        return this.h();
    }
}

