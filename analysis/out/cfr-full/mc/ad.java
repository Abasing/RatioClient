/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ad
extends i {
    @Override
    public String c() {
        return "execute";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.execute.usage";
    }

    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (stringArray.length < 5) {
            throw new cf("commands.execute.usage", new Object[0]);
        }
        final pk pk2 = ad.a(m2, stringArray[0], pk.class);
        final double cfr_renamed_0 = ad.b(pk2.s, stringArray[1], false);
        final double cfr_renamed_2 = ad.b(pk2.t, stringArray[2], false);
        final double cfr_renamed_4 = ad.b(pk2.u, stringArray[3], false);
        final cj cfr_renamed_5 = new cj(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4);
        int cfr_renamed_6 = 4;
        if ("detect".equals(stringArray[4]) && stringArray.length > 10) {
            Object object = pk2.e();
            double cfr_renamed_7 = ad.b(cfr_renamed_0, stringArray[5], false);
            double cfr_renamed_8 = ad.b(cfr_renamed_2, stringArray[6], false);
            double cfr_renamed_9 = ad.b(cfr_renamed_4, stringArray[7], false);
            afh cfr_renamed_10 = ad.g(m2, stringArray[8]);
            int cfr_renamed_11 = ad.a(stringArray[9], -1, 15);
            cj cfr_renamed_12 = new cj(cfr_renamed_7, cfr_renamed_8, cfr_renamed_9);
            alz cfr_renamed_3 = ((adm)object).p(cfr_renamed_12);
            if (cfr_renamed_3.c() != cfr_renamed_10 || cfr_renamed_11 >= 0 && cfr_renamed_3.c().c(cfr_renamed_3) != cfr_renamed_11) {
                throw new bz("commands.execute.failed", "detect", pk2.e_());
            }
            cfr_renamed_6 = 10;
        }
        object = ad.a(stringArray, cfr_renamed_6);
        final m m3 = m2;
        cfr_renamed_1 = new m(){

            @Override
            public String e_() {
                return pk2.e_();
            }

            @Override
            public eu f_() {
                return pk2.f_();
            }

            @Override
            public void a(eu eu2) {
                m3.a(eu2);
            }

            @Override
            public boolean a(int n2, String string) {
                return m3.a(n2, string);
            }

            @Override
            public cj c() {
                return cfr_renamed_5;
            }

            @Override
            public aui d() {
                return new aui(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4);
            }

            @Override
            public adm e() {
                return pk2.o;
            }

            @Override
            public pk f() {
                return pk2;
            }

            @Override
            public boolean u_() {
                MinecraftServer minecraftServer = MinecraftServer.N();
                return minecraftServer == null || minecraftServer.d[0].Q().b("commandBlockOutput");
            }

            @Override
            public void a(n.a a2, int n2) {
                pk2.a(a2, n2);
            }
        };
        l cfr_renamed_13 = MinecraftServer.N().P();
        try {
            int n2 = cfr_renamed_13.a(cfr_renamed_1, (String)object);
            if (n2 < 1) {
                throw new bz("commands.execute.allInvocationsFailed", object);
            }
        }
        catch (Throwable throwable) {
            throw new bz("commands.execute.failed", object, pk2.e_());
        }
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return ad.a(stringArray, MinecraftServer.N().K());
        }
        if (stringArray.length > 1 && stringArray.length <= 4) {
            return ad.a(stringArray, 1, cj2);
        }
        if (stringArray.length > 5 && stringArray.length <= 8 && "detect".equals(stringArray[4])) {
            return ad.a(stringArray, 5, cj2);
        }
        if (stringArray.length == 9 && "detect".equals(stringArray[4])) {
            return ad.a(stringArray, afh.c.c());
        }
        return null;
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 0;
    }
}

