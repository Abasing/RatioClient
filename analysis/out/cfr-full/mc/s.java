/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class s
extends i {
    @Override
    public String c() {
        return "blockdata";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.blockdata.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 4) {
            throw new cf("commands.blockdata.usage", new Object[0]);
        }
        m2.a(n.a.b, 0);
        cj cj2 = s.a(m2, stringArray, 0, false);
        adm cfr_renamed_0 = m2.e();
        if (!cfr_renamed_0.e(cj2)) {
            throw new bz("commands.blockdata.outOfWorld", new Object[0]);
        }
        akw cfr_renamed_2 = cfr_renamed_0.s(cj2);
        if (cfr_renamed_2 == null) {
            throw new bz("commands.blockdata.notValid", new Object[0]);
        }
        dn cfr_renamed_4 = new dn();
        cfr_renamed_2.b(cfr_renamed_4);
        dn cfr_renamed_5 = (dn)cfr_renamed_4.b();
        try {
            dn dn2 = ed.a(s.a(m2, stringArray, 3).c());
        }
        catch (ec ec2) {
            throw new bz("commands.blockdata.tagError", ec2.getMessage());
        }
        cfr_renamed_4.a(dn2);
        cfr_renamed_4.a("x", cj2.n());
        cfr_renamed_4.a("y", cj2.o());
        cfr_renamed_4.a("z", cj2.p());
        if (cfr_renamed_4.equals(cfr_renamed_5)) {
            throw new bz("commands.blockdata.failed", cfr_renamed_4.toString());
        }
        cfr_renamed_2.a(cfr_renamed_4);
        cfr_renamed_2.p_();
        cfr_renamed_0.h(cj2);
        m2.a(n.a.b, 1);
        s.a(m2, (k)this, "commands.blockdata.success", cfr_renamed_4.toString());
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length > 0 && stringArray.length <= 3) {
            return s.a(stringArray, 0, cj2);
        }
        return null;
    }
}

