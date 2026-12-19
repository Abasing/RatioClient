/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.util.Collection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aup
extends ate {
    private static final Logger b = LogManager.getLogger();
    private auo c;
    private dn d;

    public aup() {
        this("scoreboard");
    }

    public aup(String string) {
        super(string);
    }

    public void a(auo auo2) {
        this.c = auo2;
        if (this.d != null) {
            this.a(this.d);
        }
    }

    @Override
    public void a(dn dn2) {
        if (this.c == null) {
            this.d = dn2;
            return;
        }
        this.b(dn2.c("Objectives", 10));
        this.c(dn2.c("PlayerScores", 10));
        if (dn2.b("DisplaySlots", 10)) {
            this.c(dn2.m("DisplaySlots"));
        }
        if (dn2.b("Teams", 9)) {
            this.a(dn2.c("Teams", 10));
        }
    }

    protected void a(du du2) {
        for (int i2 = 0; i2 < du2.c(); ++i2) {
            dn dn2 = du2.b(i2);
            String cfr_renamed_0 = dn2.j("Name");
            if (cfr_renamed_0.length() > 16) {
                cfr_renamed_0 = cfr_renamed_0.substring(0, 16);
            }
            aul cfr_renamed_2 = this.c.e(cfr_renamed_0);
            String cfr_renamed_4 = dn2.j("DisplayName");
            if (cfr_renamed_4.length() > 32) {
                cfr_renamed_4 = cfr_renamed_4.substring(0, 32);
            }
            cfr_renamed_2.a(cfr_renamed_4);
            if (dn2.b("TeamColor", 8)) {
                cfr_renamed_2.a(a.b(dn2.j("TeamColor")));
            }
            cfr_renamed_2.b(dn2.j("Prefix"));
            cfr_renamed_2.c(dn2.j("Suffix"));
            if (dn2.b("AllowFriendlyFire", 99)) {
                cfr_renamed_2.a(dn2.n("AllowFriendlyFire"));
            }
            if (dn2.b("SeeFriendlyInvisibles", 99)) {
                cfr_renamed_2.b(dn2.n("SeeFriendlyInvisibles"));
            }
            if (dn2.b("NameTagVisibility", 8) && (cfr_renamed_1 = auq.a.a(dn2.j("NameTagVisibility"))) != null) {
                cfr_renamed_2.a(cfr_renamed_1);
            }
            if (dn2.b("DeathMessageVisibility", 8) && (cfr_renamed_1 = auq.a.a(dn2.j("DeathMessageVisibility"))) != null) {
                cfr_renamed_2.b(cfr_renamed_1);
            }
            this.a(cfr_renamed_2, dn2.c("Players", 8));
        }
    }

    protected void a(aul aul2, du du2) {
        for (int i2 = 0; i2 < du2.c(); ++i2) {
            this.c.a(du2.f(i2), aul2.b());
        }
    }

    protected void c(dn dn2) {
        for (int i2 = 0; i2 < 19; ++i2) {
            if (!dn2.b("slot_" + i2, 8)) continue;
            String string = dn2.j("slot_" + i2);
            auk cfr_renamed_0 = this.c.b(string);
            this.c.a(i2, cfr_renamed_0);
        }
    }

    protected void b(du du2) {
        for (int i2 = 0; i2 < du2.c(); ++i2) {
            dn dn2 = du2.b(i2);
            auu cfr_renamed_0 = auu.a.get(dn2.j("CriteriaName"));
            if (cfr_renamed_0 == null) continue;
            String cfr_renamed_2 = dn2.j("Name");
            if (cfr_renamed_2.length() > 16) {
                cfr_renamed_2 = cfr_renamed_2.substring(0, 16);
            }
            auk cfr_renamed_4 = this.c.a(cfr_renamed_2, cfr_renamed_0);
            cfr_renamed_4.a(dn2.j("DisplayName"));
            cfr_renamed_4.a(auu.a.a(dn2.j("RenderType")));
        }
    }

    protected void c(du du2) {
        for (int i2 = 0; i2 < du2.c(); ++i2) {
            dn dn2 = du2.b(i2);
            auk cfr_renamed_0 = this.c.b(dn2.j("Objective"));
            String cfr_renamed_2 = dn2.j("Name");
            if (cfr_renamed_2.length() > 40) {
                cfr_renamed_2 = cfr_renamed_2.substring(0, 40);
            }
            aum cfr_renamed_4 = this.c.c(cfr_renamed_2, cfr_renamed_0);
            cfr_renamed_4.c(dn2.f("Score"));
            if (!dn2.c("Locked")) continue;
            cfr_renamed_4.a(dn2.n("Locked"));
        }
    }

    @Override
    public void b(dn dn2) {
        if (this.c == null) {
            b.warn("Tried to save scoreboard without having a scoreboard...");
            return;
        }
        dn2.a("Objectives", this.b());
        dn2.a("PlayerScores", this.e());
        dn2.a("Teams", this.a());
        this.d(dn2);
    }

    protected du a() {
        du du2 = new du();
        Collection<aul> cfr_renamed_0 = this.c.g();
        for (aul aul2 : cfr_renamed_0) {
            dn dn2 = new dn();
            dn2.a("Name", aul2.b());
            dn2.a("DisplayName", aul2.c());
            if (aul2.l().b() >= 0) {
                dn2.a("TeamColor", aul2.l().e());
            }
            dn2.a("Prefix", aul2.e());
            dn2.a("Suffix", aul2.f());
            dn2.a("AllowFriendlyFire", aul2.g());
            dn2.a("SeeFriendlyInvisibles", aul2.h());
            dn2.a("NameTagVisibility", aul2.i().e);
            dn2.a("DeathMessageVisibility", aul2.j().e);
            du cfr_renamed_2 = new du();
            for (String string : aul2.d()) {
                cfr_renamed_2.a(new ea(string));
            }
            dn2.a("Players", cfr_renamed_2);
            du2.a(dn2);
        }
        return du2;
    }

    protected void d(dn dn2) {
        cfr_renamed_1 = new dn();
        boolean cfr_renamed_0 = false;
        for (int i2 = 0; i2 < 19; ++i2) {
            auk auk2 = this.c.a(i2);
            if (auk2 == null) continue;
            cfr_renamed_1.a("slot_" + i2, auk2.b());
            cfr_renamed_0 = true;
        }
        if (cfr_renamed_0) {
            dn2.a("DisplaySlots", cfr_renamed_1);
        }
    }

    protected du b() {
        du du2 = new du();
        Collection<auk> cfr_renamed_0 = this.c.c();
        for (auk auk2 : cfr_renamed_0) {
            if (auk2.c() == null) continue;
            dn dn2 = new dn();
            dn2.a("Name", auk2.b());
            dn2.a("CriteriaName", auk2.c().a());
            dn2.a("DisplayName", auk2.d());
            dn2.a("RenderType", auk2.e().a());
            du2.a(dn2);
        }
        return du2;
    }

    protected du e() {
        du du2 = new du();
        Collection<aum> cfr_renamed_0 = this.c.e();
        for (aum aum2 : cfr_renamed_0) {
            if (aum2.d() == null) continue;
            dn dn2 = new dn();
            dn2.a("Name", aum2.e());
            dn2.a("Objective", aum2.d().b());
            dn2.a("Score", aum2.c());
            dn2.a("Locked", aum2.g());
            du2.a(dn2);
        }
        return du2;
    }
}

