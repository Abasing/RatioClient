/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  es
 */
import java.util.Date;

public class ey
extends es {
    private final String b;
    private Date date = new Date();

    public ey(String string) {
        this.b = string;
    }

    public String g() {
        return this.b;
    }

    public String e() {
        return this.b;
    }

    public Date getDate() {
        return this.date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public ey h() {
        ey ey2 = new ey(this.b);
        ey2.setDate(this.date);
        ey2.a(this.b().m());
        for (eu eu2 : this.a()) {
            ey2.a(eu2.f());
        }
        return ey2;
    }

    public eu createShallowCopy() {
        ey ey2 = new ey(this.b);
        ey2.setDate(this.date);
        ey2.a(this.b().m());
        return ey2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ey)) {
            return false;
        }
        ey ey2 = (ey)((Object)object);
        return this.b.equals(ey2.b) && super.equals(object);
    }

    public String toString() {
        return "SelectorComponent{pattern='" + this.b + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
    }

    public /* synthetic */ eu f() {
        return this.h();
    }
}

