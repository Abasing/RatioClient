/*
 * Decompiled with CFR 0.152.
 */
public class ac
extends i {
    @Override
    public String c() {
        return "entitydata";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.entitydata.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 2) {
            throw new cf("commands.entitydata.usage", new Object[0]);
        }
        pk pk2 = ac.b(m2, stringArray[0]);
        if (pk2 instanceof wn) {
            throw new bz("commands.entitydata.noPlayers", pk2.f_());
        }
        dn cfr_renamed_0 = new dn();
        pk2.e(cfr_renamed_0);
        dn cfr_renamed_2 = (dn)cfr_renamed_0.b();
        try {
            dn dn2 = ed.a(ac.a(m2, stringArray, 1).c());
        }
        catch (ec ec2) {
            throw new bz("commands.entitydata.tagError", ec2.getMessage());
        }
        dn2.o("UUIDMost");
        dn2.o("UUIDLeast");
        cfr_renamed_0.a(dn2);
        if (cfr_renamed_0.equals(cfr_renamed_2)) {
            throw new bz("commands.entitydata.failed", cfr_renamed_0.toString());
        }
        pk2.f(cfr_renamed_0);
        ac.a(m2, (k)this, "commands.entitydata.success", cfr_renamed_0.toString());
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 0;
    }
}

