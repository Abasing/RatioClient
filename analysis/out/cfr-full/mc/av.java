/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class av
extends i {
    @Override
    public String c() {
        return "playsound";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.playsound.usage";
    }

    @Override
    public void a(m m22, String[] stringArray) throws bz {
        m m22;
        if (stringArray.length < 2) {
            throw new cf(this.c(m22), new Object[0]);
        }
        int n2 = 0;
        String cfr_renamed_0 = stringArray[n2++];
        lf cfr_renamed_2 = av.a(m22, stringArray[n2++]);
        aui cfr_renamed_4 = m22.d();
        double cfr_renamed_5 = cfr_renamed_4.a;
        if (stringArray.length > n2) {
            cfr_renamed_5 = av.b(cfr_renamed_5, stringArray[n2++], true);
        }
        double cfr_renamed_6 = cfr_renamed_4.b;
        if (stringArray.length > n2) {
            cfr_renamed_6 = av.b(cfr_renamed_6, stringArray[n2++], 0, 0, false);
        }
        double cfr_renamed_7 = cfr_renamed_4.c;
        if (stringArray.length > n2) {
            cfr_renamed_7 = av.b(cfr_renamed_7, stringArray[n2++], true);
        }
        double cfr_renamed_8 = 1.0;
        if (stringArray.length > n2) {
            cfr_renamed_8 = av.a(stringArray[n2++], 0.0, 3.4028234663852886E38);
        }
        double cfr_renamed_9 = 1.0;
        if (stringArray.length > n2) {
            cfr_renamed_9 = av.a(stringArray[n2++], 0.0, 2.0);
        }
        double cfr_renamed_10 = 0.0;
        if (stringArray.length > n2) {
            cfr_renamed_10 = av.a(stringArray[n2], 0.0, 1.0);
        }
        double cfr_renamed_11 = cfr_renamed_8 > 1.0 ? cfr_renamed_8 * 16.0 : 16.0;
        double cfr_renamed_12 = cfr_renamed_2.f(cfr_renamed_5, cfr_renamed_6, cfr_renamed_7);
        if (cfr_renamed_12 > cfr_renamed_11) {
            if (cfr_renamed_10 <= 0.0) {
                throw new bz("commands.playsound.playerTooFar", cfr_renamed_2.e_());
            }
            double d2 = cfr_renamed_5 - cfr_renamed_2.s;
            cfr_renamed_1 = cfr_renamed_6 - cfr_renamed_2.t;
            cfr_renamed_1 = cfr_renamed_7 - cfr_renamed_2.u;
            cfr_renamed_1 = Math.sqrt(d2 * d2 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1);
            if (cfr_renamed_1 > 0.0) {
                cfr_renamed_5 = cfr_renamed_2.s + d2 / cfr_renamed_1 * 2.0;
                cfr_renamed_6 = cfr_renamed_2.t + cfr_renamed_1 / cfr_renamed_1 * 2.0;
                cfr_renamed_7 = cfr_renamed_2.u + cfr_renamed_1 / cfr_renamed_1 * 2.0;
            }
            cfr_renamed_8 = cfr_renamed_10;
        }
        cfr_renamed_2.a.a(new gs(cfr_renamed_0, cfr_renamed_5, cfr_renamed_6, cfr_renamed_7, (float)cfr_renamed_8, (float)cfr_renamed_9));
        av.a(m22, (k)this, "commands.playsound.success", cfr_renamed_0, cfr_renamed_2.e_());
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 2) {
            return av.a(stringArray, MinecraftServer.N().K());
        }
        if (stringArray.length > 2 && stringArray.length <= 5) {
            return av.a(stringArray, 2, cj2);
        }
        return null;
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 1;
    }
}

