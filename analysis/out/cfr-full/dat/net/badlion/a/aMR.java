/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import net.badlion.a.amd;
import net.badlion.a.amh;

public class amr {
    private final String bxs;
    private final int bxt;

    public amr(String string, int n2) {
        this.bxs = string;
        this.bxt = n2;
    }

    public static List<amr> hN(String string) {
        if (string == null) {
            return null;
        }
        return Arrays.stream(string.split(";")).map(amr::hO).filter(Objects::nonNull).collect(Collectors.toList());
    }

    public static amr hO(String string) {
        String[] stringArray = string.split(":");
        if (stringArray.length != 2) {
            return null;
        }
        try {
            return new amr(stringArray[0], Integer.parseInt(stringArray[1]));
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public Optional<amh> a(amd amd2) {
        return amd2.hH(this.bxs).filter(amb2 -> amb2.aMh().size() > this.bxt).map(amb2 -> amb2.aMh().get(this.bxt));
    }

    public String aNe() {
        return this.bxs;
    }

    public int aNf() {
        return this.bxt;
    }
}

