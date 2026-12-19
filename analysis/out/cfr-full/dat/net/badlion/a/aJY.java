/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.Xl;
import net.badlion.a.aIR;
import net.badlion.a.ajE;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;

public class ajy
extends ajE {
    public ajy() {
        super("Catacombs Stats", "catacombs", new String[]{"cata"});
    }

    @Override
    public void a(List<Xl> list, Pair<String, UUID> pair, aIR aIR2) {
        aIR.i i2 = aIR2.dungeonStats;
        list.add(this.a(LC.b("Catacombs", new Object[0]), aIR2.playerSkills.catacombs));
        list.add(this.D(LC.b("Secrets Found: ", new Object[0]), LC.b("" + i2.totalSecrets, new Object[0])));
        list.add(ab.bBa());
        aIR.h h2 = i2.archer;
        aIR.h h3 = i2.berserk;
        aIR.h h4 = i2.healer;
        aIR.h h5 = i2.mage;
        aIR.h h6 = i2.tank;
        double d2 = (double)(h2.level + h3.level + h4.level + h5.level + h6.level) / 5.0;
        list.add(this.D(LC.b("Class Average Level: ", new Object[0]), LC.b("" + d2, new Object[0])));
        list.add(this.a("Archer", h2));
        list.add(this.a("Berserk", h3));
        list.add(this.a("Healer", h4));
        list.add(this.a("Mage", h5));
        list.add(this.a("Tank", h6));
        list.add(ab.bBa());
        list.add(this.a(i2));
        for (a a2 : a.values()) {
            list.add(this.a(i2, a2));
        }
    }

    private Xl a(aIR.i i2) {
        return this.a(LC.b("Total Runs: ", new Object[0]), "" + i2.totalRuns, ab.b(ab.a(LC.b("Runs Count Per Floor: {0}", "\n\n"), ajE.bje), this.D(LC.b("Floor {0}: ", 1), i2.bonzoKills + "\n"), this.D(LC.b("Floor {0}: ", 2), i2.scarfKills + "\n"), this.D(LC.b("Floor {0}: ", 3), i2.professorKills + "\n"), this.D(LC.b("Floor {0}: ", 4), i2.thornKills + "\n"), this.D(LC.b("Floor {0}: ", 5), i2.lividKills + "\n"), this.D(LC.b("Floor {0}: ", 6), i2.sadanKills + "\n"), this.D(LC.b("Floor {0}: ", 7), i2.necronKills + "\n"), this.D(LC.b("Floor {0}: ", "M1"), i2.bonzoMKills + "\n"), this.D(LC.b("Floor {0}: ", "M2"), i2.scarfMKills + "\n"), this.D(LC.b("Floor {0}: ", "M3"), i2.professorMKills + "\n"), this.D(LC.b("Floor {0}: ", "M4"), i2.thornMKills + "\n"), this.D(LC.b("Floor {0}: ", "M5"), i2.lividMKills + "\n"), this.D(LC.b("Floor {0}: ", "M6"), i2.sadanMKills + "\n"), this.D(LC.b("Floor {0}: ", "M7"), i2.necronMKills + "")));
    }

    private Xl a(aIR.i i2, a a2) {
        Xl xl2 = ab.a(LC.b("Best {0} Times: {1}", a2.getName(), "\n\n"), ajE.bje);
        for (int i3 = 0; i3 < i2.floorStats.length; ++i3) {
            aIR.j j2 = i2.floorStats[i3];
            int n2 = i3 + 1;
            String string = i3 > 6 ? "M" + (n2 - 7) : "" + n2;
            String string2 = "";
            switch (a2) {
                case REGULAR: {
                    string2 = j2.bestTime == 0 ? "N/A" : this.fe(j2.bestTime);
                    break;
                }
                case S: {
                    string2 = j2.bestSTime == 0 ? "N/A" : this.fe(j2.bestSTime);
                    break;
                }
                case SS: {
                    string2 = j2.bestSSTime == 0 ? "N/A" : this.fe(j2.bestSSTime);
                }
            }
            xl2 = ab.a(xl2, this.D(LC.b("Floor {0}: ", string), string2));
            if (i3 == i2.floorStats.length - 1) continue;
            xl2 = ab.a(xl2, ab.mp("\n"));
        }
        return this.a(LC.b("Best {0} Times", a2.getName()), LC.b(" (Hover)", new Object[0]), xl2);
    }

    private Xl a(String string, int n2, aIR.j j2) {
        Xl xl2 = null;
        if (j2 != null) {
            xl2 = ab.b(ab.a(LC.b("Best Time: ", new Object[0]), ajE.bje), ab.a(this.fe(j2.bestTime) + "\n", ajE.bjf), ab.a(LC.b("Best S Time: ", new Object[0]), ajE.bje), ab.a(this.fe(j2.bestSTime) + "\n", ajE.bjf), ab.a(LC.b("Best S+ Time: ", new Object[0]), ajE.bje), ab.a(this.fe(j2.bestSSTime) + "", ajE.bjf));
        }
        return this.a(string + ": ", n2 + "", xl2);
    }

    private static enum a {
        REGULAR(LC.cW("Overall")),
        S("S"),
        SS("S+");

        private final String name;

        private a(String string2) {
            this.name = string2;
        }

        public String getName() {
            return this.name;
        }
    }
}

