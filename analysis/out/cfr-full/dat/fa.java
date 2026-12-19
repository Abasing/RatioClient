/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  es
 *  ez
 */
import java.util.Date;
import java.util.List;

public class fa
extends es {
    public String b;
    public transient int width = -1;
    public transient String formattedString;
    private Date date = new Date();

    public fa(String string) {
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

    public String getCachedFormattedText() {
        if (this.formattedString == null) {
            this.formattedString = this.d();
        }
        return this.formattedString;
    }

    public eu a(eu eu2) {
        this.formattedString = null;
        return super.a(eu2);
    }

    public List<eu> a() {
        this.formattedString = null;
        return super.a();
    }

    public eu a(String string) {
        this.formattedString = null;
        return super.a(string);
    }

    public eu a(ez ez2) {
        this.formattedString = null;
        return super.a(ez2);
    }

    public ez b() {
        this.formattedString = null;
        return super.b();
    }

    public fa h() {
        fa fa2 = new fa(this.b);
        fa2.a(this.b().m());
        fa2.setDate(this.date);
        for (eu eu2 : this.a()) {
            fa2.a(eu2.f());
        }
        return fa2;
    }

    public eu createShallowCopy() {
        fa fa2 = new fa(this.b);
        fa2.a(this.b().m());
        fa2.setDate(this.date);
        return fa2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof fa)) {
            return false;
        }
        fa fa2 = (fa)((Object)object);
        return this.b.equals(fa2.g()) && super.equals(object);
    }

    public String toString() {
        return "TextComponent{text='" + this.b + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
    }

    public /* synthetic */ eu f() {
        return this.h();
    }
}

