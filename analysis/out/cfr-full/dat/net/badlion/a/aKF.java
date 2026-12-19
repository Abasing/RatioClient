/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.akg;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.gI;
import net.badlion.clientcommon.util.Pair;

public class akf
extends aiP {
    private static final aCN bqK = new aCN(-16711936);
    private static final int bqL = 45;
    private static final int bqM = 42;
    private static final int bqN = 39;
    private boolean bqO = false;
    private float bqP = 1.0f;
    private float bqQ = 0.0f;
    private int bqR = -1;
    private transient Map<String, Boolean> bqS = new akg(this);

    public void a(float f2, float f3, int n2) {
        if (!this.bqO || akf.aIh()) {
            return;
        }
        if (n2 != this.bqR) {
            return;
        }
        gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, bqK);
    }

    @aiG
    private void g(fT fT2) {
        if (akf.aIh()) {
            this.bqO = false;
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            this.bqO = false;
            return;
        }
        Va va2 = uP2.Zb();
        if (!(va2 instanceof UZ)) {
            this.bqO = false;
            return;
        }
        UZ uZ2 = (UZ)va2;
        String string = WY.getTextWithoutFormattingCodes(uZ2.ZQ());
        boolean bl2 = this.bqO = string != null && string.startsWith("Chocolate Factory");
        if (!this.bqO) {
            return;
        }
        if (uZ2.ZR() > 45) {
            this.a(uZ2);
            this.b(uZ2);
        }
    }

    private void a(Va va2) {
        Vg vg2 = va2.cJ(45);
        if (!vg2.isEmpty() && !vg2.getDisplayName().equals(" ")) {
            float f2;
            float f3 = this.a(vg2, " Chocolate per second", false).orElse(Float.valueOf(0.0f)).floatValue();
            this.bqP = f2 = this.a(vg2, "Total Multiplier: ", true).orElse(Float.valueOf(1.0f)).floatValue();
            this.bqQ = f3 / f2;
        }
    }

    private void b(Va va2) {
        float f3;
        int n2 = -1;
        float f4 = 0.0f;
        Pair<Float, Integer> pair = this.a(va2, f4, n2);
        f4 = pair.getA().floatValue();
        n2 = pair.getB();
        float f5 = this.a(va2, 42, 0.01f);
        if (f5 > f4) {
            f4 = f5;
            n2 = 42;
        }
        if ((f3 = this.a(va2, f2 -> {
            Boolean bl2 = this.bqS.computeIfAbsent(asw.getProfileName(), string -> false);
            return Float.valueOf(f2.floatValue() / (bl2 != false ? 7.0f : 8.0f));
        }, 39, 0.1f)) > f4) {
            n2 = 39;
        }
        this.bqR = n2;
    }

    private Pair<Float, Integer> a(Va va2, float f2, int n2) {
        for (int i2 = 28; i2 < 35; ++i2) {
            float f3;
            float f4;
            float f5;
            Optional<Float> optional;
            Vg vg2 = va2.cJ(i2);
            if (vg2.isEmpty() || !(optional = this.a(vg2, " Chocolate", false)).isPresent() || !((f5 = (f4 = (float)(i2 - 27) * this.bqP) / (f3 = optional.get().floatValue())) > f2)) continue;
            f2 = f5;
            n2 = i2;
        }
        return Pair.of(Float.valueOf(f2), n2);
    }

    private float a(Va va2, int n2, float f2) {
        return this.a(va2, null, n2, f2);
    }

    private float a(Va va2, Function<Float, Float> function, int n2, float f2) {
        Vg vg2 = va2.cJ(n2);
        if (vg2.isEmpty() || vg2.aaX()) {
            return 0.0f;
        }
        Optional<Float> optional = this.a(vg2, " Chocolate", false);
        if (!optional.isPresent()) {
            return 0.0f;
        }
        float f3 = optional.get().floatValue();
        float f4 = this.bqQ * f2;
        if (function != null) {
            f4 = function.apply(Float.valueOf(f4)).floatValue();
        }
        return f4 / f3;
    }

    private Optional<Float> a(Vg vg2, String string, boolean bl2) {
        Optional<String> optional = vg2.dB(false).stream().filter(Objects::nonNull).map(WY::getTextWithoutFormattingCodes).filter(string2 -> bl2 ? string2.startsWith(string) : string2.endsWith(string)).findFirst();
        if (!optional.isPresent()) {
            return Optional.empty();
        }
        String string3 = optional.get().replace(string, "").replace(",", "").replace("x", "").trim();
        try {
            Float f2 = Float.valueOf(string3);
            return Optional.of(f2);
        }
        catch (Exception exception) {
            return Optional.empty();
        }
    }

    private static boolean aIh() {
        ais ais2 = aiP.getSkyblockAddons();
        return ais2.showChocolateUpgradeHighlight.isFalse();
    }
}

