/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class au
extends i {
    @Override
    public String c() {
        return "particle";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.particle.usage";
    }

    @Override
    public void a(m m2, String[] stringArray2) throws bz {
        adm adm2;
        if (stringArray2.length < 8) {
            throw new cf("commands.particle.usage", new Object[0]);
        }
        boolean cfr_renamed_2 = false;
        cy cfr_renamed_0 = null;
        for (cy cy2 : cy.values()) {
            if (cy2.f()) {
                if (!stringArray2[0].startsWith(cy2.b())) continue;
                cfr_renamed_2 = true;
                cfr_renamed_0 = cy2;
                break;
            }
            if (!stringArray2[0].equals(cy2.b())) continue;
            cfr_renamed_2 = true;
            cfr_renamed_0 = cy2;
            break;
        }
        if (!cfr_renamed_2) {
            throw new bz("commands.particle.notFound", stringArray2[0]);
        }
        String string = stringArray2[0];
        aui cfr_renamed_4 = m2.d();
        double cfr_renamed_5 = (float)au.b(cfr_renamed_4.a, stringArray2[1], true);
        double cfr_renamed_6 = (float)au.b(cfr_renamed_4.b, stringArray2[2], true);
        double cfr_renamed_7 = (float)au.b(cfr_renamed_4.c, stringArray2[3], true);
        double cfr_renamed_8 = (float)au.c(stringArray2[4]);
        double cfr_renamed_9 = (float)au.c(stringArray2[5]);
        double cfr_renamed_10 = (float)au.c(stringArray2[6]);
        double cfr_renamed_11 = (float)au.c(stringArray2[7]);
        int cfr_renamed_12 = 0;
        if (stringArray2.length > 8) {
            cfr_renamed_12 = au.a(stringArray2[8], 0);
        }
        boolean cfr_renamed_3 = false;
        if (stringArray2.length > 9 && "force".equals(stringArray2[9])) {
            cfr_renamed_3 = true;
        }
        if ((adm2 = m2.e()) instanceof le) {
            le le2 = (le)adm2;
            int[] cfr_renamed_13 = new int[cfr_renamed_0.d()];
            if (cfr_renamed_0.f()) {
                String[] stringArray3 = stringArray2[0].split("_", 3);
                for (int i2 = 1; i2 < stringArray3.length; ++i2) {
                    try {
                        cfr_renamed_13[i2 - 1] = Integer.parseInt(stringArray3[i2]);
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new bz("commands.particle.notFound", stringArray2[0]);
                    }
                }
            }
            le2.a(cfr_renamed_0, cfr_renamed_3, cfr_renamed_5, cfr_renamed_6, cfr_renamed_7, cfr_renamed_12, cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, cfr_renamed_11, cfr_renamed_13);
            au.a(m2, (k)this, "commands.particle.success", string, Math.max(cfr_renamed_12, 1));
        }
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return au.a(stringArray, cy.a());
        }
        if (stringArray.length > 1 && stringArray.length <= 4) {
            return au.a(stringArray, 1, cj2);
        }
        if (stringArray.length == 10) {
            return au.a(stringArray, "normal", "force");
        }
        return null;
    }
}

