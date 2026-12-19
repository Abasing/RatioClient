/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  auk
 *  es
 *  net.minecraft.server.MinecraftServer
 *  nx
 */
import java.util.Date;
import net.minecraft.server.MinecraftServer;

public class ex
extends es {
    private final String b;
    private final String c;
    private String d = "";
    private Date date = new Date();

    public ex(String string, String string2) {
        this.b = string;
        this.c = string2;
    }

    public String g() {
        return this.b;
    }

    public String h() {
        return this.c;
    }

    public void b(String string) {
        this.d = string;
    }

    public Date getDate() {
        return this.date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String e() {
        MinecraftServer minecraftServer = MinecraftServer.N();
        if (minecraftServer != null && minecraftServer.O() && nx.b((String)this.d)) {
            auk auk2;
            auo auo2 = minecraftServer.a(0).Z();
            if (auo2.b(this.b, auk2 = auo2.b(this.c))) {
                aum aum2 = auo2.c(this.b, auk2);
                this.b(String.format("%d", aum2.c()));
            } else {
                this.d = "";
            }
        }
        return this.d;
    }

    public ex i() {
        ex ex2 = new ex(this.b, this.c);
        ex2.b(this.d);
        ex2.a(this.b().m());
        ex2.setDate(this.date);
        for (eu eu2 : this.a()) {
            ex2.a(eu2.f());
        }
        return ex2;
    }

    public eu createShallowCopy() {
        ex ex2 = new ex(this.b, this.c);
        ex2.b(this.d);
        ex2.a(this.b().m());
        ex2.setDate(this.date);
        return ex2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ex)) {
            return false;
        }
        ex ex2 = (ex)((Object)object);
        return this.b.equals(ex2.b) && this.c.equals(ex2.c) && super.equals(object);
    }

    public String toString() {
        return "ScoreComponent{name='" + this.b + '\'' + "objective='" + this.c + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
    }

    public /* synthetic */ eu f() {
        return this.i();
    }
}

