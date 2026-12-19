/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ai
extends i {
    @Override
    public String c() {
        return "gamerule";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.gamerule.usage";
    }

    @Override
    public void a(m m22, String[] stringArray) throws bz {
        adk adk2 = this.d();
        String cfr_renamed_0 = stringArray.length > 0 ? stringArray[0] : "";
        String cfr_renamed_2 = stringArray.length > 1 ? ai.a(stringArray, 1) : "";
        switch (stringArray.length) {
            case 1: {
                if (adk2.e(cfr_renamed_0)) {
                    String string = adk2.a(cfr_renamed_0);
                    m22.a(new fa(cfr_renamed_0).a(" = ").a(string));
                    m22.a(n.a.e, adk2.c(cfr_renamed_0));
                    break;
                }
                throw new bz("commands.gamerule.norule", cfr_renamed_0);
            }
            case 0: {
                m m22;
                m22.a(new fa(ai.a(adk2.b())));
                break;
            }
            default: {
                if (adk2.a(cfr_renamed_0, adk.b.b) && !"true".equals(cfr_renamed_2) && !"false".equals(cfr_renamed_2)) {
                    throw new bz("commands.generic.boolean.invalid", cfr_renamed_2);
                }
                adk2.a(cfr_renamed_0, cfr_renamed_2);
                ai.a(adk2, cfr_renamed_0);
                ai.a(m22, (k)this, "commands.gamerule.success", new Object[0]);
            }
        }
    }

    public static void a(adk adk2, String string) {
        if ("reducedDebugInfo".equals(string)) {
            byte by = adk2.b(string) ? (byte)22 : 23;
            for (lf lf2 : MinecraftServer.N().ap().v()) {
                lf2.a.a(new gi(lf2, by));
            }
        }
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return ai.a(stringArray, this.d().b());
        }
        if (stringArray.length == 2 && (cfr_renamed_1 = this.d()).a(stringArray[0], adk.b.b)) {
            return ai.a(stringArray, "true", "false");
        }
        return null;
    }

    private adk d() {
        return MinecraftServer.N().a(0).Q();
    }
}

