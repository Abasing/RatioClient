/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.akV;
import net.badlion.a.alE;
import net.badlion.a.alH;
import net.badlion.a.alL;
import net.badlion.a.ala;
import net.badlion.a.alf;
import net.badlion.a.alh;
import net.badlion.a.alj;
import net.badlion.a.alv;
import net.badlion.a.alw;
import net.badlion.a.ama;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;

public class alc {
    private final ala buo;
    private final akV bsC;
    private double bup = 0.0;
    private double buq = 0.0;
    private alH bur;

    public alc(akV akV2, ala ala2) {
        this.bsC = akV2;
        this.buo = ala2;
    }

    public void a(alj alj2, alw alw2, alH alH2, double d2, double d3, double d4, double d5) {
        double d6;
        this.bup = d4;
        this.buq = d5;
        this.bur = alH2;
        if (this.a(alH2, alj2)) {
            return;
        }
        Pair<Double, Double> pair = this.a(alj2, alw2, alH2, d2, d3);
        double d7 = pair.getA();
        double d8 = pair.getB();
        db.iW.aes();
        if (alj2.tickOverHeads.isTrue()) {
            db.iW.s(0.0f, 0.0f, 10.0f);
        }
        alh alh2 = alj2.f(alH2);
        double d9 = d6 = alj2.spinnyMap.isTrue() && alj2.orientIcons.isTrue() && alw2.aKV() != null ? (double)alw2.aKV().aLp() : 0.0;
        if (alh2 != null) {
            double d10 = alj2.f(alw2);
            this.bsC.a(alh2, d7, d8, Math.min(d10, d10 * (double)alh2.getTextureWidth() / (double)alh2.getTextureHeight()), d10, d6);
        } else {
            double d11;
            alv alv2 = alH2.aLA() == alL.PUZZLE ? (alv)((Object)alj2.tickStylePuzzle.getValue()) : (alv)((Object)alj2.tickStyle.getValue());
            WY wY2 = alH2.aLG().asColor();
            String[] stringArray = this.a(alH2, alv2);
            String string = stringArray[0];
            String string2 = stringArray[1];
            String string3 = stringArray[2];
            db.iW.z(d7 * this.bsC.btY, d8 * this.bsC.btY, 0.0);
            db.iW.A((float)d6, 0.0f, 0.0f, 1.0f);
            if (string != null) {
                d11 = alj2.tickScale.getValue() / 100.0 * 0.4;
                this.bsC.a((Object)((Object)wY2) + string, 0.0, -(string3 == null ? 0.0 : d11 * 8.0) - (string2 == null ? 0.0 : d11 * 4.0), d11, alf.a.BORDER);
                if (string2 != null) {
                    this.bsC.a((Object)((Object)wY2) + string2, 0.0, -(string3 == null ? 0.0 : d11 * 8.0) + d11 * 4.0, d11, alf.a.BORDER);
                }
            }
            if (string3 != null) {
                d11 = alj2.tickScale.getValue() / 100.0 * 0.8;
                this.bsC.a((Object)((Object)wY2) + string3, 0.0, (string == null ? 0.0 : d11 * 4.0) + (string2 == null ? 0.0 : d11 * 2.0), d11, alf.a.BORDER);
            }
        }
        db.iW.aet();
    }

    public void b(alj alj2, alw alw2, alH alH2, double d2, double d3, double d4, double d5) {
        if (alH2.aLA() == null) {
            return;
        }
        this.bup = d4;
        this.buq = d5;
        this.bur = alH2;
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (ama object : alH2.getComponents()) {
            hashSet.add(object.aMc() + object.aMd() * 10);
        }
        aCN aCN2 = alj2.a(alH2.aLA(), false);
        for (ama ama2 : alH2.getComponents()) {
            double d6 = d2 + alj2.aKz() + ama2.b(alj2);
            double d7 = d3 + alj2.aKz() + ama2.c(alj2);
            this.c(d6 + alj2.e(alw2) / 2.0, d7 + alj2.e(alw2) / 2.0, alj2.c(alw2), alj2.c(alw2), aCN2);
            int n2 = 0;
            if (hashSet.contains(ama2.aMc() + 1 + ama2.aMd() * 10)) {
                this.c(d6 + alj2.e(alw2) / 2.0 + alj2.c(alw2), d7 + alj2.e(alw2) / 2.0, alj2.e(alw2), alj2.c(alw2), aCN2);
                ++n2;
            }
            if (hashSet.contains(ama2.aMc() + ama2.aMd() * 10 + 10)) {
                this.c(d6 + alj2.e(alw2) / 2.0, d7 + alj2.e(alw2) / 2.0 + alj2.c(alw2), alj2.c(alw2), alj2.e(alw2), aCN2);
                ++n2;
            }
            if (hashSet.contains(ama2.aMc() + 1 + ama2.aMd() * 10 + 10)) {
                ++n2;
            }
            if (n2 != 3) continue;
            this.c(d6 + alj2.e(alw2) / 2.0 + alj2.c(alw2), d7 + alj2.e(alw2) / 2.0 + alj2.c(alw2), alj2.e(alw2), alj2.e(alw2), aCN2);
        }
    }

    private void c(double d2, double d3, double d4, double d5, aCN aCN2) {
        this.bsC.b(d2, d3, d4, d5, aCN2);
        if (this.bup >= d2 && this.bup <= d2 + d4 && this.buq >= d3 && this.buq <= d3 + d5) {
            this.buo.bun = this.bur;
        }
    }

    private Pair<Double, Double> a(alj alj2, alw alw2, alH alH2, double d2, double d3) {
        double d4;
        double d5;
        block4: {
            block3: {
                if (!alj2.centerTicks.isTrue()) break block3;
                d5 = 0.0;
                d4 = 0.0;
                int n2 = alH2.getComponents().size();
                for (ama object2 : alH2.getComponents()) {
                    d5 += d2 + alj2.aKz() + object2.b(alj2) + alj2.c(alw2) / 2.0 + alj2.e(alw2) / 2.0;
                    d4 += d3 + alj2.aKz() + object2.c(alj2) + alj2.c(alw2) / 2.0 + alj2.e(alw2) / 2.0;
                }
                d5 /= (double)n2;
                d4 /= (double)n2;
                if (n2 != 3) break block4;
                HashSet hashSet = new HashSet();
                HashMap<Double, Integer> hashMap = new HashMap<Double, Integer>();
                int n3 = 0;
                double d6 = 0.0;
                for (ama ama2 : alH2.getComponents()) {
                    double d7 = d2 + alj2.aKz() + ama2.b(alj2) + alj2.c(alw2) / 2.0 + alj2.e(alw2) / 2.0;
                    double d8 = d3 + alj2.aKz() + ama2.c(alj2) + alj2.c(alw2) / 2.0 + alj2.e(alw2) / 2.0;
                    int n4 = hashMap.containsKey(d8) ? (Integer)hashMap.get(d8) + 1 : 1;
                    hashSet.add(d7);
                    hashMap.put(d8, n4);
                    if (n4 <= n3) continue;
                    n3 = n4;
                    d6 = d8;
                }
                if (hashSet.size() != 2 || hashMap.keySet().size() != 2) break block4;
                d4 = d6;
                break block4;
            }
            d5 = Double.POSITIVE_INFINITY;
            d4 = Double.POSITIVE_INFINITY;
            for (ama ama3 : alH2.getComponents()) {
                d5 = Math.min(d5, d2 + alj2.aKz() + ama3.b(alj2) + alj2.c(alw2) / 2.0 + alj2.e(alw2) / 2.0);
                d4 = Math.min(d4, d3 + alj2.aKz() + ama3.c(alj2) + alj2.c(alw2) / 2.0 + alj2.e(alw2) / 2.0);
            }
        }
        return Pair.of(d5, d4);
    }

    private String[] a(alH alH2, alv alv2) {
        String string = null;
        String string2 = null;
        String string3 = null;
        String string4 = alH2.fu(true);
        if (alv2 == alv.ROOM_NAME || alv2 == alv.SECRETS_AND_NAME && string4 != null) {
            String[] stringArray = (string4 == null ? "???" : string4).split(" ");
            if (stringArray.length > 1) {
                string2 = stringArray[stringArray.length - 1];
                stringArray[stringArray.length - 1] = "";
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (String string5 : stringArray) {
                stringBuilder.append(" ").append(string5);
            }
            string = stringBuilder.toString().trim();
        }
        if ((alv2 == alv.SECRETS || alv2 == alv.SECRETS_AND_NAME && alH2.aLJ() != -1) && (alH2.aLJ() != -1 || alH2.aLG() != alE.OPENED)) {
            string3 = alH2.aLJ() == -1 ? "?/?" : alH2.aLI() + "/" + alH2.aLJ();
        }
        return new String[]{string, string2, string3};
    }

    private boolean a(alH alH2, alj alj2) {
        if (alH2.aLA() == alL.SPAWN || alH2.aLA() == alL.FAIRY) {
            return true;
        }
        if (alH2.aLA() == alL.UNKNOWN && !alj2.aKC()) {
            return true;
        }
        if (alH2.aLG() == alE.OPENED && !alj2.aKD()) {
            return true;
        }
        return alj2.aKD() && alH2.aLJ() != -1 && alH2.aLJ() == alH2.aLI() && alH2.aLG() == alE.OPENED;
    }
}

