/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class z
extends i {
    @Override
    public String c() {
        return "effect";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.effect.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        int cfr_renamed_0;
        if (stringArray.length < 2) {
            throw new cf("commands.effect.usage", new Object[0]);
        }
        pr pr2 = z.a(m2, stringArray[0], pr.class);
        if (stringArray[1].equals("clear")) {
            if (pr2.bl().isEmpty()) {
                throw new bz("commands.effect.failure.notActive.all", pr2.e_());
            }
            pr2.bk();
            z.a(m2, (k)this, "commands.effect.success.removed.all", pr2.e_());
            return;
        }
        try {
            cfr_renamed_0 = z.a(stringArray[1], 1);
        }
        catch (cb cb2) {
            pe pe2 = pe.b(stringArray[1]);
            if (pe2 == null) {
                throw cb2;
            }
            cfr_renamed_0 = pe2.H;
        }
        int n2 = 600;
        cfr_renamed_1 = 30;
        cfr_renamed_1 = 0;
        if (cfr_renamed_0 < 0 || cfr_renamed_0 >= pe.a.length || pe.a[cfr_renamed_0] == null) {
            throw new cb("commands.effect.notFound", cfr_renamed_0);
        }
        pe cfr_renamed_2 = pe.a[cfr_renamed_0];
        if (stringArray.length >= 3) {
            cfr_renamed_1 = z.a(stringArray[2], 0, 1000000);
            n2 = cfr_renamed_2.b() ? cfr_renamed_1 : cfr_renamed_1 * 20;
        } else if (cfr_renamed_2.b()) {
            n2 = 1;
        }
        if (stringArray.length >= 4) {
            cfr_renamed_1 = z.a(stringArray[3], 0, 255);
        }
        boolean cfr_renamed_4 = true;
        if (stringArray.length >= 5 && "true".equalsIgnoreCase(stringArray[4])) {
            cfr_renamed_4 = false;
        }
        if (cfr_renamed_1 > 0) {
            pf pf2 = new pf(cfr_renamed_0, n2, cfr_renamed_1, false, cfr_renamed_4);
            pr2.c(pf2);
            z.a(m2, (k)this, "commands.effect.success", new fb(pf2.g(), new Object[0]), cfr_renamed_0, cfr_renamed_1, pr2.e_(), cfr_renamed_1);
            return;
        }
        if (!pr2.k(cfr_renamed_0)) {
            throw new bz("commands.effect.failure.notActive", new fb(cfr_renamed_2.a(), new Object[0]), pr2.e_());
        }
        pr2.m(cfr_renamed_0);
        z.a(m2, (k)this, "commands.effect.success.removed", new fb(cfr_renamed_2.a(), new Object[0]), pr2.e_());
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return z.a(stringArray, this.d());
        }
        if (stringArray.length == 2) {
            return z.a(stringArray, pe.c());
        }
        if (stringArray.length == 5) {
            return z.a(stringArray, "true", "false");
        }
        return null;
    }

    protected String[] d() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 0;
    }
}

