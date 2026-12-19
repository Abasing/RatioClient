/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.ayv;

public class axZ
extends axT {
    public axZ(String string) {
        super(string);
    }

    @Override
    public Collection<axS> bmA() {
        String[] stringArray = this.data.split("\n");
        if (stringArray.length == 0) {
            throw new IOException();
        }
        axS axS2 = new axS();
        axS2.lc("CSV Import");
        axS2.bmx().b(ayv.TYPE).setValue(false);
        for (String string : stringArray) {
            String[] stringArray2 = string.split("[, ]");
            if (stringArray2.length != 3) {
                throw new IOException();
            }
            double d2 = Double.parseDouble(stringArray2[0]);
            double d3 = Double.parseDouble(stringArray2[1]);
            double d4 = Double.parseDouble(stringArray2[2]);
            axR axR2 = new axR();
            axR2.B(d2);
            axR2.C(d3);
            axR2.D(d4);
            axS2.a(axR2);
        }
        return Collections.singletonList(axS2);
    }
}

