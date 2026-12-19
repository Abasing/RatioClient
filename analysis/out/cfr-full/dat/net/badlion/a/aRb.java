/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.aqX;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fe;

public class arb
extends aiP {
    private static final Pattern bQU = Pattern.compile("[A-Z]{2,}");
    private final transient List<Integer> bQV = new ArrayList<Integer>();

    @aiG
    private void l(fT fT2) {
        this.bQV.clear();
        if (!this.aXK()) {
            return;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        Matcher matcher = bQU.matcher(asA.bbb().orElse(""));
        StringBuilder stringBuilder = new StringBuilder();
        while (matcher.find()) {
            stringBuilder.append(matcher.group()).append(" ");
        }
        if (stringBuilder.length() == 0) {
            return;
        }
        String string = stringBuilder.deleteCharAt(stringBuilder.length() - 1).toString();
        for (int i2 = 0; i2 < uZ2.ZR(); ++i2) {
            String string2;
            Vg vg2 = uZ2.getContents().get(i2);
            if (vg2 == null || vg2.isEmpty() || vg2.getDisplayName() == null || vg2.getDisplayName().isEmpty() || !this.W(string, string2 = WY.getTextWithoutFormattingCodes(vg2.getDisplayName().toUpperCase(Locale.ROOT))) || vg2.aaR()) continue;
            this.bQV.add(i2);
        }
    }

    private boolean W(String string, String string2) {
        return string2.contains(string) || string.equals("SILVER") && string2.contains("LIGHT GRAY") || string.equals("WHITE") && (string2.contains("WHITE") || string2.equals("WOOL") || string2.equals("BONE MEAL")) || string.equals("BLACK") && string2.contains("INK SAC") || string.equals("BLUE") && string2.equals("LAPIS LAZULI") || string.equals("BROWN") && string2.contains("COCOA");
    }

    @aiG
    private void d(fe fe2) {
        if (!this.aXK()) {
            return;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        for (int n2 : this.bQV) {
            aqX.a(uZ2.cK(n2), aiP.getSkyblockAddons().terminalSolverIndicatorColor, 0);
        }
    }

    @Override
    public boolean isEnabled() {
        if (!super.isEnabled() || !this.aXK()) {
            this.bQV.clear();
            return false;
        }
        return true;
    }

    private boolean aXK() {
        return asA.bbb().filter(string -> string.startsWith("Select all the ")).isPresent();
    }

    public boolean aUK() {
        return this.aXK();
    }
}

